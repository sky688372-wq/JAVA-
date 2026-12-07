package api01;

public class Valueof {
	public static void main(String[] args) {
		char[] code = { 'J', 'A', 'V', 'A', '-', '2', '0', '2', '6' };

		String full = String.valueOf(code);
		String year = String.valueOf(code, 5, 4);
		
		System.out.println("전체 문자 : " + full);
		System.out.println("연도 문자 : " + year);
	}
}