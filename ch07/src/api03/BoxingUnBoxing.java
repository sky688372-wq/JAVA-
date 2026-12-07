package api03;

public class BoxingUnBoxing {
	public static void main(String[] args) {
		// 1. 자동박싱과 명시적 박싱
		// 명시적 박싱
		Integer box1 = 55;

		// 여기가 명시적 박싱임
		Integer box2 = Integer.valueOf(25);
		Integer box3 = Integer.valueOf("200");
		Integer box4 = Integer.valueOf("1010", 2);

		System.out.println("box1 = " + box1);
		System.out.println("box2 = " + box2);
		System.out.println("box3 = " + box3);
		System.out.println("box4 = " + box4);

		System.out.println();

//		Character ch_box1 = Character.valueOf("c"); -> 이 부분은 작은 따움표를 사용해야함
		// JAVA에서는 큰 따옴표를 문자열 작은 따옴표를 문자로 취급하기 때문

		Character ch_box1 = Character.valueOf('c');
		// 이 ~Value()가 언박싱 매서드를 의미함
		Character ch_box2 = ch_box1.charValue();
		System.out.println("ch_box2 = " + ch_box2);

		// 2. -------------------------------------------

		// 자동 언박싱
		int unBox1 = box1;
		int sum = box2 + box4; // 산술 연산 참여로 자동 언박싱됨
		// 명시적 언박싱
		int unBox2 = box3.intValue(); 

		System.out.println("unBox1 = " + unBox1);
		System.out.println("sum = " + sum);
		System.out.println("unBox2 = " + unBox2);
		
		System.out.println();
		
		// 자동 언박싱
		char ch_unBox2 = ch_box2;
		// 명시적 언박싱
		char ch_unBox3 = ch_box2.charValue();
		
		System.out.println("ch_unBox2 = " + ch_unBox2);
		System.out.println("ch_unBox3 = " + ch_unBox3);
		

	}
}
