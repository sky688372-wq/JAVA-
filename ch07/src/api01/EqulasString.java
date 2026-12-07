package api01;

public class EqulasString {
	public static void main(String[] args) {
		String str1 = new String("최가을");
		String str2 = new String("최가을");

		if (str1 != str2) { // 주소가 같지 않다면...
			System.out.println("다른 string 객체 참조");
		}

		if (str1.equals(str2)) { // 가진 값이 같다면...
			System.out.println("같은 문자열을 가진 객체");
		}
	}
}