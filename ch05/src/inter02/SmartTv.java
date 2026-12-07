package inter02;

public class SmartTv implements Search, Remocon{
	private int volume;

	@Override
	public void turnOn() {
		System.out.println("SmartTv를 켭니다.");
	}
	
	@Override
	public void turnoOff() {
		System.out.println("SmartTv를 끕니다.");		
	}
	
	@Override
	public void urlSearch(String url) {
		System.out.println(url + "을 겁색합니다.");
	}
	
	@Override
	public void setVolum(int volume) {
		if (volume > MAX_VOLUME) {
			this.volume = MAX_VOLUME;
		} else if(volume < MIN_VOLUME) {
			this.volume = MIN_VOLUME;
		} else {
			this.volume = volume;
		}
		
		System.out.println("현재 SmartTv의 불륨 : " + this.volume);
	}
}
