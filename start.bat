@echo off
echo ========================================
echo Spring Boot Demo 项目启动脚本
echo ========================================
echo.
echo 正在启动Spring Boot应用...
echo 使用Maven Wrapper (无需安装Maven)
echo.
echo 应用启动后，可以通过以下URL访问：
echo - 应用主页: http://localhost:8080
echo - H2数据库控制台: http://localhost:8080/h2-console
echo - 用户API: http://localhost:8080/api/users
echo - 健康检查: http://localhost:8080/actuator/health
echo.
echo ========================================

REM 使用Maven Wrapper启动应用
.\mvnw.cmd spring-boot:run

echo.
echo 应用已停止，按任意键退出...
pause
