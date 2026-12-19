$TaskbarPath = "$env:APPDATA\Microsoft\Internet Explorer\Quick Launch\User Pinned\TaskBar\*.lnk"
Get-ChildItem -Path $TaskbarPath | ForEach-Object {
    Start-Process $_.FullName
}