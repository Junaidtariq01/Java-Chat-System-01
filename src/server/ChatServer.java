package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;


public class ChatServer {

    private static final int PORT = 5000;

    public static Set<ClientHandler> clients = new HashSet<>();

    public static Map<String, ClientHandler> onlineUsers = new HashMap<>();

    public static Map<String, Set<ClientHandler>> rooms = new HashMap<>();

    static {

    rooms.put("General",
            new HashSet<>());

    rooms.put("Programming",
            new HashSet<>());

    rooms.put("Gaming",
            new HashSet<>());
    }

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("      CHAT SERVER STARTED");
        System.out.println("=================================");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            while (true) {

                Socket socket = serverSocket.accept();

                System.out.println("New client connected");

                ClientHandler clientHandler =
                        new ClientHandler(socket);

                clients.add(clientHandler);

                new Thread(clientHandler).start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static synchronized void broadcast(String message) {

        for (ClientHandler client : clients) {
            client.sendMessage(message);
        }
    }

    public static synchronized void removeClient(ClientHandler client) {

        clients.remove(client);

        broadcastOnlineUsers();
    }


    public static synchronized void sendPrivateMessage(
        String sender,
        String receiver,
        String message) {

    ClientHandler target =
            onlineUsers.get(receiver);

    if (target != null) {

        target.sendMessage(
                "[PRIVATE] "
                        + sender
                        + ": "
                        + message);
    }

    }



    public static synchronized void broadcastOnlineUsers() {

        StringBuilder users = new StringBuilder("USERLIST:");

        for (ClientHandler client : clients) {
            users.append(client.getUsername()).append(",");
        }

        for (ClientHandler client : clients) {
            client.sendMessage(users.toString());
        }
    }


    public static synchronized void broadcastToRoom(
            String room,
            String message) {
            
        Set<ClientHandler> members =
                rooms.get(room);
    
        if(members == null)
            return;
    
        for(ClientHandler client : members){
        
            client.sendMessage(message);
        }
    }
    














}