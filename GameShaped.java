package shapedBasdProject;

import java.util.Scanner;

public class GameShaped {
	
	Scanner Sc = new Scanner(System.in);
	
	{
		System.out.println("===========Game Has Started=======");	
	}
	
	
		public void selectShaped() {
			System.out.println("Press  1 for ==> 2D Shaped");
			System.out.println("Press  2 for ==> 3D Shaped");
			
			int choice = Sc.nextInt();
			if (choice == 1) {
				System.out.println("You have Select 2D Shaped");
				TowDshaped t1 = selectTwoDshaped();
				t1.area();
				t1.perimeter();
			}else if (choice == 2) {
				System.out.println("You have Select 3D Shaped");
				ThreeDshaped t1 = selectThreeDshaped();
				t1.volume();
				t1.lsa();
				t1.tsa();
				
			}else {
				System.out.println("You have Invalid Entered Choice");
				selectShaped();
			}
				
	}
		
		public TowDshaped  selectTwoDshaped() {
			System.out.println("Press  1 for ==> Circle");
			System.out.println("Press  2 for ==> Rectangle");
			
			int choice = Sc.nextInt();
			if(choice==1) {
				System.out.println("you have Selected Circle");
			   System.out.println("Enter the radius");
			 double r = Sc.nextDouble();  
			 return new  Circle(r);
			
		
			}else if(choice == 2) {
				System.out.println("You have Selected Rectangle ");
				System.out.println("Enter the Length");
				double l = Sc.nextDouble();
				System.out.println("Enter the Width");
				double w = Sc.nextDouble();
				return new Rectangle(l,w);	
			}
			else {
				System.out.println("You have Invalid Enterd Choices:");
				return selectTwoDshaped();
				
			}
		}
		
		public ThreeDshaped selectThreeDshaped() {
			System.out.println("Press  1 for ==> Cylinder");
			System.out.println("Press  2 for ==> Cube");
			
			int choice = Sc.nextInt();
			if(choice == 1) {
				System.out.println("you have Selected Cylinder");
				   System.out.println("Enter the radius");
				 double r = Sc.nextDouble();  
				 System.out.println("Enter the Height");
				 double h = Sc.nextDouble();
				 return new Cylinder(r,h);
				 
			}else if(choice == 2) {
				System.out.println("You have Selected Cube ");
				System.out.println("Enter the radius");
				double a = Sc.nextDouble();
				
				return new  Cube(a);	
			}
			else {
				System.out.println("You have Invalid Enterd Choices:");
				return selectThreeDshaped();
			}	
			
		}
	
	}
