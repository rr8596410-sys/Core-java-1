package svpp;
import java.util.*;
public class Demo20 {
	public static void main(String[] args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101, "Prema");
		s.put(102, "Raji");
		s.put(103, "Spandhana");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("Raji"));
		System.out.println(s.size());
		s.remove("Prema");
		System.out.println(s);
	}
	

}
