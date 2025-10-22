package switchdemo;

import java.util.Scanner;

public class WhileDemo1 {

	public static void main(String[] args) {
		
		while(true) {
			Scanner input=new Scanner(System.in);
			String word=input.next();
			char a=word.charAt(0);
			if (a!='x' && a!='X') {
				System.out.println("Game continues");
			}
			else {
				System.out.println("Game over");
			}
		}

	}

}
