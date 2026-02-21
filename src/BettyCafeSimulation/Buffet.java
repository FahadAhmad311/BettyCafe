package BettyCafeSimulation;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Buffet {
    private int cakes, teas, coffees;
    private final Lock lock = new ReentrantLock();
    private final Condition condition = lock.newCondition();
    private final BettyCafeSimulation gui;

    public Buffet(int cakes, int teas, int coffees, BettyCafeSimulation gui) {
        this.cakes = cakes;
        this.teas = teas;
        this.coffees = coffees;
        this.gui = gui;
    }

    public void takeItems(int reqCakes, int reqTeas, int reqCoffees, String customerName) {
        lock.lock();
        try {
            while (cakes < reqCakes || teas < reqTeas || coffees < reqCoffees) {
                gui.log(customerName + " waits.");
                condition.await(); 
            }
            cakes -= reqCakes;
            teas -= reqTeas;
            coffees -= reqCoffees;
            printState();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    }

    public void addItems(int c, int t, int cof, String staffName) {
        lock.lock();
        try {
            cakes += c;
            teas += t;
            coffees += cof;
            
            String items = "";
            if (c > 0) items += c + " cakes";
            if (t > 0) items += t + " teas";
            if (cof > 0) items += cof + " coffees";
            
            gui.log(staffName + " brings " + items + ".");
            printState();
            condition.signalAll(); 
        } finally {
            lock.unlock();
        }
    }

    public void printState() {
        gui.log(String.format("Buffet (%d cakes, %d teas, %d coffees)", cakes, teas, coffees));
    }
}