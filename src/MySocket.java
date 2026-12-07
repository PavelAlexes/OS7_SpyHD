import java.io.IOException;
import java.io.PrintWriter;

public class MySocket {

    public void startSocket(){

        final String SERVER_IP = "localhost";
        final int SERVER_PORT = 9091;
        System.out.println("\n[ШТАБ] Попытка соединения на порту " + SERVER_PORT + "...");

        try (java.net.Socket socket = new java.net.Socket(SERVER_IP, SERVER_PORT);
             // Поток для отправки данных серверу
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

            System.out.println("[ШТАБ] Соединение установлено. Отправляю ответ...");
            String message = "[ШТАБ] Mission details acknowledged.";

            // Отправляем строку на сервер
            out.println(message);
            System.out.println("[ШТАБ] Ответ отправлен.");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
