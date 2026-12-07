package inter04;

import java.util.Random;

public class StackTest {
	public static void main(String[] args) {
		// 랜덤 참조 변수 선언
		Random rand = new Random();
		
		// 스택 선언
		IStack stack = new FixedStack(5);
		
		// 스택에 데이터를 입력하기
		System.out.println("-- 스택에 데이터를 입력하기 --");
		
		for (int i = 0; i < 6; i++) {
			stack.push(
					rand.nextInt(11));
		}
		
		System.out.println("-- 스택에 데이터를 출력하기 --");
		
		for (int i = 0; i < 6; i++) {
			stack.pop();
		}
	}
}
