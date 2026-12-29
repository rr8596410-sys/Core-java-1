package svpp;
interface Mal{
	void sound();
	void eat();
}
class Frog implements Mal{
	public void sound() {
		System.out.println("Vani dog are same");
	}
	public void eat() {
		System.out.println("Prema and pig twins");
	}
}
public class Demo16 {
	public static void main(String[] args) {
		Frog f=new Frog();
		f.sound();
		f.eat();
	}

}
