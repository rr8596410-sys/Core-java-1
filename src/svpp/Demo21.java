package svpp;

public class Demo21 {
	public static void main(String[] args) {
		int age=24;
		if(age<22) {
			throw new ArithmeticException(
				"Not eligible to vote"
			);
			}
		System.out.println("Eligible to vote");	
		}
	}
