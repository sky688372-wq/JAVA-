package api01;

public class CharClass {
	public static void main(String[] args) {
		char[] c= {'h', 'e', 'l', 'l', 'o'};
		String s1 = new String(c);
		System.out.println("s1 = " + s1);
		
		String s2 = new String(c, 1, 3); // char 배열을 인덱스 1번부터 3개 가져온다는 의미
		System.out.println("s2 = " + s2);
		
		
		
	}
}
