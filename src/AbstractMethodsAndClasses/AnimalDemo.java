package AbstractMethodsAndClasses;
//Interface
interface Animal {
 void bark();
}

//Dog class
class Dog implements Animal {

 @Override
 public void bark() {
     System.out.println("Dog is barking");
 }
}

//Main class

public class AnimalDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Dog d = new Dog();
	     d.bark();

	}
}
