package svpp;

class A{
	void run() {
		System.out.println("Running");
	}
}

	class B extends A{
		void stop() {
			System.out.println("Stopped");
		}
	}
	public class Demo6{
		public static void main(String[] args) {
			B b=new B();
			b.run();
			b.stop();
		}
	}

//}
