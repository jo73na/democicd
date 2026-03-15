pipeline {

    agent any

    stages {

        stage('Clone Repo') {
            steps {
                git 'http://gitea:3000/devops/spring-cicd-demo.git'
            }
        }

        stage('Build Jar') {
            steps {
                sh 'mvn clean package'
            }
        }

        stage('Build Docker Image') {
            steps {
                sh 'docker build -t spring-cicd-demo .'
            }
        }

        stage('Deploy Container') {
            steps {
                sh '''
                docker stop spring-cicd-demo || true
                docker rm spring-cicd-demo || true

                docker run -d \
                -p 8085:8080 \
                --name spring-cicd-demo \
                spring-cicd-demo
                '''
            }
        }

    }
}