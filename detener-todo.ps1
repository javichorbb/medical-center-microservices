$ErrorActionPreference = "SilentlyContinue"
$root = $PSScriptRoot
$pidFile = Join-Path $root ".pids.txt"

# 1. Apagado ordenado (graceful shutdown) para los 11 microservicios con BD H2
$puertosH2 = @(8010, 8011, 8012, 8013, 8014, 8015, 8016, 8017, 8020, 8021, 8022)
Write-Host "Cerrando ordenadamente las bases de datos H2..." -ForegroundColor Cyan
foreach ($puerto in $puertosH2) {
    try {
        Invoke-RestMethod -Uri "http://localhost:$puerto/shutdown" -Method Post -TimeoutSec 4 | Out-Null
    } catch {}
}
Start-Sleep -Seconds 6

# 2. Detener procesos restantes registrados en .pids.txt
if (Test-Path $pidFile) {
    $pids = Get-Content $pidFile | Where-Object { $_ -match "^\d+$" }
    foreach ($id in $pids) {
        $proc = Get-Process -Id $id -ErrorAction SilentlyContinue
        if ($proc) {
            Stop-Process -Id $id -Force -ErrorAction SilentlyContinue
            Write-Host "  [-] Detenido PID $id" -ForegroundColor Gray
        }
    }
    Remove-Item $pidFile -Force
}

# 3. Limpiar procesos Java huérfanos de este proyecto si quedara alguno
$restantes = Get-CimInstance Win32_Process -Filter "Name = 'java.exe'" | Where-Object {
    $_.CommandLine -match "Micro(Personal|Medico|ProgramacionHorario|FranjaHoraria|Paciente|Cita|Medicamento|Analisis|CestaReceta|CestaAnalisis|CestaFranja|Atencion|Enfermera|Historia|Comp)|CentroMedicoEurekaServer"
}
foreach ($p in $restantes) {
    Stop-Process -Id $p.ProcessId -Force -ErrorAction SilentlyContinue
    Write-Host "  [-] Detenido proceso Java residual PID $($p.ProcessId)" -ForegroundColor Gray
}

Write-Host "Todos los microservicios fueron detenidos." -ForegroundColor Green
