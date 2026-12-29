package svpp;
interface Calculates{
	double add();
	double sub();
	double mul();
	
}
class Are implements Calculates{
	public double add(double a,double b) {
		return a+b;
	}
		public double sub(double a,double b) {
		return a-b;
		}
		public double mul(double a,double b) {
		return a*b;
	}
		public double add() {
			return 0;
		}
		public double sub() {
			return 0;
		}
		public double mul() {
			return 0;
		}
}

public class Demo17 {
public static void main(String[] args) {
	Are a=new Are();
	a.add(10,30);
	a.sub(23,324);
	a.mul(33,37);
}
}
