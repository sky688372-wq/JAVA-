package api01;

import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

public class GetByte {
	public static void main(String[] args) {
		String str = "안녕하세요.";
		// str의 값을 인코딩하여서 바이트 배열에 저장할 생각임
		
		try {
			byte[] b1 = str.getBytes("MS949");
			System.out.println("b1.length = " + b1.length);
			String str1 = new String(b1, "MS949");
			System.out.println(str1); // 디코딩해서 출력
			
			// -----------------------------------------
			
			System.out.println();
			
			byte[] b2 = str.getBytes("UTF-8");
			System.out.println("b2.length = " + b2.length);
			String str2 = new String(b2, "UTF-8");
			System.out.println(str2); // 디코딩해서 출력
			
			System.out.println();
			
			//------------------------------
			
			byte[] b3 = str.getBytes("EUC-KR");
			System.out.println("b3.length = " + b3.length);
			String str3 = new String(b3, "EUC-KR");
			System.out.println(str3); // 디코딩해서 출력
			
			// 현재 사용하고 있는 기본 문자셋
			Charset defaultCharst = Charset.defaultCharset();
			System.out.println();
			System.out.println("Default Charst: " + defaultCharst);
			System.out.println("Display Name: " + defaultCharst.displayName());
			
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
	}
}
