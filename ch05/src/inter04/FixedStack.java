 package inter04;

public class FixedStack implements IStack {
	// 필드
	private int[] stack;
	int tos; // 스택의 마지막 번호가 들어가는 인덱스 번호

	public FixedStack(int stackSize) {
		tos = -1;
		this.stack = new int[stackSize];
	}

	@Override
	public int pop() { // 토스가 -1이면 더 이상 꺼낼 데이터가 없습니다. 출력

		// 스택이 비어있다면 안내 메세지 출력 후 종료
		if (tos == -1) {
			System.out.println("스택이 비어있습니다.");
			return 0;
		}

		System.out.print(stack[tos] + "\t");
		return stack[tos--];
	}

	@Override
	public void push(int a) { // 함수 호출마다 현재 위치 tos를 +1씩 해서 위치를 가리킨다.

		// 스택이 꽉 차있다면 안내문구 출력 후 정지
		if (tos == stack.length - 1) {
			System.out.println("스택이 꽉 찼습니다.");
			return;
		}

		// 아니라면 값이 -1부터 시작하므로 증가 시킨 후에 대입하기
		tos++; // 토스 증가시키기
		stack[tos] = a;
		System.out.print(stack[tos] + "\t");

	}
}
