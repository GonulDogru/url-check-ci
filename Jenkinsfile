pipeline {
    agent any

    stages {

        stage('Build') {
            steps {
                echo 'Build başlıyor'
                sh 'mvn -version'
                sh 'mvn clean compile'
            }
        }

        stage('JUnit URL Test') {
            steps {
                echo 'JUnit testleri çalışıyor'
                sh 'mvn test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Deploy') {
            when {
                expression {
                    currentBuild.currentResult == 'SUCCESS'
                }
            }
            steps {
                echo 'URL erişilebilir → Deploy adımı çalışıyor'
            }
        }
    }

    post {
        failure {
            echo 'Pipeline başarısız oldu'
        }
        success {
            echo 'Pipeline başarıyla tamamlandı'
        }
    }
}
