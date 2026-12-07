package trycatch01;

public class trycatch03 {
	public static void main(String[] args) {
		String[] ani = { "강아지", "고양이", "원숭이", "호랑이" };

		try {
			String str1 = ani[3];
			String str2 = ani[4]; // 오류이나 컴파일러가 잡지는 못함 -> 그래서 tryCatch를 해야함

			System.out.println("str1 = " + str1);
			System.out.println("str2 = " + str2);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("오류 이름 : " + e.toString());
			System.out.println("ani의 인덱스를 벗어났습니다.");
			return; // 리턴이 있어도 finally는 무조건 실행된다.
		} finally {
			System.out.println("프로그램 종료1");
		}

		// try-catch문
		try {
			int v1 = Integer.parseInt(ani[4]);
			System.out.println(v1);
		} catch (Exception e) {
			System.out.println(e.getLocalizedMessage());
		} finally {
			System.out.println("프로그램 종료2");
		}
		
	}
}
