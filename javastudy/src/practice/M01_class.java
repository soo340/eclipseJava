package middle;

public class M01_class {
	// 클래스란?
	// 객체를 생성하기 위한 설계도
	
	// 구성요소
	// 멤버변수(필드), 생성자(), 메서드()
	// 멤버변수 : 데이터 저장
	// 생성자() : 객체 생성시 멤버변수를 초기화 한다
	// 메서드() : 기능정의

	int bno;
	String name;
	int kor,eng,mat;
	int tot;
	double ave;
	String grade;
	int rnk;
	
	public M01_class(int bno,String name,int kor, int eng, int mat) 
	// 생성자()는 클래스의 이름과 같아야한다
	// (int bno ....)변수를 매개변수라고 한다
	{
		this.bno = bno;
		this.name = name;
		this.kor = kor;
		this.eng = eng;
		this.mat = mat;
	}
	public void totClac() { //총점과 평균을 처리하는 기능
		this.tot = this.kor+this.eng+this.mat;
		this.ave = (double)this.tot / 3;
	}
	public void gradeCalc()
	{
		// 같은 클래스에서는 this 생력 가능
	if(ave>=90)
	{
		grade="A";
	}
	else if(ave>=80)
	{
		grade="B";
	}
		
	else if(ave>=70)
	
		
	{
		grade="C";
	}
	else 
	{
		grade = "재시험";
	}
		
	}
	}

