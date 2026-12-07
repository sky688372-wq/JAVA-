package trycatch01;

public class trycatch02 {
	public static void main(String[] args) {
		
		// 여기서 오류가 발생할 확률이 높아서 try-catch구문을 작성하라고 아이디이가 그렇다.
		// 이 부분은 오류가 나는 부분이다. 클래스를 찾을 수 없는 오류가 발생하면 즉시 try를 중지하고
		// catch로 넘어간다.
		Class clazz;
		try {
			clazz = Class.forName("java.lang.Scanner"); // 문자열로 해당 클래스를 찾아서 있으면 해당 클래스 타입을 라턴한다.
			// 하지만 없다면 ClassNotFoundException을 발생시킨다
			System.out.println(clazz);
		} catch (ClassNotFoundException e) {
			System.out.println("해당 하는 클래스가 없습니다.");
			System.out.println(e.toString());
		} finally {
			System.out.println("프로그램 종료");
		}
	}
}
