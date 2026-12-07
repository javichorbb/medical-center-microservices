$ErrorActionPreference = "Stop"
$root = $PSScriptRoot

$proyectos = @(
    "CentroMedicoEurekaServer",
    "atomicos\MicroPersonal",
    "atomicos\MicroMedico",
    "atomicos\MicroProgramacionHorario",
    "atomicos\MicroFranjaHoraria",
    "atomicos\MicroPaciente",
    "atomicos\MicroCita",
    "atomicos\MicroMedicamento",
    "atomicos\MicroAnalisis",
    "atomicos\MicroCestaReceta",
    "atomicos\MicroCestaAnalisis",
    "atomicos\MicroAtencion",
    "atomicos\MicroEnfermera",
    "atomicos\MicroHistoria",
    "atomicos\MicroCestaFranja",
    "compuestos\MicroCompProgramacionHorario",
    "compuestos\MicroCompCita",
    "compuestos\MicroCompAtencion",
    "compuestos\MicroCompHistoria"
)

Write-Host "Limpiando carpetas target/ de los 19 microservicios (sin tocar data/)..." -ForegroundColor Cyan

$totalBytes = 0
$limpiados = 0

foreach ($p in $proyectos) {
    $targetDir = Join-Path $root "$p\target"
    if (Test-Path $targetDir) {
        $size = (Get-ChildItem $targetDir -Recurse -File -ErrorAction SilentlyContinue | Measure-Object -Property Length -Sum).Sum
        if ($null -eq $size) { $size = 0 }
        $totalBytes += $size
        Remove-Item $targetDir -Recurse -Force
        $mb = [math]::Round($size / 1MB, 1)
        Write-Host "  [-] $p\target eliminado ($mb MB)" -ForegroundColor Gray
        $limpiados++
    }
}

$totalMb = [math]::Round($totalBytes / 1MB, 1)
Write-Host "`nListo! Se limpiaron $limpiados proyectos ($totalMb MB liberados)." -ForegroundColor Green
Write-Host "Tus bases de datos en data/ siguen intactas." -ForegroundColor Yellow
Write-Host "Para volver a generar los .jar, ejecuta: .\compilar-todo.ps1" -ForegroundColor Cyan
