# Run in Windows PowerShell 5.1 from the interactive desktop.
$ErrorActionPreference = 'Stop'
$results = Join-Path $PSScriptRoot '../results'
New-Item -ItemType Directory -Force -Path $results | Out-Null
$file = Join-Path $results ("windows-{0}.json" -f (Get-Date -Format 'yyyyMMdd-HHmmss-fff'))
try {
    $capture = [Windows.Graphics.Capture.GraphicsCaptureSession,Windows.Graphics.Capture,ContentType=WindowsRuntime]::IsSupported()
} catch {
    $capture = "Query failed: $($_.Exception.Message)"
}
$report = [ordered]@{
    collected = (Get-Date).ToString('o')
    os = Get-CimInstance Win32_OperatingSystem | Select-Object Caption,BuildNumber,OSArchitecture
    cpu = Get-CimInstance Win32_Processor | Select-Object Name,NumberOfCores,NumberOfLogicalProcessors
    gpu = @(Get-CimInstance Win32_VideoController | Select-Object Name,DriverVersion,CurrentHorizontalResolution,CurrentVerticalResolution,CurrentRefreshRate,@{n='HardwareId';e={($_.PNPDeviceID -split '\\')[1]}})
    memory = @(Get-CimInstance Win32_PhysicalMemory | Select-Object Capacity,ConfiguredClockSpeed)
    wgcSupported = $capture
    systemDriveFreeBytes = (Get-PSDrive -Name ($env:SystemDrive.TrimEnd(':'))).Free
}
$report | ConvertTo-Json -Depth 4 | Set-Content -Encoding UTF8 -LiteralPath $file
Write-Output "Saved $file"
