package inter03;

public class MyClass {
	Remocon re = new Tv();
	
	public MyClass() {
		//기본 생성자
	}
	
	// 명시적 생성자
	public MyClass(Remocon remocon) {
		this.re = remocon;
		remocon.turnOn();
		remocon.setVolum(5);
	}
	
	void mA() {
		System.out.println("mA()를 호출");
		Remocon rc = new Audio();
		re.turnOn();
		re.setVolum(3);
	}
	
	void mB(Remocon r) {
		System.out.println("mB()를 호출");
		r.turnOn();
		r.setVolum(8);
	}
}
