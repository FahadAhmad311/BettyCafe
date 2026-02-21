package BettyCafeSimulation;
import java.util.Random;

public class Staff extends Thread {
    private final String productType;
    private final BettyCafeSimulation gui;
    private final Random random = new Random();

    public Staff(String name, String productType, BettyCafeSimulation gui) {
        super(name);
        this.productType = productType;
        this.gui = gui;
    }

    @Override
    public void run() {
        while (gui.isRunning()) {
            gui.simulateTime(2000, 5000); 
            
            int amount = random.nextInt(3) + 1; 
            
            if (productType.equals("Cakes")) {
                gui.getBuffet().addItems(amount, 0, 0, getName());
            } else if (productType.equals("Teas")) {
                gui.getBuffet().addItems(0, amount, 0, getName());
            } else if (productType.equals("Coffees")) {
                gui.getBuffet().addItems(0, 0, amount, getName());
            }
            
            gui.log(getName() + " returns to kitchen.");
        }
    }
}