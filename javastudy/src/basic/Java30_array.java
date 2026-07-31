package basic;

public class Java30_array {

	public static void main(String[] args) {
		// 배열 : 같은 데이터 타입의 자료를 여러개의 기억장소(변수)를 만들어 준다.
		// ex) 점수를 저장하는 기억장소 10개를 필요할 때
		int s1 = 10;
		int s2 = 20;
		int s3 = 30;
		int s4 = 40;
		int s5 = 50;
		int s6 = 60;
		int s7 = 70;
		int s8 = 80;
		int s9 = 90;
		int s10 = 100;
		
		// 이름 5명을 저장할때.
		String n1= "홍";
		String n2= "차";
		String n3= "김";
		String n4= "최";
		String n5= "이";
		
		// 정수값 저장 배열
		int [] s = new int[10]; 
		// int[] 정수값을 저장하는 배열 데이터
		// s : 생성된 배열(int [10])을 참조한다 ( s[0] ~ s[9] 생성)
		// new : 배열객체 생성
		// int[10] : 정수값을 저장할 수 있는 기억장소 10개를 생성
		// 배열이 만들어 지면 색인(index) 번호가 자동으로 생성된다.( s[0] 부터 시작)
		s[0]=10;
		s[1]=20;
		s[2]=30;
		s[3]=40;
		s[4]=50;
		s[5]=60;
	
		
		int a=0;
		for(int i=0; i<=5; i++) {  // 최종 i 값은 6이 된다.
			a = a+ 10;
			s[i]=a;
		}
		
		for(int i=0; i<=5; i++) {
			System.out.println(s[i]);
		}
		
		
		
		
		
		

	}

}
