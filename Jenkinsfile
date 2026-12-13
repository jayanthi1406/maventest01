
pipeline {
    agent any

    environment {
        DOCKER_REPO = 'jayanthi1406/simple-calculator'
    }

    tools {
        maven 'maven3'
    }

    stages {
        stage('SCM Synchronization') {
            steps {
                echo 'Pulling latest code from GitHub...'
                checkout scm
            }
        }

        stage('Static Verification') {
            steps {
                echo 'Checking Maven project...'
                bat 'mvn validate'
            }
        }

        stage('Compilation & Automated Testing') {
            steps {
                echo 'Building project and running JUnit tests...'
                bat 'mvn clean package'
            }
            post {
                always {
                    echo 'Publishing JUnit test results...'
                    junit '**/target/surefire-reports/*.xml'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                echo 'Starting SonarQube analysis...'
                withSonarQubeEnv('SonarQube-Local') {
                    bat 'mvn sonar:sonar'
                }
            }
        }

        stage('Docker Image Build') {
            steps {
                echo 'Building Docker Image...'
                bat 'docker build -t %DOCKER_REPO%:%BUILD_NUMBER% .'
            }
        }

        stage('Docker Image Tag') {
            steps {
                echo 'Tagging Docker Image...'
                bat 'docker tag %DOCKER_REPO%:%BUILD_NUMBER% %DOCKER_REPO%:latest'
            }
        }

        stage('Push to Docker Hub') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-credentials',
                        usernameVariable: 'DOCKER_USERNAME',
                        passwordVariable: 'DOCKER_PASSWORD'
                    )
                ]) {
                    bat '''
                        @echo off
                        powershell.exe -NoLogo -NoProfile -NonInteractive -ExecutionPolicy Bypass -Command "$env:DOCKER_PASSWORD | docker login --username $env:DOCKER_USERNAME --password-stdin; exit $LASTEXITCODE"

                        if errorlevel 1 exit /b 1

                        echo.
                        echo Pushing build-number image...
                        docker push %DOCKER_REPO%:%BUILD_NUMBER%

                        if errorlevel 1 (
                            docker logout
                            exit /b 1
                        )

                        echo.
                        echo Pushing latest image...
                        docker push %DOCKER_REPO%:latest

                        if errorlevel 1 (
                            docker logout
                            exit /b 1
                        )

                        echo Both images pushed successfully!
                        docker logout
                        exit /b 0
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'CI Pipeline, SonarQube analysis and Docker deployment completed successfully!'
        }
        failure {
            echo 'Pipeline failed. Check the console output.'
        }
    }
}

// Testing GitHub webhook integration
