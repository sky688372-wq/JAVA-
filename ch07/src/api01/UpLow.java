package api01;

public class UpLow {
	public static void main(String[] args) {
		String str1 = "Java";
		String str2 = "JAVA";
		
		System.out.println("문자열 비교 : " + (str1.equals(str2)));
		
		String low1 = str1.toLowerCase();
		String low2 = str2.toLowerCase();
		
		System.out.println("문자열 비교 : " + (low1.equals(low2)));
	}
}
