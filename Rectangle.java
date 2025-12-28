package shapedBasdProject;

public class Rectangle implements TowDshaped {
	
	double l , w;
	
	
	Rectangle(double l , double w) {
		this.l=l;
		this.w=w;
		
	}
	
	 @Override
	 public void area() {
		 
		 double area  = l*w;
		 System.out.println("Area  of Rectangle is " + area + " sq.unit");
		 
		 
	 }

	 
	 @Override
	 public void perimeter() {
		 
		 double perimeter = 2*(l+w);
		 System.out.println("Perimeter  of Rectangle is " + perimeter + "unit");
		 
		 
	 }
}
