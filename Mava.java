import java.util.*;
public class Mava{
	public static void main(String[]args){
		Scanner sc = new Scanner(System.in);
		System.out.print("бир сан жазыныз:");
		int number = sc.nextInt();

		String binary = Integer.toBinaryString(number);
		System.out.println("бинардык код:"+ binary);
	}
}