package api01;

public class SubString {
	public static void main(String[] args) {
		String email = "winter2026@example.com";
		int loca = email.indexOf('@');
		
		System.out.println();

		String id = email.substring(0, loca);
		String domain = email.substring(loca + 1);
		
		System.out.println("id : " + id);
		System.out.println("domian : " + domain);
	}
}