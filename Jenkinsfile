pipeline {
    agent any

    triggers {
        pollSCM('H/2 * * * *')
    }

    options {
        disableConcurrentBuilds()
        buildDiscarder(logRotator(numToKeepStr: '15'))
        timestamps()
    }

    environment {
        APP      = 'shopcalc-136'
        APP_PORT = '8136'
        REG_NO   = 'FA23-BSE-136'
    }

    stages {
        stage('Build') {
            steps {
                sh 'mvn -B clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn -B test'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                sh 'mvn -B package -DskipTests'
                archiveArtifacts artifacts: 'target/shopcalc.jar', fingerprint: true
            }
        }

        stage('Docker Image') {
            steps {
                sh 'docker build -t "$APP:$BUILD_NUMBER" .'
            }
        }

        stage('Approval') {
            steps {
                timeout(time: 15, unit: 'MINUTES') {
                    input message: "Deploy ${env.APP}:${env.BUILD_NUMBER} to port ${env.APP_PORT}?", ok: 'Deploy'
                }
            }
        }

        stage('Deploy') {
            steps {
                sh '''
                    docker rm -f "$APP" 2>/dev/null || true
                    docker run -d --name "$APP" \
                        --restart unless-stopped \
                        --memory 256m \
                        -e REG_NO="$REG_NO" \
                        -p "$APP_PORT:8080" \
                        "$APP:$BUILD_NUMBER"
                '''
            }
        }

        stage('Smoke Test') {
            steps {
                sh '''
                    check() {
                        actual=$(curl -fsS --retry 10 --retry-delay 2 --retry-all-errors \
                            "http://localhost:$APP_PORT/score?x=$1")
                        echo "score($1) = $actual, expected $2"
                        [ "$actual" = "$2" ]
                    }
                    check 5 21
                    check 10 36
                '''
            }
        }
    }

    post {
        success {
            echo "SUCCESS: ${env.APP}:${env.BUILD_NUMBER} is live on port ${env.APP_PORT}."
        }
        failure {
            echo "FAILURE: build ${env.BUILD_NUMBER} failed. Open the first red stage to see why."
        }
        aborted {
            echo "ABORTED: build ${env.BUILD_NUMBER} was not approved, so nothing was deployed."
        }
        always {
            // Keep only the image the container uses; remove every other shopcalc-136 tag.
            sh '''
                in_use=$(docker inspect -f '{{.Config.Image}}' "$APP" 2>/dev/null || true)
                for image in $(docker images --format '{{.Repository}}:{{.Tag}}' "$APP"); do
                    [ "$image" = "$in_use" ] || docker rmi "$image" || true
                done
                docker image prune -f
            '''
        }
    }
}
