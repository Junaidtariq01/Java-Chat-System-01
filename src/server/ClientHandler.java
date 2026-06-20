package server;

import database.MessageDAO;
import java.io.*;
import java.net.Socket;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import security.AESUtil;

public class ClientHandler implements Runnable {

    private Socket socket;
    private String currentRoom = "General";
    private BufferedReader reader;
    private PrintWriter writer;

    private String username;

    public ClientHandler(Socket socket) {

        this.socket = socket;

        try {

            reader = new BufferedReader(
                    new InputStreamReader(
                            socket.getInputStream()));

            writer = new PrintWriter(
                    socket.getOutputStream(),
                    true);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getUsername() {
        return username;
    }

    @Override
    public void run() {

        try {

            username = reader.readLine();

            ChatServer.onlineUsers.put(
                username,
                this);

            ChatServer.rooms.get("General").add(this);

            for(String msg : MessageDAO.getRoomMessages("General")){              
                sendMessage(msg);
                }

            ChatServer.broadcast(
                    "[SERVER] " +
                            username +
                            " joined the chat.");

            ChatServer.broadcastOnlineUsers();

            String message;

            while ((message = reader.readLine()) != null) {
System.out.println("RAW RECEIVED: " + message);
                if(message.startsWith("/pm ")){

                    String[] parts =
                            message.split(" ",3);

                    if(parts.length == 3){
                    
                        String receiver = parts[1];

                        String privateMessage = AESUtil.decrypt(parts[2]);

                        ChatServer.sendPrivateMessage(
                                username,
                                receiver,
                                privateMessage);


                        String time =
                            LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));

                        sendMessage(
                                    "[" + time + "] " 
                                        +"[PRIVATE to "
                                        + receiver
                                        + "] "
                                        + privateMessage);
                    }

                }
                
                else if(message.startsWith("/join ")){
                
                    String room = message.substring(6);

                    if(ChatServer.rooms.containsKey(room)){
                        joinRoom(room);
                    }
                    else{
                    sendMessage("[SERVER] Room not found");
                    }
                
                }
                
                else {
                    // String formattedMessage =
                    //         "[" + currentRoom + "] "
                    //                 + username
                    //                 + ": "
                    //                 + message;

                    // ChatServer.broadcastToRoom(
                    //         currentRoom,
                    //         formattedMessage);
                    String decrypted =
                            AESUtil.decrypt(message);

                    // String formattedMessage =
                    //         "[" + currentRoom + "] "
                    //                 + username
                    //                 + ": "
                    //                 + decrypted;

                    String time =
                            LocalTime.now()
                            .format(
                                DateTimeFormatter.ofPattern(
                                    "HH:mm:ss"));

                    String formattedMessage =
                            "[" + time + "] "
                            + "[" + currentRoom + "] "
                            + username
                            + ": "
                            + decrypted;

                    ChatServer.broadcastToRoom(
                            currentRoom,
                            formattedMessage);

                    MessageDAO.saveMessage(
                            username,
                            currentRoom,
                            decrypted);



                    // MessageDAO.saveMessage(
                    //         username,
                    //         currentRoom,
                    //         message);

                }
                
            }


        } catch (IOException e) {

            System.out.println(username + " disconnected.");

        } finally {

            try {
                socket.close();
            } catch (IOException ignored) {}

            ChatServer.rooms.get(currentRoom).remove(this);

            ChatServer.onlineUsers.remove(username);
            
            ChatServer.removeClient(this);

            ChatServer.broadcast(
                    "[SERVER] " +
                            username +
                            " left the chat.");
        }
    }


    private void joinRoom(String roomName){

    ChatServer.rooms
            .get(currentRoom)
            .remove(this);

    currentRoom = roomName;

    ChatServer.rooms
            .get(currentRoom)
            .add(this);

    sendMessage(
            "\n===== ROOM HISTORY =====");

    for(String msg :
            MessageDAO.getRoomMessages(
                    roomName)){

        sendMessage(msg);
    }

    sendMessage(
            "===== END HISTORY =====");

    sendMessage(
            "[SERVER] Joined room: "
                    + roomName);
    }


    public void sendMessage(String message) {
        writer.println(message);
    }

}