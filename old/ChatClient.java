import java.io.*;
import java.net.*;

public class ChatClient {

    private static final String SERVER_IP = "localhost";
    private static final int SERVER_PORT = 12345;

    public static void main(String[] args) {

        try {

            Socket socket =
                    new Socket(SERVER_IP, SERVER_PORT);

            BufferedReader keyboard =
                    new BufferedReader(
                            new InputStreamReader(System.in));

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    socket.getInputStream()));

            PrintWriter writer =
                    new PrintWriter(
                            socket.getOutputStream(), true);

            System.out.print("Enter Username: ");
            String username = keyboard.readLine();

            writer.println(username);

            Thread receiveThread = new Thread(() -> {

                String message;

                try {

                    while ((message = reader.readLine()) != null) {
                        System.out.println(message);
                    }

                } catch (IOException e) {
                    System.out.println("Disconnected.");
                }
            });

            receiveThread.start();

            String message;

            while ((message = keyboard.readLine()) != null) {

                writer.println(message);

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }
            }

            socket.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}