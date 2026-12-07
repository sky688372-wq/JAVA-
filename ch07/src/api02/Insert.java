package api02;

public class Insert {
	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("Java 21");
		sb.insert(4, " SE");
		System.out.println("기본 삽입 : " + sb.toString());
		
		// --------------------------------------------
		
		StringBuffer word = new StringBuffer("coding");
		word.insert(0, '[');
		word.insert(word.length(), ']');
		
		System.out.println("양끝 삽입 : " + word.toString());
		
		// --------------------------------------------
		
		StringBuffer notice = new StringBuffer("내일 실습 시험이 있습니다.");
		String keyword = "실습 시험";
		int idx = notice.indexOf(keyword);
		
		if (idx != -1) {
			notice.insert(idx, "오전 ");
		}
		
		System.out.println("동적 위치 삽입 = " + notice.toString());
		
		// --------------------------------------------
		
		StringBuffer phone = new StringBuffer("01012345678");
		phone.insert(3, '-');
		phone.insert(8, '-');
		
		System.out.println("구분자 삽입 = " + phone.toString());
		
		
	}
}
