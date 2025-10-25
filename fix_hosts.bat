@echo off
echo 正在备份hosts文件...
copy %WINDIR%\System32\drivers\etc\hosts %WINDIR%\System32\drivers\etc\hosts.backup

echo.
echo 正在注释GitHub相关条目...
powershell -Command "(Get-Content '%WINDIR%\System32\drivers\etc\hosts') | ForEach-Object { if ($_ -match '^\s*127\.0\.0\.1.*github') { '# ' + $_ } else { $_ } } | Set-Content '%WINDIR%\System32\drivers\etc\hosts' -Force"

echo.
echo 刷新DNS缓存...
ipconfig /flushdns

echo.
echo 验证修改结果...
echo GitHub相关条目现在应该是：
type %WINDIR%\System32\drivers\etc\hosts | findstr "# 127.0.0.1.*github"

echo.
echo 完成！现在可以尝试 git push 命令了。
pause
