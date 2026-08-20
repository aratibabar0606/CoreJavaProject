package DataTypes;

public class Method {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double Salary=CalculateSalary(30000,2000,1000);
		System.out.println("Total salary="+Salary);

	}
	
	public static double CalculateSalary(double basic,double hra,double tax) {
		double totalsal=basic+hra-tax;
		return totalsal;
	}

}
