def call(){
    sh """
        curl iconfig.me
        echo "Hello World ${whoami}"
        echo "Welcome to Jenkins Shared Library"
    """
}