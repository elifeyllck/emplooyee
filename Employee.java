package eylüll;

public class Employee {
	private String name;
	public double salary;
	private int hireYear,workHour;
	Employee(int hireYear,int workHour,double salary,String name){
		this.hireYear= hireYear;
		this.name= name;
		this.salary= salary;
		this.workHour= workHour;
			}
	public double tax() {
	if(this.salary>=1000) {
		return salary*0.03;
		
	}return 0.0;
	
		
	}public double bonus() {
		int ekstraHours=this.workHour-40;
		if( ekstraHours>0) {
		return ekstraHours*30;
		}return 0.0;
		
	}public double increasing() {
		 int year =2020-this.hireYear;
		 if (year<10) {
		return salary*0.5;
		}else if (year>10 && year<20) {
		return salary*0.1;
		}
		else {
			return salary*0.15;
		}
	}

}
