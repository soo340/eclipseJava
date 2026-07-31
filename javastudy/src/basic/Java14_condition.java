package basic;

public class Java14_condition {

	public static void main(String[] args) {
		// 조건문(condition statement) : 주어진 조건이 참, 거짓에 따라 다른 코드를 실행하도록 하는 제어 문장
		// 종류 : if, if-elsa, if-else if - else, 중첩if, switch-case, 삼향연산자
		
		// if : 조건이 참인경우 { } 실행, 거짓인 경우 { } 다음 코드 실행( 그냥 패스 )
		int score = 80;
		if(score>=60) { 
			System.out.println("합격입니다.");
		}
		
		// if-else : 조건이 참일경우 if 뒤 { } 안을 실행 , 조건이 거짓일 경우 else 뒤 { } 안을 실행
		if(score >=80) { 
			System.out.println("pass");
		}else {          
			System.out.println("fall");
		}

		// if-else if - else : (조건이 여러가지일 경우) 조건이 참이면 즉시 출력 후 다음 조건을 실행하지 않는다.(그냥 통과)
		
		if(score >= 90) { 
			System.out.println("A");
		}else if(score >= 80) {
			System.out.println("B");
		}else if(score >= 70) {
			System.out.println("C");
		}else if(score >= 60) {
			System.out.println("D");
		}else { // 위 조건이 모두 거짓일 경우 실행
			System.out.println("F");
		}
		
		// 중첩 if : if{ } 안에 if 가 있을 경우
		
		int age = 20;
		int money = 10000;
		
		if(age >= 18) {  // = age >=18 && money >=5000 와 같은 의미
			System.out.print("성인");
			if(money >= 5000) {
				System.out.println("입장가능");
			}else {
				System.out.println("잔액이 부족합니다");
			}
		}else {
			System.out.println("미성년자 입장 불가");
		}
		
		// switch-case ( 조건이 참일경우 break; 전까지 모든 자료를 출력하고 , 모든 조건이 거짓일 경우 default 값을 출력한다.)
		// 1= 월, 2=화, 3=수, 4=목, 5=금, 6=토, 7=일
		
		int day=3;
		switch(day+1) {  // switch 다음은 정수, 수식, 문자("")만 올 수 있다. *실수는 불가 
		case 1: 
			System.out.println("월요일");
			break;
		case 2:
			System.out.println("화요일");
			break;
		case 3:
			System.out.println("수요일");
			break;
		case 4:
			System.out.println("목요일");
			break;
		case 5:
			System.out.println("금요일");
			break;
		case 6:
			System.out.println("토요일");
			break;
		case 7:
			System.out.println("일요일");
			break;
		default : // 모든 조건이 거짓일 경우
			System.out.println("1-7까지 숫자를 입력하세요");
		}
		
		// 삼향연산자 : 한줄로 조건 처리, 조건2가 거짓일 경우 조건을 추가할 수 있다.
		
		String result = (score >= 60) ?"합격" : "불합격" ; // 조건이 참이면 조건1("합격"), 거짓이면 조건2("불합격") 인 "문자열"을 변수(result)에 저장한다
		System.out.println("삼향연산자 : "+result);
		
		String grade = (score >= 90) ? "A":
			           (score >= 80) ? "B":
			           (score >= 70) ? "C": 
			           (score >= 60) ? "D":
			           "F";
		System.out.println("삼향연산자 이용 학점 : "+grade);
		
		
	}

}
