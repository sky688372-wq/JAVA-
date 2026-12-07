package api03;

public class MathPractice2 {
	static int randomInt(int min, int max) {
	    return (int) (Math.random() * (max - min + 1)) + min;
	}
	
	static double randTwo(double value) {
	    return Math.round(value * 100) / 100.0;
	}
	
	public static void main(String[] args) {
		int a = 84;
		int b = 96;
		double avg = 95.576;
		
		System.out.println("avg의 반올림 : " + Math.round(avg));
		System.out.println("avg의 소수 셋째 자리에서 반올림 : " + randTwo(avg));
		System.out.println("a와 b사이의 난수 : " + randomInt(a, a));
	}
}
