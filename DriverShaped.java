package shapedBasdProject;

import java.util.Scanner;

public class DriverShaped {
	public static void main(String [] args ) {
		Scanner Sc= new Scanner (System.in);
		GameShaped g = new GameShaped();
		char c;
		do {
			g.selectShaped();
		      System.out.println("Press Y/y to Continue...");
		      c = Sc.next().charAt(0);
			
		}while(c=='y' || c == 'y' );
		
		      System.out.println("========= Thank You !! Game Ends =====");
			
		}
		
	
	}


