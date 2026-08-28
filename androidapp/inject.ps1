$missingKeys = @"
    <string name="help_support">Help &amp; Support</string>
    <string name="protocol_guide">Protocol Guide</string>
    <string name="tasks_assigned">Assigned</string>
    <string name="tasks_in_progress">In Progress</string>
    <string name="tasks_completed">Completed</string>
    <string name="no_tasks_found">No tasks found.</string>
    <string name="map_risk_score">Risk Score</string>
    <string name="location_unavailable">Location Unavailable</string>
"@

$folders = "values-as", "values-bn", "values-gu", "values-kn", "values-ml", "values-mr", "values-or", "values-ta", "values-te"

foreach ($f in $folders) {
    $path = "c:\Users\karth\Downloads\landslide-main\androidapp\app\src\main\res\$f\strings.xml"
    if (Test-Path $path) {
        $content = Get-Content $path -Raw
        $content = $content -replace '</resources>', "$missingKeys`n</resources>"
        Set-Content -Path $path -Value $content
    }
}
