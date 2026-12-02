
public class Ex5 {

	public static final Object lock = new Object();
	public static boolean isOdd = true;

	public static void main(String[] args) {
		Thread t1 = new Thread(() -> {

			for (int i = 1; i <= 5; i += 2) {
				synchronized (lock) {
					while (!isOdd) {
						try {
							lock.wait();
						} catch (InterruptedException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
				
				System.out.println("Even " + i);
				isOdd = false;
				lock.notify();
				}
			}
		});

		Thread t2 = new Thread(() -> {

			for (int i = 2; i <= 6; i += 2) {
				synchronized (lock) {
					while (isOdd) {
						try {
							lock.wait();
						} catch (InterruptedException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
				
				System.out.println("Odd " + i);
				isOdd = true;
				lock.notify();
				}
			}
		});
		
		
		t1.start();
		t2.start();
	}
}
