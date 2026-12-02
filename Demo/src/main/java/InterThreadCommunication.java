
public class InterThreadCommunication 
{
	
		private static final Object lock = new Object();
	
		private static boolean isOddTurn = true;
	
		public static void main(String[] args) {
	
			Thread t1 = new Thread(() -> {
				for (int i = 1; i <= 5; i += 2) {
					synchronized (lock) {
						while (!isOddTurn) {
							try {
								lock.wait();
							} catch (InterruptedException e) {
								e.printStackTrace();
							}
						}
						System.out.println(i + " Current Thread name: " + Thread.currentThread().getName());
						isOddTurn = false;
						lock.notify();
					}
				}
			});
	
			Thread t2 = new Thread(() -> {
				for (int i = 2; i <= 6; i += 2) {
					synchronized (lock) {
						while (isOddTurn) {
							try {
								lock.wait();
							} catch (InterruptedException e) {
								e.printStackTrace();
							}
						}
						System.out.println(i + " Current Thread name: " + Thread.currentThread().getName());
						isOddTurn = true;
						lock.notify();
					}
				}
			});
	
			t1.setName("Odd-Thread");
			t2.setName("Even-Thread");
	
			t1.start();
			t2.start();
		}
	
}
