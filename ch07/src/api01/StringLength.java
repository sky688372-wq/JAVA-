package api01;

public class StringLength {
	public static void main(String[] args) {
		String ssn = "040101-3456789";
		int length = ssn.length();
		
		if (length == 14) {
			System.out.println("주민번호 자릿수가 맞습니다.");
		} else {
			System.out.println("주민번호 자릿수가 맞지 않습니다.");
		}
	}
}
