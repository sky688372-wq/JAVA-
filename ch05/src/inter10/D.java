package inter10;

public class D implements C{
	@Override
	public void mA() {
		System.out.println("구현 클래스 D의 mA() 매소드 실행");
	}
	
	@Override
	public void mB() {
		System.out.println("구현 클래스 D의 mB() 매소드 실행");
	}
	
	@Override
	public void mC() {
		System.out.println("구현 클래스 D의 mC() 매소드 실행");
	}
	
	public void mD() {
		System.out.println("구현 클래스 D의 mD() 매소드 실행");
	}
}
