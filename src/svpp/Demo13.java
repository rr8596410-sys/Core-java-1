package svpp;

class Sum{
	void add(float a) {
		System.out.println(a);
	}
	void add(float a, float b) {
		System.out.println(a+b);
	}
	void add(float a,float b,float c) {
		System.out.println(a+b+c);
	}
}
public class Demo13 {
	public static void main(String[] args) {
		Sum s=new Sum();
		s.add(10);
		s.add(10f,20f);
		s
		.add(10f,20f,30f);
	}
}
