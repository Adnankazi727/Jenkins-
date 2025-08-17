node {
    stage('PULL') {
        echo 'Source Code Pull'"
    }
    stage('BUILD') {
        echo 'Application Build '
    }
    stage('TEST') {
        echo "TEST COMPELETED"
    }
    stage('DEPLOY') {
        echo "DEPLOY DONE"
    }
}