package Polymorphism;

class Sports {
    public void play() {
        System.out.println("Playing a sport.");
    }
}

class Football extends Sports {
    @Override
    public void play() {
        System.out.println("Playing Football.");
    }
}

class Basketball extends Sports {
    @Override
    public void play() {
        System.out.println("Playing Basketball.");
    }
}

class Rugby extends Sports {
    @Override
    public void play() {
        System.out.println("Playing Rugby.");
    }
}

public class SportsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Sports s1 = new Football();
	        Sports s2 = new Basketball();
	        Sports s3 = new Rugby();

	        s1.play();
	        s2.play();
	        s3.play();

	}

}
