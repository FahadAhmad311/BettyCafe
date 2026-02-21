package BettyCafeSimulation;
import java.util.Random;

public class Customer extends Thread {
    private final BettyCafeSimulation gui;
    private final Random random = new Random();

    public Customer(String name, BettyCafeSimulation gui) {
        super(name);
        this.gui = gui;
    }

    @Override
    public void run() {
        while (gui.isRunning()) {
            int choice = random.nextInt(7); 
            
            switch (choice) {
                case 0: 
                    gui.log(getName() + " wants a coffee.");
                    gui.getBuffet().takeItems(0, 0, 1, getName());
                    gui.log(getName() + " takes a coffee and drinks for a random time.");
                    gui.simulateTime(500, 1500);
                    gui.log(getName() + " finished drinking.");
                    break;
                case 1: 
                    gui.log(getName() + " wants a tea.");
                    gui.getBuffet().takeItems(0, 1, 0, getName());
                    gui.log(getName() + " takes a tea and drinks for a random time.");
                    gui.simulateTime(500, 1500);
                    gui.log(getName() + " finished drinking.");
                    break;
                case 2: 
                    gui.log(getName() + " wants tea and cake.");
                    gui.getBuffet().takeItems(1, 1, 0, getName());
                    gui.log(getName() + " takes tea and cake and eats for a random time.");
                    gui.simulateTime(1000, 2000);
                    gui.log(getName() + " finished eating.");
                    break;
                case 3: 
                    gui.log(getName() + " wants coffee and cake.");
                    gui.getBuffet().takeItems(1, 0, 1, getName());
                    gui.log(getName() + " takes coffee and cake and eats for a random time.");
                    gui.simulateTime(1000, 2000);
                    gui.log(getName() + " finished eating.");
                    break;
                case 4: 
                    gui.log(getName() + " wants a cake.");
                    gui.getBuffet().takeItems(1, 0, 0, getName());
                    gui.log(getName() + " takes a cake and eats for a random time.");
                    gui.simulateTime(800, 1500);
                    gui.log(getName() + " finished eating.");
                    break;
                case 5: 
                    gui.log(getName() + " listens to music for a random time.");
                    gui.simulateTime(1000, 2500);
                    gui.log(getName() + " finished listening to music.");
                    break;
                case 6: 
                    gui.getPiano().play(getName());
                    break;
            }
            gui.simulateTime(500, 1500);
        }
    }
}