package inter11;

public class Test {
	public static void main(String[] args) {
		// 객체 생성
		Hpprinter hpprinter = new Hpprinter();
		USBMemory memory = new USBMemory();
		
		// 타입 변환 : 디바이스
		Device device = (Device)hpprinter;
		device.print();
		device = memory;
		device.print();
		
		// 줄바꿈
		System.out.println();
		
		// 타입 변환 : 커넥터블
		
		Connectable connect = (Connectable)hpprinter;
		connect.connect();
		connect = memory;
		connect.connect();
		
		
	}
}
