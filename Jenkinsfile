pipeline {
    agent any

    tools {
        // Matches tool names configured under Manage Jenkins -> Tools
        maven 'Maven-3'
        jdk 'JDK-21'
    }

    environment {
        CUCUMBER_TAGS = "${params.CUCUMBER_TAGS ?: '@ClickableLinks'}"
    }

    parameters {
        string(
            name: 'CUCUMBER_TAGS',
            defaultValue: '@ClickableLinks',
            description: 'Cucumber tag expression to run (leave blank to run all scenarios)'
        )
    }

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Run Selenium Cucumber Tests') {
            steps {
                script {
                    def tagArg = params.CUCUMBER_TAGS?.trim() ? "-Dcucumber.filter.tags=\"${params.CUCUMBER_TAGS.trim()}\"" : ""
                    if (isUnix()) {
                        sh "mvn clean test ${tagArg}"
                    } else {
                        bat "mvn clean test ${tagArg}"
                    }
                }
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true, testResults: 'target/surefire-reports/*.xml'
            archiveArtifacts artifacts: 'target/cucumber-reports.html, screenshots/**/*.png', allowEmptyArchive: true
        }
        failure {
            echo 'Test execution failed. Check Surefire reports, Cucumber report, and archived screenshots.'
        }
    }
}