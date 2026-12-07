package inter03;

public class MyTest {
	public static void main(String[] args) {
		MyClass mc1 = new MyClass(); // 기본 생성자는 기본적으로 Tv 클래스를 참조하고 있음
		
		mc1.re.turnOn();
		mc1.re.setVolum(1);
		
		System.out.println("----------------------");
		
		MyClass mc2 = new MyClass(new Audio());
		
		System.out.println("----------------------");
		
		mc2.mA();
		
		System.out.println("----------------------");
		
		mc2.mB(mc1.re);
	}
}
