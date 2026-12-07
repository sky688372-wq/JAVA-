package api02;

public class ReplaceStringBuffer {
	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("Hello java");
		sb.replace(5, sb.toString().length(), " world");
		System.out.println("sb = " + sb.toString());
		
		// ---------------------------------
		
		StringBuffer longMsg = new StringBuffer("Status: PROCESSING");
		int target = longMsg.indexOf("PROCESSING");
		longMsg.replace(target, longMsg.length(), "FINISH");
		System.out.println("longMsg = " + longMsg.toString());
		
		
		// -------------------------------------------------------
		
		StringBuffer notice = new StringBuffer("내일 오후 2시 1차 회의가 있습니다.");
		
		int startIndex = notice.indexOf("1차 회의");
		if (startIndex != -1) {
			// "1차 회의" 글자 수(4글자)만큼만 교체 범위로 지정
			int endIndex = startIndex + "1차 회의".length(); 
			notice.replace(startIndex, endIndex, "최종 발표");
		}
		
		System.out.println("notice = " + notice.toString());
		// 출력 결과: notice = 내일 오후 2시 최종 발표가 있습니다.
	}
}