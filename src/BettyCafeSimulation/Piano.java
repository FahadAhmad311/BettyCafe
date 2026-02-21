package BettyCafeSimulation;
import java.util.concurrent.Semaphore;

public class Piano {
    private final Semaphore seats = new Semaphore(2, true); 
    private final BettyCafeSimulation gui;

    public Piano(BettyCafeSimulation gui) {
        this.gui = gui;
    }

    public void play(String customerName) {
        try {
            seats.acquire();
            gui.log(customerName + " wants to play the piano.");
            gui.log(customerName + " plays the piano for a random time.");
            gui.simulateTime(1000, 3000); 
            gui.log(customerName + " finished playing the piano.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            seats.release();
        }
    }
}