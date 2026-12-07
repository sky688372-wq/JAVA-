package api02;

public class Reverse {
	public static void main(String[] args) {
		StringBuffer stb = new StringBuffer("java");
		System.out.println("stb = " + stb.toString());
		stb.reverse();
		System.out.println();
		System.out.println("stb reverse = " + stb.toString());
		
		StringBuffer str = new StringBuffer(stb);
		System.out.println("str = " + str.toString());
		
		
		// ------------------------------
		
		
	}
}
