package basicsJavaPrograms;

public class childClassDemo extends parentClassDemo{
	
	public void engine()
	{
		System.out.println("New engine");
	}
	public void colour() {
		System.out.println(color);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		childClassDemo c1 = new childClassDemo();
		c1.colour();
		c1.engine();
		c1.Gear();
		c1.breaks();
		c1.audioSystem();

	}

}
