package svpp;
abstract class Dom{
	abstract void sound();
	void eat() {
		System.out.println("Animals are sleeping");
	}
}
class Fish extends Dom{
	@Override
	void sound() {
		System.out.println("Fish swimming");
	}
}
class Rabbit extends Dom{
	@Override
	void sound() {
		System.out.println("Rabbit eating carrot");
	}
}
public class Demo15 {
	public static void main(String[] args) {
		Fish f=new Fish();
		f.sound();
		f.eat();
		Rabbit r=new Rabbit();
		r.sound();
		
	}
}
