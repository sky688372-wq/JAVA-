package api02;

public class Append {
	public static void main(String[] args) {
		// 중요한 것은 기존에만들어진 버퍼를 게속 사용하고 있다.
		
		StringBuffer stb1 = new StringBuffer("java programming");
		StringBuffer stb2 = new StringBuffer(" running");
		
		StringBuffer stb3 = stb1.append(" project");
		
		// 원본이 업데이트되고 해당 값을 리턴하는 특성이 있음
		System.out.println("stb1 = " + stb1);
		System.out.println("stb3 = " + stb3);
		
		System.out.println();
		
		System.out.println("ab2 = " + stb2.toString());
		StringBuffer stb4 = stb1.append(stb2.toString());
		
		System.out.println("stb1 = " + stb1);
		System.out.println("stb3 = " + stb3);
		System.out.println("stb4 = " + stb4);
		
	}
}
