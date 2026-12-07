package trycatch01;

public class trycatch06 {
	// 메인에서는 m3()만 로출하기

	public static void m1() throws ClassNotFoundException{
		m2();
	}

	public static void m2() throws ClassNotFoundException{
		Class clazz = Class.forName("java.lang.String2");
		System.out.println(clazz);
	}
	
	public static void m3() {
		try {
			m1();
		} catch (ClassNotFoundException e) {
			System.out.println(e.toString()); // 오류 이름 발생시키기
			System.out.println("해당 되는 클래스가 존재하지 않습니다.");
			System.out.println(e.getMessage());
		}
	}
	
	public static void main(String[] args) {
		m3();
	}
}
