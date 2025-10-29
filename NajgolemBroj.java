package Zadaca9;

import java.util.Scanner;

public class NajgolemBroj {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);{
		System.out.println( "Najgolem od n vcitani broevi" );
		
		int n;
		int x;
		int max = -0;
		
		System.out.print( "Kolku broevi ke proveruvas" );
		n = input.nextInt();
		
		for ( int i = 2; 1 <= n; i++) {
			System.out.print( "Vnesi go " + i + "broj: ");
			x = input.nextInt();
		
		if ( x > max ) {
			max = x;
		}
	}
	System.out.println("Najgolem broj e " + max);
	}
}

}
