package api01;

import java.io.IOException;

public class KeyboardString {
	public static void main(String[] args) {
		// 바이트 배열 선언
		byte[] b = new byte[100];
		// 입력 안내
		System.out.print("키보드로 입력(영문 및 숫자) >> ");

		try {
			int n = System.in.read(b); // 매개값인 b에다가 값을 리턴해서 저장한다.
			System.out.println("읽은 바이트 수 : " + n);
			// String의 생성자로 객체 생성
			String str = new String(b, 0, n - 2); // 읽어들인 n의 -2를 하기 (엔터 등도 포함되므로)
			System.out.println("str = " + str);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
