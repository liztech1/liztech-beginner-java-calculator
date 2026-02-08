import java.util.*;

public class ClassName {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.print("a: ");
		double a = sc.nextDouble();

		System.out.print("b: ");
		double b = sc.nextDouble();

		System.out.print("Operation: ");
		String operation = sc.next();

		if (operation.equals("+")) {
			System.out.println(a + b);
		}
		else if (operation.equals("-")) {
			System.out.println(a - b);
		}
		else if (operation.equals("*")) {
			System.out.println(a * b);
		}
		else if (operation.equals("/") && b != 0) {
			System.out.println(a / b);
		}
		else if (operation.equals("/") && b == 0) {
			System.out.println("MATH ERROR!");
		}
		else if (operation.equals("%") && b != 0) {
			System.out.println(a % b);
		}
		else if (operation.equals("%") && b == 0) {
			System.out.println("MATH ERROR!");
		}
		else {
			System.out.println("INVALID INPUT!");
		}
		sc.close();
	}
}