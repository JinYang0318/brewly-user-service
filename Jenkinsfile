pipeline {
    agent any

    triggers {
        githubPush()
    }

    environment {
        IMAGE_TAG = "${BUILD_NUMBER}"
    }

    stages {

        stage('Checkout') {
            steps {
                echo "Building branch: ${env.BRANCH_NAME}"
                checkout scm
            }
        }

        stage('Check Environment') {
            steps {
                echo 'Checking Java version...'
                bat 'java -version'

                echo 'Checking Maven version...'
                bat 'mvn --version'

                echo 'Checking Docker version...'
                bat 'docker --version'
            }
        }

        stage('Maven Build') {
            steps {
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('Unit Test') {
            steps {
                bat 'mvn test'
            }
        }

      stage('Build Docker Image') {
          steps {
              dir('C:\\Users\\User\\Documents\\Brewly\\infrastructure') {
                  bat 'docker compose build user-service'
              }
          }
      }

      stage('Deploy') {
          when {
              branch 'main'
          }

          steps {
              dir('C:\\Users\\User\\Documents\\Brewly\\infrastructure') {
                  bat 'docker compose up -d user-service'
              }
          }
      }
    }

    post {
        success {
            echo 'Pipeline completed successfully!'
        }

        failure {
            echo 'Pipeline failed!'
        }

        always {
            echo 'Pipeline execution finished.'
        }
    }
}