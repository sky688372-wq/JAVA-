package inter11;

public class USBMemory extends Device implements Connectable{
	@Override
	public void connect() {
		System.out.println(NAME + "삼성 USB 메모리를 연결합니다.");
	}
	
	@Override
	public void print() {
		System.out.println("삼성 USB 메모리 입니다.");
	}
}
