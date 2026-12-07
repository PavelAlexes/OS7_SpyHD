import java.io.IOException;

public class Main {
    static boolean flag;
    public static void main(String[] args) throws IOException, InterruptedException {

        MyServerSocket serverSocket = new MyServerSocket();
        serverSocket.startServer();

    }
}