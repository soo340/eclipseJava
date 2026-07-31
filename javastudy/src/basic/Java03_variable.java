package basic;

public class Java03_variable {

	public static void main(String[] args) {
		// 데이터(자료)형과 변수
		// 데이터의 종류 : 정수형, 실수형, 문자열(""), 블린형(true-1, false-0)
		// 변수 : 처리하고자 하는 데이터 또는 처리된 결과를 저장하는 기억장소
		
		// 변수를 만드는 방법 : 데이터형 변수형 ;
		// 정수형 데이터 (boolean(2진수),byte(8bit),char(문자''1개),short(2byte),int(4byte),long(8byte))
		// 실수형 데이터 (float(4byte), double(8byte)) 
		// 정수형 데이터의 크기의 따라 쓰임이 달라진다. 
		// 기본형 데이터(8개)를 제외한 이외의 데이터형은 참조형이라 한다.
		// 문자형 데이터 (String)
		// 
		// 기본형 데이터는 소문자, 문자형 데이터는 대문자로 시작해야한다.
		
		// 학번, 이름, 국어, 영어, 수학, 총점, 평균, 학점
		// 1101, "홍길동", 100, 90, 80, 270, 90, A
		
		int idx; // 학번(정수) 저장하는 변수
		String name; // 이름(문자)를 저장하는 변수
		int kor; // 
		int eng;
		int mat;
		int tot;
		double ave;
		String grade;
		// ㄴ> 변수 선언문
		
		// 만들어진 변수에 값을 저장하고 싶을 경우
		// ㄴ> 대입문 > 변수 = 변수, 수식, 값 
		idx = 1101; // int idx = 1101; (변수 선언과 대입문을 동시에 코딩가능)
		name = "홍길동";
		kor = 100;
		eng = 90;
		mat = 80;
		tot = kor+eng+mat;
		ave = tot / 3;
		
		System.out.println("성적표");
		System.out.println("========================");
		System.out.println("번호\t이름\t국어\t영어\t수학\t총점\t평균\t학점\t등수");
		System.out.println("========================");
		System.out.print(idx+"\t");
		System.out.print(name+"\t");
		System.out.print(kor+"\t");
		System.out.print(eng+"\t");
		System.out.print(mat+"\t");
		System.out.print(tot+"\t");
		System.out.print(ave+"\t");
	
		// ㄴ> 변수 대입문
				
		
		
		
		
		// boolean byte char short int long 정수형
		// float double 실수형
		// string 문자열

	}

}
