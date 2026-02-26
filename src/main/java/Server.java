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

            try (Socket clientSocket = serverSocket.accept();
                 PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
                 BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {

                System.out.println("New connection accepted from port " + clientSocket.getPort());

                // 1) спросили имя
                out.println("Write your name:");
                String name = in.readLine();
                if (name == null) return;

                // 2) спросили child yes/no
                out.println("Are you child? (yes/no)");
                String child = in.readLine();
                while (child != null &&
                        !child.equalsIgnoreCase("yes") &&
                        !child.equalsIgnoreCase("no")) {
                    out.println("Please answer 'yes' or 'no':");
                    child = in.readLine();
                }
                if (child == null) return;

                // 3) спросили любимую игру (ещё один шаг диалога)
                out.println("What is your favourite game?");
                String game = in.readLine();
                if (game == null) game = "";

                // финальный ответ
                if (child.equalsIgnoreCase("yes")) {
                    out.println("Welcome to the kids area, " + name + "! Let's play " + game + "!");
                } else {
                    out.println("Welcome to the adult zone, " + name + "! Have a good rest, or a good working day!");
                }

                System.out.println("Dialog finished with " + name);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}