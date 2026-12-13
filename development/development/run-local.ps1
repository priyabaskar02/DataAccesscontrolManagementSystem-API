$ErrorActionPreference = "Stop"
Set-Location (Join-Path $PSScriptRoot "../../1.main")
mvn spring-boot:run
