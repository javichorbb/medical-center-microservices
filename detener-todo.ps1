$root = $PSScriptRoot
$pidFile = Join-Path $root ".pids.txt"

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

# Limpiar también procesos Java huérfanos de este proyecto (por ejemplo de ejecuciones previas)
$restantes = Get-CimInstance Win32_Process -Filter "Name = 'java.exe'" | Where-Object {
    $_.CommandLine -match "Micro(Personal|Medico|ProgramacionHorario|FranjaHoraria|Paciente|Cita|Medicamento|Analisis|CestaReceta|CestaAnalisis|Atencion|Enfermera|Historia|Comp)|CentroMedicoEurekaServer"
}
foreach ($p in $restantes) {
    Stop-Process -Id $p.ProcessId -Force -ErrorAction SilentlyContinue
    Write-Host "  [-] Detenido proceso Java residual PID $($p.ProcessId)" -ForegroundColor Gray
}

Write-Host "Todos los microservicios fueron detenidos." -ForegroundColor Green
