import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws IOException {

//        MySocket socket = new MySocket();
//
//        System.in.read();

        final int PORT = 9090; // Выбираем порт для нашего сервера
        System.out.println("[ШТАБ] Сервер запущен. Ожидание подключения на порту " + PORT);

        // try-with-resources автоматически закроет все ресурсы
        try (ServerSocket serverSocket = new ServerSocket(PORT);
             // Метод .accept() "замораживает" программу, пока не подключится клиент
             Socket clientSocket = serverSocket.accept();
             // Поток для чтения данных от клиента
             BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {

            System.out.println("[ШТАБ] Агент вышел на связь! IP: " + clientSocket.getInetAddress().getHostAddress());

            // Читаем одну строку, которую прислал клиент
            String message = in.readLine();
            System.out.println("[ШТАБ] Получено донесение: '" + message + "'");

            // МОЙ КОД
            MySocket socket = new MySocket();

            System.out.println("[ШТАБ] Сеанс связи завершен.");
        }
    }
}