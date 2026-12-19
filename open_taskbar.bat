@echo off
for %%f in ("%AppData%\Microsoft\Internet Explorer\Quick Launch\User Pinned\TaskBar\*.lnk") do (
    start "" "%%f"
)