$ErrorActionPreference = "Stop"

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

Write-Host "Compilando los 19 microservicios (.jar)..." -ForegroundColor Cyan

foreach ($p in $proyectos) {
    Write-Host "`n==> Compilando $p" -ForegroundColor Yellow
    mvn -o -f "$p\pom.xml" package -DskipTests -q
    if ($LASTEXITCODE -ne 0) {
        Write-Host "Error en modo offline, reintentando con red para $p..." -ForegroundColor DarkYellow
        mvn -f "$p\pom.xml" package -DskipTests -q
        if ($LASTEXITCODE -ne 0) {
            Write-Host "ERROR al compilar $p" -ForegroundColor Red
            exit 1
        }
    }
}

Write-Host "`nTodos los 19 microservicios se compilaron correctamente." -ForegroundColor Green
