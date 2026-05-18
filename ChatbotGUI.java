import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ChatbotGUI extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private ChatbotLogic chatbot;

    public ChatbotGUI() {

        chatbot = new ChatbotLogic();

        setTitle("CodeAlpha AI Chatbot");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Chat area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 18));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        // Input field
        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 18));

        // Send button
        sendButton = new JButton("Send");
        sendButton.setFont(new Font("Arial", Font.BOLD, 16));

        // Bottom panel
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout());

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        // Welcome message
        chatArea.append("🤖 Bot: Hello! I am your AI Chatbot.\n");
        chatArea.append("🤖 Bot: Ask me anything from my knowledge.\n\n");

        // Button click event
        sendButton.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                sendMessage();
            }
        });

        // Enter key event
        inputField.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {

                sendMessage();
            }
        });

        setVisible(true);
    }

    private void sendMessage() {

        String userText = inputField.getText().trim();

        if (!userText.isEmpty()) {

            chatArea.append("🧑 You: " + userText + "\n");

            String response = chatbot.getResponse(userText);

            chatArea.append("🤖 Bot: " + response + "\n\n");

            inputField.setText("");

            // Auto scroll down
            chatArea.setCaretPosition(
                    chatArea.getDocument().getLength()
            );
        }
    }
}