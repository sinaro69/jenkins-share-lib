def call(){
    sh """
        whoami
        curl iconfig.me
        echo "Hello World"    
        echo "Welcome to Jenkins Shared Library"
    """
}
