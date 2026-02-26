import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        int port = 8080;

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server started on port " + port);

            //ждём подключения
            try (Socket clientSocket = serverSocket.accept();
                 PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {

                System.out.println("New connection accepted");

                //читаем строку от клиента
                String name = in.readLine();

                //Выводим в консоль строку + порт клиента
                System.out.println("Received: " + name + " from port " + clientSocket.getPort());

                // отправляем ответ клиенту
                out.println(String.format("Hi %s, your port is %d", name, clientSocket.getPort()));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}