package svpp;

public class Demo5 {
	static void dog() {
		System.out.println("Hello");
	}
	static void dog(int a, int b) {
	System.out.println("Hi");
	}
	static void dog(int d, float c) {
		System.out.println("Bye");
	}
	public static void main(String[] args) {
		dog();
		dog(10,20);
		dog(10,20f);
	}
}
