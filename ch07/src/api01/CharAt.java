package api01;

public class CharAt {
	public static void main(String[] args) {
		String ssn = "011124-4567890";
		// 1,3 이면 남성
		// 2, 4이면 여성
		
		if (ssn.charAt(7) == '1' || ssn.charAt(7) == '3') { // 여자라면
			System.out.println("성별 : 남성");
		} else {
			System.out.println("성별 : 여성");
		}
		
		// 다른 방법으로 풀기 : Integer.parseInt(ssn) 해서 % 2룰 해서 몫이...  ~ 라면 해서 풀수도 있음
		
	}
}
