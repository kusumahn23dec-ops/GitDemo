package basicsJavaPrograms;

public class AustralianTraffic implements CentralTraffic, ContinentalTraffic{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		CentralTraffic a1 = new AustralianTraffic();
		a1.greenGo();
		a1.redStop();
		a1.yellowGetReady();
		
		AustralianTraffic a2 = new AustralianTraffic();
		a2.walkOnSymbol();
		a2.greenGo();
		
		ContinentalTraffic a3 = new AustralianTraffic();
		a3.TrainSymbol();

	}

	@Override
	public void redStop() {
		// TODO Auto-generated method stub
		System.out.println("Red Stop");
	}

	@Override
	public void yellowGetReady() {
		// TODO Auto-generated method stub
		System.out.println("Yellow Get Ready");
	}

	@Override
	public void greenGo() {
		// TODO Auto-generated method stub
		System.out.println("Green Go");
	}
	
	public void walkOnSymbol()
	{
		System.out.println("Walk On Symbol");
	}

	@Override
	public void TrainSymbol() {
		// TODO Auto-generated method stub
		System.out.println("Train Symbol");
	}
}
