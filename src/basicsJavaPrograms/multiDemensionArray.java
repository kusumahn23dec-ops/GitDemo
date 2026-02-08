package basicsJavaPrograms;

import java.util.Arrays;

public class multiDemensionArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[][] = new int[2][3];
		
		a[0][0] = 2;
		a[0][1] = 4;
		a[0][2] = 5;
		a[1][0] = 3;
		a[1][1] = 4;
		a[1][2] = 7;

		for(int[] row : a)
		{
			for(int num : row)
			{
				System.out.print(num + " ");
			}
			System.out.println();
		}
		
		System.out.println("A array =" + Arrays.deepToString(a));
		
		
		
		
		int b[][] = {{5,6,1}, {4, 8,9}};
		
	for(int[] row : b)
	{
		for(int num : row)
		{
			System.out.print(num + " ");
		}
		System.out.println();
	}
	
	System.out.println("b array =" + Arrays.deepToString(b));
	
	}

}
