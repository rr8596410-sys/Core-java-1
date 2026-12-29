package svpp;

public class Employee {
	int age;
	String name,college;
	Employee (String college,int age,String name){
		this.college=college;
		this.age=age;
		this.name=name;
	}
	void display() {
		System.out.println(college);
		System.out.println(age);
		System.out.println(name);
	}
	public static void main(String[] args) {
		Employee e=new Employee("Svpp",19,"Raji");
		e.display();
		Employee e1=new Employee("BSR",20,"Prema");
		e1.display();
	}
}
