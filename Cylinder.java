package shapedBasdProject;

public class Cylinder  implements ThreeDshaped{
	
	double r , h;
	
	Cylinder(double r , double h){
		this.r=r;
		this.h=h;
	}
	
	
	@Override
	public void volume() {
		double vol = Math.PI*r*r*h;
		
		System.out.println("Volume of Cylinder Is: " + vol + "cu.unit");
		
	}
	
	
	@Override
	public void lsa() {
		double lsa = 2*Math.PI*r*h;
		
		System.out.println("LSA of Cylinder Is : " + lsa + "sq.unit");
		
	}
	
	
     @Override
	public void tsa() {
		double tsa = 2*Math.PI*r*(r+h);
		
		System.out.println("TSA of Cylinder Is : " + tsa + "sq.unit");
		
	}
	

}
