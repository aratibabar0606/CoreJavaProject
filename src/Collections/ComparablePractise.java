package Collections;

import java.util.ArrayList;

public class ComparablePractise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Student> studentarr=new ArrayList<>();

	}

}

class Student implements Comparable<Student>{
	int studentid;
	String studentname;
	
	
	Student(int id,String name){
		studentid=id;
		studentname=name;
	}


	@Override
	public int compareTo(Student o1) {
		// TODO Auto-generated method stub
		if(o1.studentname==this.studentname)
		return 0;
		else if()
	}
}