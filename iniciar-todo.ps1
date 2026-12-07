$ErrorActionPreference = "Stop"
$root = $PSScriptRoot
$logDir = Join-Path $root "logs"
$pidFile = Join-Path $root ".pids.txt"

if (-not (Test-Path $logDir)) {
    New-Item -ItemType Directory -Path $logDir | Out-Null
}
if (Test-Path $pidFile) {
    Remove-Item $pidFile -Force
}

function Start-Micro($relPath, $nombre) {
    $dir = Join-Path $root $relPath
    $jar = Get-ChildItem -Path (Join-Path $dir "target") -Filter "*.jar" |
           Where-Object { $_.Name -notlike "*.original" } |
           Select-Object -First 1

    if (-not $jar) {
        Write-Host "No se encontro .jar en $relPath\target. Ejecuta primero .\compilar-todo.ps1" -ForegroundColor Red
        exit 1
    }

    $logOut = Join-Path $logDir "$nombre.log"
    $logErr = Join-Path $logDir "$nombre.err.log"

    $jarRel = "target\$($jar.Name)"
    $proc = Start-Process -FilePath "java" `
        -ArgumentList "-Xms64m", "-Xmx192m", "-jar", $jarRel `
        -WorkingDirectory $dir `
        -RedirectStandardOutput $logOut `
        -RedirectStandardError $logErr `
        -WindowStyle Hidden `
        -PassThru

    Add-Content -Path $pidFile -Value $proc.Id
    Write-Host "  [+] $nombre iniciado (PID: $($proc.Id))" -ForegroundColor Green
}

Write-Host "1/5 Iniciando Eureka Server (8761)..." -ForegroundColor Cyan
Start-Micro "CentroMedicoEurekaServer" "EurekaServer"
Write-Host "Esperando 12 segundos a que Eureka este listo..." -ForegroundColor Gray
Start-Sleep -Seconds 12

Write-Host "2/5 Iniciando Atomicos Grupo 1..." -ForegroundColor Cyan
Start-Micro "atomicos\MicroPersonal" "MicroPersonal"
Start-Micro "atomicos\MicroMedico" "MicroMedico"
Start-Micro "atomicos\MicroProgramacionHorario" "MicroProgramacionHorario"
Start-Micro "atomicos\MicroFranjaHoraria" "MicroFranjaHoraria"
Start-Sleep -Seconds 8

Write-Host "3/5 Iniciando Atomicos Grupo 2..." -ForegroundColor Cyan
Start-Micro "atomicos\MicroPaciente" "MicroPaciente"
Start-Micro "atomicos\MicroCita" "MicroCita"
Start-Micro "atomicos\MicroMedicamento" "MicroMedicamento"
Start-Micro "atomicos\MicroAnalisis" "MicroAnalisis"
Start-Sleep -Seconds 8

Write-Host "4/5 Iniciando Atomicos Grupo 3..." -ForegroundColor Cyan
Start-Micro "atomicos\MicroCestaReceta" "MicroCestaReceta"
Start-Micro "atomicos\MicroCestaAnalisis" "MicroCestaAnalisis"
Start-Micro "atomicos\MicroAtencion" "MicroAtencion"
Start-Micro "atomicos\MicroEnfermera" "MicroEnfermera"
Start-Micro "atomicos\MicroHistoria" "MicroHistoria"
Start-Micro "atomicos\MicroCestaFranja" "MicroCestaFranja"
Start-Sleep -Seconds 10

Write-Host "5/5 Iniciando Compuestos (8090-8093)..." -ForegroundColor Cyan
Start-Micro "compuestos\MicroCompProgramacionHorario" "MicroCompProgramacionHorario"
Start-Micro "compuestos\MicroCompCita" "MicroCompCita"
Start-Micro "compuestos\MicroCompAtencion" "MicroCompAtencion"
Start-Micro "compuestos\MicroCompHistoria" "MicroCompHistoria"

Write-Host "`nListo! Los 19 microservicios se estan ejecutando con limite -Xmx192m." -ForegroundColor Yellow
Write-Host " - Eureka:       http://localhost:8761"
Write-Host " - Frontend Web: .\frontend\index.html (abrir en navegador)"
Write-Host " - Swagger P1:   http://localhost:8090/swagger-ui/index.html"
Write-Host " - Logs en:      .\logs\"
Write-Host " - Para apagar:  .\detener-todo.ps1"
