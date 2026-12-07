package api01;

public class Replace {
	public static void main(String[] args) {
		String oldstr = "이제 가을이 시작됩니다.";
		String neWstr = oldstr.replace("겨울", "가을");
		
		System.out.println("oldstr : " + oldstr);
		System.out.println("neWstr : " + neWstr);
		
	}
}
