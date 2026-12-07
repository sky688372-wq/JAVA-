package inter03;

public interface Remocon {
	// 인터페이스는 필드를 상수로 해야함
	
	// 필드 : 무조건 상수로 하고 public static final은 생략 가능
	public static final int MAX_VOLUME = 10;
	public static final int MIN_VOLUME = 0;
	
	// 추상 매서드
	public abstract void turnOn();
	public abstract void turnoOff();
	
	// 볼륨 세팅 추상 매서드
	public abstract void setVolum(int volum);
}
