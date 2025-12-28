package shapedBasdProject;

public class  Cube  implements ThreeDshaped{
	
	double  a;
	
	Cube(double a){
		this.a=a;
		
	}
	
	 @Override
	public void volume() {
		double vol = a*a*a;
		
			
			System.out.println("Volume of Cube Is: " + vol + "cu.unit");
			
		}
		
		
		@Override
		public void lsa() {
			double lsa = 4*a*a;
			
			System.out.println("LSA of Cube Is : " + lsa + "sq.unit");
			
		}
		
		
	     @Override
		public void tsa() {
			double tsa = 6*a*a;
			
			System.out.println("TSA of cube Is : " + tsa + "sq.unit");
			
		}


		
	}
	


