import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;

public class MyServerSocket {
    static boolean ifFlag = false;
    static boolean flag = false;

    public void startServer() {
        final int PORT = 9090; // Выбираем порт для нашего сервера
        System.out.println("[ШТАБ] Сервер запущен. Ожидание подключения на порту " + PORT + "...");

        // try-with-resources автоматически закроет все ресурсы
        while (!flag) {
            if(!ifFlag){
                try (
                    java.net.ServerSocket serverSocket = new java.net.ServerSocket(PORT);
                    // Метод .accept() "замораживает" программу, пока не подключится клиент
                    Socket clientSocket = serverSocket.accept();
                    // Поток для чтения данных от клиента
                    BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {
                    System.out.println("\n[ШТАБ] Агент вышел на связь! (IP:" + clientSocket.getInetAddress().getHostAddress() + ")");
                    // Читаем одну строку, которую прислал клиент
                    String message = in.readLine();
                    System.out.println("[ШТАБ] Получено донесение: '" + message + "'");

                    //ОТПРАВЛЯЮ ЗАПРОС НА ПОДКЛЮЧЕНИЕ
                    Thread.sleep(500);
                    MySocket socket = new MySocket();
                    socket.startSocket();

                    ifFlag = true;
                } catch (IOException | InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            else {
                try (
                    java.net.ServerSocket serverSocket = new java.net.ServerSocket(PORT);
                    // Метод .accept() "замораживает" программу, пока не подключится клиент
                    Socket clientSocket = serverSocket.accept();
                    // Поток для чтения данных от клиента
                    BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {

                    System.out.println("\n[ШТАБ] Агент вышел на связь, жду донесение... (IP:" + clientSocket.getInetAddress().getHostAddress() + ")");

                    // Читаем одну строку, которую прислал клиент
                    String message = in.readLine();

                    GetMessage getMessage = new GetMessage();
                    String onlyMessage = getMessage.getMessage(message);
                    String onlyAgent = getMessage.getAgent(message);

                    if (onlyMessage.equals("HD_SHUTDOWN") && onlyAgent.equals("007")){
                        System.out.println("[ШТАБ] Сервер остановлен по команде.");
                        flag = true;
                        continue;
                    }

                    System.out.println("[ШТАБ] Получено донесение: " + onlyAgent + ":" + onlyMessage);
                    Thread.sleep(500);
                    MySocket socket = new MySocket();
                    socket.startSocket();

                } catch (IOException | InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }
}
