package practice_java;

public class demo {
	public static void main(String args[]) {
		System.out.println("print");
		demo objDemo =new demo();
		objDemo.newProgram(10);
	}


public void newProgram(int a) {
	if (a%2==0) {
		System.out.println("even");
	}else {
		System.out.println("odd");
		System.out.print(false);
	}
}
}