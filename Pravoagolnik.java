package Zadaci;
import java.util.Scanner;
public class Pravoagolnik{
public static void main(String[]args) {
	
	double str1 = 0, str2 = 0, povrsina, perimetar;
	Scanner tastatura = new Scanner(System.in);
			System.out.println("Programata presmetuva perimetar i plostina na pravoagolnik");
			
			System.out.println("Vnesete dolzina na edna str");
			str1 = tastatura.nextDouble();
			
			System.out.println("Vnesete dolzina na druga str");
			str2 = tastatura.nextDouble();
			
			povrsina = str1*str2;
			perimetar = 2*str1 + 2*str2 ;
			
			System.out.println();
			System.out.println("Perimetarot e:" +perimetar);
			
			System.out.println("Plostinata e:" +povrsina);
}

}
