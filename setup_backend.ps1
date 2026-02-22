$ErrorActionPreference = "Stop"

$source = "$PSScriptRoot\backend\visual_motor_api"
$dest = "C:\xampppp\htdocs\visual_motor_api"
$mysqlPath = "C:\xampppp\mysql\bin\mysql.exe"
$sqlFile = "$source\api\db_schema.sql"

Write-Host "Setting up Visual Motor Trainer Backend..."

# 1. Copy Files
Write-Host "Copying PHP files to XAMPP htdocs..."
if (!(Test-Path $dest)) {
    New-Item -ItemType Directory -Path $dest -Force | Out-Null
}

Copy-Item -Path "$source\*" -Destination $dest -Recurse -Force
Write-Host "Files copied successfully."

# 2. Database Setup
Write-Host "Setting up Database..."
if (Test-Path $mysqlPath) {
    try {
        # Check if mysql is running
        # $service = Get-Service -Name "mysql" -ErrorAction SilentlyContinue
        # if ($service -and $service.Status -ne 'Running') {
        #     Write-Host "MySQL service is not running. Attempting to start..."
        #     Start-Service -Name "mysql"
        #     Start-Sleep -Seconds 5
        # }

        # Run SQL import
        # Note: Default XAMPP root has no password. If it has, this will fail and ask for password.
        & $mysqlPath -u root -e "source $sqlFile"
        
        if ($LASTEXITCODE -eq 0) {
            Write-Host "Database schema imported successfully."
        }
        else {
            Write-Warning "Failed to import database schema. Please import '$sqlFile' manually using phpMyAdmin."
        }
    }
    catch {
        Write-Warning "Error setting up database: $_"
        Write-Warning "Please import '$sqlFile' manually."
    }
}
else {
    Write-Warning "MySQL executable not found at $mysqlPath. Please import '$sqlFile' manually."
}

Write-Host "Backend setup complete!"
Write-Host "API Base URL: http://localhost/visual_motor_api/api/"
