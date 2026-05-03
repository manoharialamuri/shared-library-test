def call(map configMap) {
    pipeline {
        agent { 
            node { 
            label 'roboshop' 
            } 
        }
        stages {
            stage('Build') {
                steps {
                    script{
                        sh """
                            echo "Building"
                            echo $COURSE
                            sleep 10 
                        """
                    }
                }
            }
        }
        // post-build
        post { 
            always { 
                echo 'I will always say Hello again!'
            }
            // here we can give mail id & slack to notify when pipeline is failed or success
            success {
                echo 'pipeline success'
            }
            failure {
                echo 'pipeline failure'
            }
        }
    }
}