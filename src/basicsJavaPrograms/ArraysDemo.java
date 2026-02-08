package basicsJavaPrograms;

public class ArraysDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = new int[5];

		a[0] = 10;
		a[1] = 20;
		a[2] = 50;
		a[3] = 40;
		a[4] = 30;
		
		int b[]= {1, 4, 3, 5, 6};
		
		for(int i=0; i<a.length; i++)
		{
			System.err.println(a[i]);
		}
		
		for(int i=0; i<b.length; i++)
		{
			System.err.println(b[i]);
		}
		
	}

}
