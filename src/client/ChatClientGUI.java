package client;

import java.awt.*;
import java.io.*;
import java.net.Socket;
import javax.swing.*;
import security.AESUtil;
import utils.EmojiUtil;

public class ChatClientGUI extends JFrame {

    private JTextArea chatArea;

    private JTextField messageField;

    private JButton sendButton;

    private DefaultListModel<String> userModel;

    private JList<String> userList;

    private BufferedReader reader;

    private PrintWriter writer;

    private String username;

   public ChatClientGUI(String username){

        this.username = username;

        setTitle("💬 Java Chat System | " + username);

        setSize(1100, 700);

        setMinimumSize(new Dimension(900,600));

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        buildGUI();

        connectToServer();

        setVisible(true);
    }

//     private void buildGUI() {

//         setLayout(new BorderLayout());

//         chatArea = new JTextArea();

//         chatArea.setEditable(false);

//         JScrollPane chatScroll =
//                 new JScrollPane(chatArea);

//         add(chatScroll, BorderLayout.CENTER);

//         JPanel bottomPanel =
//                 new JPanel(new BorderLayout());

//         messageField = new JTextField();

//         sendButton = new JButton("Send");

//         bottomPanel.add(messageField,
//                 BorderLayout.CENTER);

//         bottomPanel.add(sendButton,
//                 BorderLayout.EAST);

//         add(bottomPanel,
//                 BorderLayout.SOUTH);

//         userModel =
//                 new DefaultListModel<>();

//         userList =
//                 new JList<>(userModel);

//         JScrollPane userScroll =
//                 new JScrollPane(userList);

//         userScroll.setPreferredSize(
//                 new Dimension(180, 0));

//         add(userScroll,
//                 BorderLayout.EAST);

//         sendButton.addActionListener(
//                 e -> sendMessage());

//         messageField.addActionListener(
//                 e -> sendMessage());
//     }

        private void buildGUI() {

            Color bgDark = new Color(24, 26, 27);
            Color panelDark = new Color(35, 39, 42);
            Color accent = new Color(88, 101, 242);
            Color textColor = Color.WHITE;

            setLayout(new BorderLayout());

            getContentPane().setBackground(bgDark);

            // =========================
            // CHAT AREA
            // =========================

            chatArea = new JTextArea();

            chatArea.setEditable(false);

            chatArea.setLineWrap(true);

            chatArea.setWrapStyleWord(true);

            chatArea.setBackground(bgDark);

            chatArea.setForeground(textColor);

            chatArea.setCaretColor(textColor);

            chatArea.setFont(
                    new Font(
                            "Segoe UI",
                            Font.PLAIN,
                            15));

            chatArea.setBorder(
                    BorderFactory.createEmptyBorder(
                            15,
                            15,
                            15,
                            15));
                chatArea.setMargin(
                        new Insets(
                                10,
                                10,
                                10,
                                10));

            JScrollPane chatScroll =
                    new JScrollPane(chatArea);

            chatScroll.setBorder(null);

            add(chatScroll,
                    BorderLayout.CENTER);

            // =========================
            // HEADER
            // =========================

            JPanel header =
                    new JPanel(
                            new BorderLayout());

            header.setBackground(panelDark);

            header.setPreferredSize(
                    new Dimension(
                            0,
                            55));

            JLabel title =
                    new JLabel(
                            " 💬 Java Chat System");

            title.setForeground(Color.WHITE);

            title.setFont(
                    new Font(
                            "Segoe UI",
                            Font.BOLD,
                            18));

            title.setBorder(
                    BorderFactory.createEmptyBorder(
                            0,
                            15,
                            0,
                            0));

            header.add(
                    title,
                    BorderLayout.WEST);

            add(header,
                    BorderLayout.NORTH);

            // =========================
            // MESSAGE INPUT
            // =========================

            JPanel bottomPanel =
                    new JPanel(
                            new BorderLayout(
                                    10,
                                    10));

            bottomPanel.setBackground(panelDark);

            bottomPanel.setBorder(
                    BorderFactory.createEmptyBorder(
                            10,
                            10,
                            10,
                            10));

            messageField =
                    new JTextField();

            messageField.setFont(
                    new Font(
                            "Segoe UI",
                            Font.PLAIN,
                            15));

            messageField.setBackground(
                    new Color(
                            47,
                            49,
                            54));

            messageField.setForeground(
                    Color.WHITE);

            messageField.setCaretColor(
                    Color.WHITE);

            messageField.setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(
                                    accent,
                                    1),
                            BorderFactory.createEmptyBorder(
                                    8,
                                    10,
                                    8,
                                    10)));

            sendButton =
                    new JButton("Send");

            sendButton.setFocusPainted(false);

            sendButton.setBackground(accent);

            sendButton.setForeground(Color.WHITE);

            sendButton.setFont(
                    new Font(
                            "Segoe UI",
                            Font.BOLD,
                            14));

            sendButton.setCursor(
                    Cursor.getPredefinedCursor(
                            Cursor.HAND_CURSOR));

            bottomPanel.add(
                    messageField,
                    BorderLayout.CENTER);

            bottomPanel.add(
                    sendButton,
                    BorderLayout.EAST);

            add(bottomPanel,
                    BorderLayout.SOUTH);

            // =========================
            // ONLINE USERS PANEL
            // =========================

            userModel =
                    new DefaultListModel<>();

            userList =
                    new JList<>(userModel);

            userList.setBackground(panelDark);

            userList.setForeground(Color.WHITE);

            userList.setSelectionBackground(accent);

            userList.setSelectionForeground(
                    Color.WHITE);

            userList.setFont(
                    new Font(
                            "Segoe UI",
                            Font.PLAIN,
                            14));

            JScrollPane userScroll =
                    new JScrollPane(userList);

            userScroll.setPreferredSize(
                    new Dimension(
                            220,
                            0));

            userScroll.setBorder(
                    BorderFactory.createTitledBorder(
                            BorderFactory.createLineBorder(
                                    accent),
                            "Online Users",
                            0,
                            0,
                            new Font(
                                    "Segoe UI",
                                    Font.BOLD,
                                    14),
                            Color.WHITE));

            add(userScroll,
                    BorderLayout.EAST);

            sendButton.addActionListener(
                    e -> sendMessage());

            messageField.addActionListener(
                    e -> sendMessage());
        }



    private void connectToServer() {

        try {

            Socket socket =
                    new Socket(
                            "localhost",
                            5000);

            reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    socket.getInputStream()));

            writer =
                    new PrintWriter(
                            socket.getOutputStream(),
                            true);

            writer.println(username);

            new Thread(() -> {

                try {

                    String message;

                    while ((message =
                            reader.readLine())
                            != null) {

                        if (message.startsWith(
                                "USERLIST:")) {

                            updateUserList(message);

                        } 
                        else {
                                try {
                                    int idx = message.lastIndexOf(": ");

                                    if(idx != -1){
                                
                                        String prefix =
                                                message.substring(
                                                        0,
                                                        idx + 2);

                                        String encryptedPart =
                                                message.substring(
                                                        idx + 2);

                                        String decrypted =
                                                AESUtil.decrypt(
                                                        encryptedPart);

                                        chatArea.append(
                                                prefix
                                                        + decrypted
                                                        + "\n");

                                    } else {
                                
                                        chatArea.append(
                                                message + "\n");
                                    }

                                } catch(Exception e){
                                
                                    chatArea.append(
                                            message + "\n");
                                }
                                }
                        }

                } catch (IOException ex) {

                    chatArea.append(
                            "Disconnected from server\n");
                }

            }).start();

        } catch (IOException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Cannot connect to server."
            );
        }
    }

    private void updateUserList(String data) {

        SwingUtilities.invokeLater(() -> {

            userModel.clear();

            String users =
                    data.replace(
                            "USERLIST:",
                            "");

            String[] userArray =
                    users.split(",");

            for (String user : userArray) {

                if (!user.trim().isEmpty()) {

                    userModel.addElement(user);
                }
            }
        });
    }

    private void sendMessage() {

        String message = messageField.getText();
        message = EmojiUtil.convert(message);

        if(message.startsWith("/pm ")){

            String[] parts =
                    message.split(" ",3);

            if(parts.length == 3){

                String receiver = parts[1];

                String encrypted =
                        AESUtil.encrypt(parts[2]);

                writer.println(
                        "/pm "
                        + receiver
                        + " "
                        + encrypted);
            }

        }
        else if(message.startsWith("/join ")){

            writer.println(message);

        }
        else{

            writer.println(AESUtil.encrypt(message));
        }

        messageField.setText("");


    }


}