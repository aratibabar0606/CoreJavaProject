package Threads;

public class ThreadExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		NewThread1 t=new NewThread1();
		t.start();

		NewThread22 t2=new NewThread22();
		t2.start();
		
		
		
		try {
			t.join();
			t2.join();
		}
		catch(Exception e) {
			
		}
		System.out.println("This is the main Thread");
	}

}

class NewThread1 extends Thread{
	public void run() {
		System.out.println("New Thread is running");
	}
}

class NewThread22 extends Thread{
	public void run() {
		System.out.println("New Thread 2 is running");
	}
}