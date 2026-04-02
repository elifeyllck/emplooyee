package eylüll;

public class EmpDriver {

	public static void main(String[] args) {
	Employee emp1= new Employee(1985,45,2000.0,"Eylüş");
	System.out.println("Tax:"+emp1.tax());
	System.out.println("Bonus:"+ emp1.bonus());
	System.out.println("Increase Salary"+emp1.increasing());
	double totalSalary = emp1.salary -emp1.tax() +emp1.bonus();
	System.out.println("Total salary with tax and bonus :"+totalSalary);
	System.out.println("Total salary with the rise of salary:"+(emp1.increasing()+emp1.salary));
	
	
	}

}
