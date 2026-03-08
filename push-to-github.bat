@echo off
echo ========================================
echo Pushing to GitHub Repository
echo ========================================
echo.
echo Repository: https://github.com/SAMSULHUDHA-07/crop-recommendation
echo.
echo IMPORTANT: You will be prompted for GitHub credentials
echo - Username: Your GitHub username (SAMSULHUDHA-07)
echo - Password: Use your Personal Access Token (NOT your GitHub password)
echo.
echo If you don't have a Personal Access Token:
echo 1. Go to https://github.com/settings/tokens
echo 2. Generate new token with 'repo' scope
echo 3. Copy the token and use it as password
echo.
pause

git push origin main --force

echo.
echo ========================================
if %errorlevel% equ 0 (
    echo SUCCESS! Code pushed to GitHub
    echo Visit: https://github.com/SAMSULHUDHA-07/crop-recommendation
) else (
    echo Push failed. Please check:
    echo 1. You're using the correct GitHub username
    echo 2. You're using a Personal Access Token (not password)
    echo 3. The token has 'repo' scope
    echo 4. You have write access to the repository
)
echo ========================================
pause
