package api02;

public class ToString {
	public static void main(String[] args) {
		StringBuffer stb = new StringBuffer("java, Python");
		System.out.println(stb.toString());
		
		System.out.println();
		System.out.println();
		
		// ---------------------------------
		
		String str1 = stb.toString();
		System.out.println("str1 = " + str1);
		
		// -----------------------
		
		String str2 = stb.toString().toUpperCase();
		System.out.println("str2 = " + str2);
		
	}
}
