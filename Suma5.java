package Zadaci;
import java.util.Scanner;
public class Suma5 {

	public static void main(String[] args) {
		int a,b,c,d,e;
		int sumap = 0;
		int sumanep = 0;
		
		Scanner tastatura = new Scanner(System.in);

		System.out.println("Vnesete go prviot broj");
		a = tastatura.nextInt();
		
		System.out.println("Vnesete go prviot broj");
		b = tastatura.nextInt();
		
		System.out.println("Vnesete go prviot broj");
		c = tastatura.nextInt();
		
		System.out.println("Vnesete go prviot broj");
		d = tastatura.nextInt();
		
		System.out.println("Vnesete go prviot broj");
		e = tastatura.nextInt();
		
		if(a%2==0) {sumap += a;}
		else {sumanep += a;}
		
		if(b%2==0) {sumap += a;}
		else {sumanep += a;}
		
		if(c%2==0) {sumap += a;}
		else {sumanep += a;}
		
		if(d%2==0) {sumap += a;}
		else {sumanep += a;}
		
		if(e%2==0) {sumap += a;}
		else {sumanep += a;}
		
		
	}

}
