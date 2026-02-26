import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        String host = "netology.homework";
        int port = 8080;

        try (Socket socket = new Socket(host, port);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             Scanner scanner = new Scanner(System.in)) {

            // Шаг 1: сервер спрашивает имя
            String question1 = in.readLine();
            System.out.println("Server: " + question1);
            String name = scanner.nextLine();
            out.println(name);

            // Шаг 2: сервер спрашивает child
            String question2 = in.readLine();
            System.out.println("Server: " + question2);
            String child = scanner.nextLine();
            out.println(child);

            // Если сервер попросил повторить yes/no — обработаем
            while (question2 != null && question2.toLowerCase().contains("please answer")) {
                question2 = in.readLine();
                System.out.println("Server: " + question2);
                child = scanner.nextLine();
                out.println(child);
            }

            // Шаг 3: любимая игра
            String question3 = in.readLine();
            System.out.println("Server: " + question3);
            String game = scanner.nextLine();
            out.println(game);

            // Финальный ответ
            String finalMsg = in.readLine();
            System.out.println("Server: " + finalMsg);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}