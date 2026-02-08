package basicsJavaPrograms;

public class programstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		String s1 = "Payment $100 paid";
		s1.charAt(8);
		System.out.println(s1.charAt(8));
		String s2 = "Payments $100 paid";
		s2.indexOf("$");
		System.out.println(s2.indexOf("$"));
         s2.substring(9);
         System.out.println(s2.substring(9));
         
         s2.toLowerCase();
         System.out.println(s2.toLowerCase());
         System.out.println(s2.toUpperCase());
         String s3 = "  Kusuma  h n ";
         s3.trim();
         System.out.println(s3);
         System.out.println(s3.trim());
         System.out.println(s3.length());
         
	}

}
