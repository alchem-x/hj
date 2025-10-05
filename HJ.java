import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.net.InetSocketAddress;
import javax.swing.*;
import java.awt.*;

void main() {
    ServerUI.createAndShowGUI();
}

static class HttpServerController {
    private static HttpServer server;

    static void startServer() {
        try {
            server = HttpServer.create(new InetSocketAddress(8080), 0);
            server.createContext("/hi", exchange -> {
                try (var responseStream = exchange.getResponseBody()) {
                    var response = "Hello! Welcome to HJ server!";
                    exchange.sendResponseHeaders(200, response.getBytes().length);
                    responseStream.write(response.getBytes());
                }
            });
            server.setExecutor(null);
            server.start();
            IO.println("Server started on port 8080");
        } catch (IOException ex) {
            throw new RuntimeException("Failed to start server: " + ex.getMessage(), ex);
        }
    }

    static void stopServer() {
        if (server != null) {
            server.stop(0);
            server = null;
            IO.println("Server stopped");
        }
    }

    static boolean isRunning() {
        return server != null;
    }
}

static class ServerUI {
    private static JButton startButton;
    private static JButton stopButton;
    private static JLabel statusLabel;
    private static JLabel statusLight;

    static void createAndShowGUI() {
        var frame = new JFrame("HTTP Server Control");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setLayout(new BorderLayout());
        frame.setLocationRelativeTo(null);

        // 状态指示灯面板
        var statusPanel = new JPanel();
        statusPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        statusPanel.setBackground(Color.WHITE);

        statusLight = new JLabel();
        statusLight.setPreferredSize(new Dimension(50, 50));
        statusLight.setOpaque(true);
        statusLight.setBackground(Color.GRAY);
        statusLight.setBorder(BorderFactory.createLineBorder(Color.DARK_GRAY, 2));

        statusLabel = new JLabel("Server Status: Stopped");
        statusLabel.setFont(new Font("Arial", Font.BOLD, 16));

        statusPanel.add(statusLight);
        statusPanel.add(statusLabel);

        // 按钮面板
        var buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        buttonPanel.setBackground(Color.WHITE);

        startButton = new JButton("Start Server");
        stopButton = new JButton("Stop Server");
        stopButton.setEnabled(false);

        startButton.setPreferredSize(new Dimension(120, 40));
        stopButton.setPreferredSize(new Dimension(120, 40));
        startButton.setFont(new Font("Arial", Font.BOLD, 14));
        stopButton.setFont(new Font("Arial", Font.BOLD, 14));

        startButton.addActionListener(e -> handleStartServer());
        stopButton.addActionListener(e -> handleStopServer());

        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);

        // 标题
        var titleLabel = new JLabel("HTTP Server Control Panel", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        frame.add(titleLabel, BorderLayout.NORTH);
        frame.add(statusPanel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    private static void handleStartServer() {
        try {
            HttpServerController.startServer();
            updateUIState(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void handleStopServer() {
        HttpServerController.stopServer();
        updateUIState(false);
    }

    private static void updateUIState(boolean isRunning) {
        SwingUtilities.invokeLater(() -> {
            startButton.setEnabled(!isRunning);
            stopButton.setEnabled(isRunning);
            statusLabel.setText("Server Status: " + (isRunning ? "Running on port 8080" : "Stopped"));
            statusLight.setBackground(isRunning ? Color.GREEN : Color.GRAY);
        });
    }
}