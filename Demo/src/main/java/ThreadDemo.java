public class ThreadDemo {
	public static void main(String[] args) {

		Thread oddThread = new Thread(() -> {
			for (int i = 1; i <= 9; i += 2) {
				
				System.out.println("Odd Thread: " + i);
				try {

					Thread.sleep(50);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});

		Thread evenThread = new Thread(() -> {
			for (int i = 2; i <= 10; i += 2) {

				System.out.println("Even Thread: " + i);
				try {

					Thread.sleep(50);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		});

		Thread.currentThread().setName("MyThread");
		System.out.println(Thread.currentThread().getName());
		oddThread.start();
		evenThread.start();
	}
}
