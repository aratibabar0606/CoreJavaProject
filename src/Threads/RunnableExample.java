package Threads;

public class RunnableExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CalculateSalary c=new CalculateSalary();
		
		Thread  t1=new Thread(c);
		Thread  t2=new Thread(c);
		Thread  t3=new Thread(c);
		
		t1.start();
		t2.start();
		t3.start();
		
		try {
			t1.join();
			t2.join();
			t3.join();
		}
		catch(Exception e) {
			
		}
		System.out.println("count="+CalculateSalary.count);

	}

}

class CalculateSalary implements Runnable{

	
	static int count=0;
	static void increment() {
		count++;
	}
	@Override
	public synchronized void run() {
		// TODO Auto-generated method stub
		int sum=0;
		for(int i=0;i<100;i++) {
			sum=sum+i;
			
		}
		for(int j=0;j<100;j++)
			increment();
		
		System.out.println("salary="+sum+Thread.currentThread().getName());
		
	}
	
}
