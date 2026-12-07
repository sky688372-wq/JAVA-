package trycatch01;

public class trycatch04 {

	public static void main(String[] args) {
		String[] ani = { "강아지", "고양이", "원숭이", "호랑이" };
		// 배열 길이는 4 -> 사용 가능한 인덱스는 0, 1, 2, 3

		// 1. 기본 try-catch-finally: 배열 인덱스 범위 초과
		System.out.println("[1] 배열 인덱스 오류");
		try {
			String str1 = ani[3]; // 정상 (호랑이)
			System.out.println("str1 = " + str1); // 예외 발생 전이므로 정상 출력

			String str2 = ani[4]; // 문법상 문제는 없어 컴파일러는 못 잡고, 실행 중에 예외 발생
			// 예외가 발생하면 이 아래 코드는 실행되지 않고 바로 catch로 이동한다.
			System.out.println("str2 = " + str2); // 실행되지 않음
		} catch (ArrayIndexOutOfBoundsException e) {
			// e.toString() : 예외 종류 + 메시지
			System.out.println("오류 이름 : " + e.toString());
			System.out.println("ani의 인덱스를 벗어났습니다.");
		} finally {
			// 예외 발생 여부와 상관없이 항상 실행된다.
			System.out.println("프로그램 종료1");
		}

		// 2. 숫자 변환 실패: NumberFormatException
		System.out.println("\n[2] 문자열 -> 숫자 변환 오류");
		try {
			int v1 = Integer.parseInt(ani[0]); // "강아지"는 숫자가 아니므로 예외 발생
			System.out.println(v1);
		} catch (NumberFormatException e) {
			// getMessage() : 예외 메시지만 가져온다.
			System.out.println("숫자로 바꿀 수 없는 문자열입니다.");
			System.out.println("원인 : " + e.getMessage());
		} finally {
			System.out.println("프로그램 종료2");
		}

		// 3. 부모 예외(Exception)로 한 번에 잡기
		// 원본 코드의 두 번째 블록과 같은 상황: 인덱스 오류가 먼저 발생한다.
		System.out.println("\n[3] Exception으로 모든 예외 잡기");
		try {
			int v2 = Integer.parseInt(ani[4]); // parseInt에 들어가기 전에 ani[4]에서 이미 예외 발생
			System.out.println(v2);
		} catch (Exception e) {
			// Exception은 모든 예외의 부모라서 어떤 예외든 잡을 수 있다.
			// getLocalizedMessage() : 현재 환경(언어)에 맞는 예외 메시지
			System.out.println(e.getLocalizedMessage());
			System.out.println("실제 예외 종류 : " + e.getClass().getSimpleName());
		} finally {
			System.out.println("프로그램 종료3");
		}

		// 4. 여러 예외를 순서대로 잡기 (multi-catch)
		System.out.println("\n[4] 여러 catch 사용");
		try {
			int v3 = Integer.parseInt(ani[0]);
			System.out.println(v3);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("인덱스 오류");
		} catch (NumberFormatException e) {
			System.out.println("숫자 변환 오류");
		} catch (Exception e) {
			// 부모 예외는 반드시 맨 마지막에 둔다.
			// 위에 두면 자식 catch에 도달하지 못해 컴파일 오류가 난다.
			System.out.println("그 외 모든 오류");
		}

		// 5. return이 있어도 finally는 실행된다.
		System.out.println("\n[5] return과 finally");
		returnTest(ani);
		System.out.println("main 계속 진행됨");
	}

	// return과 finally의 관계를 보여주는 메서드
	static void returnTest(String[] ani) {
		try {
			String s = ani[10];
			System.out.println(s);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("인덱스 오류 -> return 실행");
			return; // 메서드를 끝내지만, 끝나기 전에 finally가 먼저 실행된다.
		} finally {
			System.out.println("finally는 return 전에도 실행됨");
		}
		System.out.println("여기는 실행되지 않음"); // 위에서 return 했으므로 도달하지 않는다.
	}
}