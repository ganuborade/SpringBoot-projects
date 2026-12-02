package day16;

public class JoinDeadlockDemo {
    // References to hold the two threads
    private static Thread thread1;
    private static Thread thread2;

    public static void main(String[] args) {
        
        // Thread 1 task: tries to join Thread 2
        thread1 = new Thread(() -> {
            try {
                System.out.println("Thread 1 is running. Waiting for Thread 2 to finish...");
                // Introducing a small sleep to ensure Thread 2 starts up
                Thread.sleep(100); 
                
                thread2.join(); // Thread 1 waits for Thread 2
                System.out.println("Thread 1 finished."); // This will never execute
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // Thread 2 task: tries to join Thread 1
        thread2 = new Thread(() -> {
            try {
                System.out.println("Thread 2 is running. Waiting for Thread 1 to finish...");
                
                thread1.join(); // Thread 2 waits for Thread 1
                System.out.println("Thread 2 finished."); // This will never execute
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // Start both threads
        thread1.start();
        thread2.start();
    }
}

