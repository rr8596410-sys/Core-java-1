package svpp;
import java.util.*;
public class Demo18 {
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("Raji");
		s.add("Vani");
		s.add("Prema");
		s.add("Nandhu");
		System.out.println("students"+s);
		System.out.println(s.get(0));
		s.set(1, "kiran");
		System.out.println("students"+s);
		s.remove("Nandhu");
		System.out.println("student"+s);
		System.out.println("size"+s.size());
		System.out.println("is Raji present"+s.contains("Raji"));
			}

}
