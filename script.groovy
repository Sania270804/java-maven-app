def runTest() {
    echo "testing the application..."
    sh 'mvn test'
}

def buildJar() {
    echo "building the application..."
    sh 'mvn package'
} 

def buildImage() {
    echo "building the docker image..."
    sh 'docker build -t sania278/java-maven-app:4.0 .'
    sh 'docker tag sania278/java-maven-app:4.0 192.168.119.130:8006/java-maven-app:4.0'
} 

def deployApp() {
    echo 'deploying the application...'
    withCredentials([usernamePassword(credentialsId: 'docker_hub', passwordVariable: 'PASS', usernameVariable: 'USER')]) {
        sh 'echo "$PASS" | docker login -u "$USER" --password-stdin'
        sh 'docker push sania278/java-maven-app:4.0'
        sh 'docker push 192.168.119.130:8006/java-maven-app:4.0'
    }
} 

return this
