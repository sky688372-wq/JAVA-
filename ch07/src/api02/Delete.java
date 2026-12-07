package api02;

public class Delete {
	public static void main(String[] args) {
		StringBuffer phone = new StringBuffer("[KR] 010-1234-5678");
		phone.delete(0, 5);
		System.out.println("앞부분 제거 : " + phone.toString());
	}
}
