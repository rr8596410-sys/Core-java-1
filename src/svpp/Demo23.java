package svpp;

public class Demo23 {
	public static void main(String[] args) {
		try {
			int a=10/0;
			int arr[]= {10,20,30,40};
			System.out.println(arr[5]);
		}
		catch(ArithmeticException e) {
			System.out.println("Premmaa  praneeeth");
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
		catch(Exception e) {
			System.out.println("General error");
		}
	}
}
