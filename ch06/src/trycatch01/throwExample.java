package trycatch01;

public class throwExample {
	static void checkScore(int score) {
		if (score < 0 || score > 100) {
			throw new IllegalArgumentException("점수는 0부터 100 사이여야 합니다.");
		}
		System.out.println("점수: " + score);
	}

	public static void main(String[] args) {
		checkScore(120);
	}
}
