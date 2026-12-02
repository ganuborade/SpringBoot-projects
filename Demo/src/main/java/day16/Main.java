package day16;

public class Main {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		Thread t1=new MyThread();
		Thread t2=new MyThread2();
		System.out.println("currect thread name is "+Thread.currentThread().getName());
		t1.start();
		t2.start();
		t1.join();
		
		for(int i=9;i<=10;i++)
		{
			
				System.out.println(i);
			
		}
	}

}
class MyThread extends Thread
{

	@Override
	public void run() {
		for(int i=5;i<=8;i++)
		{
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				System.out.println(i);
			
		}
	}
	
}
class MyThread2 extends Thread
{

	@Override
	public void run() {
		// TODO Auto-generated method stub
		for(int i=1;i<=4;i++)
		{
			
				System.out.println(i);
			
		}
	}
	
}