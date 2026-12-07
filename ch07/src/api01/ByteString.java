package api01;

public class ByteString {
	public static void main(String[] args) {
		byte[] b = {72, 101, 108, 108, 111, 32, 74, 97, 118, 97};
		
		// 1. 모든 수를 아스키 코드로 바꾼다. 
		String str1 = new String(b);
		System.out.println("Str1 = " + str1);
		
		// 2. java만 불러오기 -> 매가값이 바이트 배열, 시작 길이, 가져올 문자 개수
		String str2 = new String(b, 6, 4);
		System.out.println("str2 = " + str2);
		
		// 3. 이하 생략`
		String str3 = new String(b, 0, 5);
		System.out.println("str3 = " + str3);
		
	}
}
