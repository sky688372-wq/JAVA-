package api02;

public class SubStringBuffer {
	public static void main(String[] args) {
		// SubString는 원본에 영향을 미치지 않는다.
		StringBuffer stb = new StringBuffer("This");
		System.out.println("stb = " + stb.append(" is pencil"));
		
		// --------------------------------------------------------
		
		System.out.println("stb = " + stb.insert(8, "my "));
		System.out.println("stb = " + stb.toString());
		
		System.out.println("stb = " + stb.substring(8));
		
		
		
	}
}
