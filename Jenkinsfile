pipeline {
    agent any
    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Maven Test') {
            steps {
                sh 'mvn -B test'
            }
        }
        stage('Maven Package') {
            steps {
                sh 'mvn -B package -DskipTests'
            }
        }
        stage('Docker Image') {
            steps {
                sh 'docker build -t varsha-portfolio:latest .'
            }
        }
    }
}
