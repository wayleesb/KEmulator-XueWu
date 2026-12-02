param([switch]$JavaOnly, [switch]$Prepare)
$ErrorActionPreference = 'Stop'
$buildArgs = @((Join-Path $PSScriptRoot 'tools\build.py'))
if ($JavaOnly) { $buildArgs += '--java-only' }
if ($Prepare) { $buildArgs += '--prepare' }
& python @buildArgs
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
