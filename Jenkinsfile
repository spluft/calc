// 1. git pull
// 2. build
// 3. test
// 4. report
// 5. notification
pipeline {
    agent any
    stages {
        stage("Checkout") {
            steps {
                git branch: 'main', uri: 'http://repo'
            }
        }
        stage("Build") {
            steps {
                sh './gradlew clean build'
            }
        }
        stage("Test") {
            steps {
                sh './gradlew test'
            }
            post {
                always {
                    sh './gradlew allureReport'
                    sh './gradlew allureServe'
                }
            }
        }
    }
}