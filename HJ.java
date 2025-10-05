import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.net.InetSocketAddress;
import javax.swing.*;
import java.awt.*;

void main() {
    var controller = new HttpServerController();
    var ui = new ServerUI(controller);
    ui.show();
}

static class HttpServerController {
    private HttpServer server;

    void startServer() {
        try {
            this.server = HttpServer.create(new InetSocketAddress(8080), 0);
            this.server.createContext("/hi", exchange -> {
                try (var responseStream = exchange.getResponseBody()) {
                    var response = "Hello! Welcome to HJ server!";
                    exchange.sendResponseHeaders(200, response.getBytes().length);
                    responseStream.write(response.getBytes());
                }
            });
            this.server.setExecutor(null);
            this.server.start();
            IO.println("Server started on port 8080");
        } catch (IOException ex) {
            throw new RuntimeException("Failed to start server: " + ex.getMessage(), ex);
        }
    }

    void stopServer() {
        if (this.server != null) {
            this.server.stop(0);
            this.server = null;
            IO.println("Server stopped");
        }
    }

    boolean isRunning() {
        return this.server != null;
    }
}

static class ServerUI {
    private final HttpServerController controller;
    private JFrame frame;
    private JButton startButton;
    private JButton stopButton;
    private JLabel statusLabel;
    private JLabel statusLight;

    ServerUI(HttpServerController controller) {
        this.controller = controller;
        this.createUI();
    }

    void show() {
        SwingUtilities.invokeLater(() -> this.frame.setVisible(true));
    }

    private void createUI() {
        this.frame = new JFrame("HTTP Server Control");
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.frame.setSize(400, 400);
        this.frame.setLayout(new BorderLayout());
        this.frame.setLocationRelativeTo(null);

        // 主内容面板 - 用于居中放置所有组件
        var mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(Color.WHITE);

        var gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 10, 10);

        this.statusLabel = new JLabel("<html><center>🔴 Server Status<br>Stopped</center></html>");
        this.statusLabel.setFont(new Font("Arial", Font.BOLD, 16));
        mainPanel.add(this.statusLabel, gbc);

        // 按钮面板
        var buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        buttonPanel.setBackground(Color.WHITE);

        this.startButton = new JButton("Start Server");
        this.stopButton = new JButton("Stop Server");
        this.stopButton.setEnabled(false);

        this.startButton.setPreferredSize(new Dimension(120, 40));
        this.stopButton.setPreferredSize(new Dimension(120, 40));
        this.startButton.setFont(new Font("Arial", Font.BOLD, 14));
        this.stopButton.setFont(new Font("Arial", Font.BOLD, 14));

        this.startButton.addActionListener(e -> this.handleStartServer());
        this.stopButton.addActionListener(e -> this.handleStopServer());

        buttonPanel.add(this.startButton);
        buttonPanel.add(this.stopButton);

        // 标题
        var titleLabel = new JLabel("HTTP Server Control Panel", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        // 内容面板 - 包含状态标签和按钮
        var contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(Color.WHITE);
        contentPanel.add(mainPanel, BorderLayout.CENTER);
        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

        this.frame.add(titleLabel, BorderLayout.NORTH);
        this.frame.add(contentPanel, BorderLayout.CENTER);
    }

    private void handleStartServer() {
        try {
            this.controller.startServer();
            this.updateUIState(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this.frame, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void handleStopServer() {
        this.controller.stopServer();
        this.updateUIState(false);
    }

    private void updateUIState(boolean isRunning) {
        SwingUtilities.invokeLater(() -> {
            this.startButton.setEnabled(!isRunning);
            this.stopButton.setEnabled(isRunning);
            this.statusLabel.setText("<html><center>" + (isRunning ? "🟢" : "🔴") + " Server Status<br>" + (isRunning ? "Running on port 8080" : "Stopped") + "</center></html>");
        });
    }
}