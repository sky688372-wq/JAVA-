package api01;

public class IndexOf {
	public static void main(String[] args) {
		String bookTitle = "프로그래밍 java";
		
		int location = bookTitle.indexOf("java");
		System.out.println("location = " + location);
		
		if (location != -1) {
			System.out.println("java와 관련된 책");
		} else {
			System.out.println("java와 관련 없는 책");
		}
	}
}
