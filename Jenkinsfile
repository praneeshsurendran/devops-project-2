pipeline {
    agent any

    environment {
        APP_DIR       = "app"
        DOCKER_IMAGE  = "praneesh1603/devops-project-2"
        IMAGE_TAG     = "${env.BUILD_NUMBER}"
        GIT_USER_NAME = "praneeshsurendran"
        GIT_REPO_NAME = "devops-project-2"
        MANIFEST_PATH = "deploy/kubernetes/deployment.yml"
    }

    stages {
        stage('Maven Build, Test & SonarQube') {
            agent {
                docker {
                    image 'maven:3.9.9-eclipse-temurin-17'
                    args '-v $HOME/.m2:/root/.m2 --network host'
                    reuseNode true
                }
            }
            stages {
                stage('Test') {
                    steps {
                        dir("${APP_DIR}") {
                            sh 'mvn --batch-mode test'
                        }
                    }
                    post {
                        always {
                            junit allowEmptyResults: true, testResults: "${APP_DIR}/target/surefire-reports/*.xml"
                        }
                    }
                }

                stage('Package') {
                    steps {
                        dir("${APP_DIR}") {
                            sh 'mvn --batch-mode package -DskipTests'
                        }
                    }
                }

                stage('SonarQube Analysis') {
                    steps {
                        dir("${APP_DIR}") {
                            withSonarQubeEnv(installationName: 'SonarQube', credentialsId: 'sonarqube') {
                                sh 'mvn --batch-mode org.sonarsource.scanner.maven:sonar-maven-plugin:5.9.0.7382:sonar -Dsonar.projectKey=devops-project-2 -Dsonar.userHome=/tmp/.sonar'
                            }
                        }
                    }
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Build & Push to Docker Hub') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'docker-cred',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS'
                )]) {
                    sh '''
                        docker build -t ${DOCKER_IMAGE}:${IMAGE_TAG} -t ${DOCKER_IMAGE}:latest ${APP_DIR}
                        echo "${DOCKER_PASS}" | docker login -u "${DOCKER_USER}" --password-stdin
                        docker push ${DOCKER_IMAGE}:${IMAGE_TAG}
                        docker push ${DOCKER_IMAGE}:latest
                        docker logout
                    '''
                }
            }
        }

        stage('Update Deployment File') {
            steps {
                withCredentials([string(credentialsId: 'github', variable: 'GITHUB_TOKEN')]) {
                    sh '''
                        git config user.email "jenkins@noreply.local"
                        git config user.name "Jenkins CI"
                        sed -i "s|image: ${DOCKER_IMAGE}:.*|image: ${DOCKER_IMAGE}:${IMAGE_TAG}|g" ${MANIFEST_PATH}
                        git add ${MANIFEST_PATH}
                        git commit -m "Update deployment image to version ${IMAGE_TAG} [skip ci]"
                        git push https://${GITHUB_TOKEN}@github.com/${GIT_USER_NAME}/${GIT_REPO_NAME}.git HEAD:main
                    '''
                }
            }
        }
    }

    post {
        always {
            sh "docker rmi ${DOCKER_IMAGE}:${IMAGE_TAG} ${DOCKER_IMAGE}:latest || true"
        }
    }
}