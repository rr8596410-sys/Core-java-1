package svpp;

import java.io.*;

public class Demo22 {
	static void readFile() throws IOException{
		FileReader file=new FileReader("Student.txt");
		file.close();
	}
	public static void main(String[] args) {
		try {
			readFile();
		}
		catch(IOException e) {
			System.out.println("Prema had lover pranneth");
		}
	}

}
