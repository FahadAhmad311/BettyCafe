package BettyCafeSimulation;
import javax.swing.*;
import java.awt.*;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

public class BettyCafeSimulation extends JFrame {
	private JSpinner custSpinner, staffSpinner, cakeSpinner, teaSpinner, coffeeSpinner;
    private JTextArea outputArea;
    private JButton startBtn, addCustomerBtn;
    private JSlider speedSlider;
    private volatile boolean isRunning = false;
    private volatile int baseSpeedMs = 1000; 
    private AtomicInteger customerCounter = new AtomicInteger(0);
    private AtomicInteger staffCounter = new AtomicInteger(0);

    private Buffet buffet;
    private Piano piano;

    public BettyCafeSimulation() {
        setTitle("Betty's Cafe Simulation");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel configPanel = new JPanel(new GridLayout(2, 5, 5, 5));
        configPanel.setBorder(BorderFactory.createTitledBorder("Initial Settings"));

        custSpinner = new JSpinner(new SpinnerNumberModel(6, 6, 50, 1)); 
        staffSpinner = new JSpinner(new SpinnerNumberModel(3, 1, 10, 1));
        cakeSpinner = new JSpinner(new SpinnerNumberModel(2, 0, 50, 1));
        teaSpinner = new JSpinner(new SpinnerNumberModel(2, 0, 50, 1));
        coffeeSpinner = new JSpinner(new SpinnerNumberModel(2, 0, 50, 1));

        configPanel.add(new JLabel("Customers (N>5):"));
        configPanel.add(new JLabel("Staff:"));
        configPanel.add(new JLabel("Initial Cakes:"));
        configPanel.add(new JLabel("Initial Teas:"));
        configPanel.add(new JLabel("Initial Coffees:"));

        configPanel.add(custSpinner);
        configPanel.add(staffSpinner);
        configPanel.add(cakeSpinner);
        configPanel.add(teaSpinner);
        configPanel.add(coffeeSpinner);

        add(configPanel, BorderLayout.NORTH);
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Simulation Output"));
        add(scrollPane, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel();
        startBtn = new JButton("Start Simulation");
        addCustomerBtn = new JButton("Add Customer Dynamically");
        addCustomerBtn.setEnabled(false);

        speedSlider = new JSlider(100, 2000, 1000); 
        speedSlider.setInverted(true); 

        controlPanel.add(startBtn);
        controlPanel.add(addCustomerBtn);
        controlPanel.add(new JLabel("Slow"));
        controlPanel.add(speedSlider);
        controlPanel.add(new JLabel("Fast"));

        add(controlPanel, BorderLayout.SOUTH);

        startBtn.addActionListener(e -> startSimulation());

        addCustomerBtn.addActionListener(e -> {
            int id = customerCounter.incrementAndGet();
            log("System: Dynamically adding Client-" + id);
            new Customer("Client-" + id, this).start();
        });

        speedSlider.addChangeListener(e -> {
            baseSpeedMs = speedSlider.getValue();
        });
    }

    private void startSimulation() {
        if (isRunning) return;
        isRunning = true;
        startBtn.setEnabled(false);
        addCustomerBtn.setEnabled(true);

        int initialCustomers = (int) custSpinner.getValue();
        int initialStaff = (int) staffSpinner.getValue();
        int cakes = (int) cakeSpinner.getValue();
        int teas = (int) teaSpinner.getValue();
        int coffees = (int) coffeeSpinner.getValue();

        log("Starting program with " + initialCustomers + " clients and " + initialStaff + " staff");
        
        buffet = new Buffet(cakes, teas, coffees, this);
        piano = new Piano(this);

        buffet.printState();

        for (int i = 0; i < initialStaff; i++) {
            int id = staffCounter.incrementAndGet();
            String type = (i % 3 == 0) ? "Cakes" : (i % 3 == 1) ? "Teas" : "Coffees";
            new Staff("Staff-" + id, type, this).start();
        }
        for (int i = 0; i < initialCustomers; i++) {
            int id = customerCounter.incrementAndGet();
            new Customer("Client-" + id, this).start();
        }
    }

    public void log(String message) {
        SwingUtilities.invokeLater(() -> {
            outputArea.append(message + "\n");
            outputArea.setCaretPosition(outputArea.getDocument().getLength());
        });
    }

    public void simulateTime(int minScale, int maxScale) {
        try {
            int sleepTime = (minScale + new Random().nextInt(maxScale - minScale + 1)) * (baseSpeedMs / 500);
            Thread.sleep(sleepTime);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public Buffet getBuffet() { return buffet; }
    public Piano getPiano() { return piano; }
    public boolean isRunning() { return isRunning; }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new BettyCafeSimulation().setVisible(true);
        });
    }
}