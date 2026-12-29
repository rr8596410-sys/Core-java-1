package svpp;
class Wildani{
	void sound() {
		System.out.println("Animal makes sound");
	}
}
class Tiger extends Wildani{
	@Override
	void sound() {
		System.out.println("animal makes sound");
	}
}
class Rat extends Wildani{
	@Override
	void sound() {
		System.out.println("cat meows");
	}
}
public class Demo14 {
	public static void main(String[] args) {
		Wildani w;
		w=new Tiger();
		w.sound();
		w=new Rat();
		w
		.sound();
	}
}
