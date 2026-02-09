package TimeComplexity;
import java.util.*;
class Main{
	public int sum(int n) {
		return n*(n+1)/2;
	}
	
}
public class SumOfNaturalNumbers {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int num = scanner.nextInt();
		Main m = new Main();
//		m.sum(num);
		System.out.println(m.sum(num));
 	}
}
