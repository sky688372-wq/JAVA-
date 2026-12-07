package api01;

public class Repeat {
	public static void main(String[] args) {
		String ssn = "991101-1234567";
		int hypenIndex = ssn.indexOf("-");
		String visiblePart = ssn.substring(0, hypenIndex);
		String masking = ssn.substring(hypenIndex + 1, ssn.length());
		String mark = "*".repeat(masking.length() - 1);

		System.out.println("주민번호 : " + ssn);
		System.out.println("주민번호 마스킹 결과 : " + visiblePart + "-" + masking.charAt(0) + mark);
	}
}