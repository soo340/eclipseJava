package basic; // package : 여러 class(설계도)가 저장된 폴더

public class Java01_print {
	// 접근제한자 : class, 멤버변수, 메서드의 접근을 제한할 수 있다.
	// 접근제한자의 종류 : private, default, protected, public
	// public : 접근제한자의 종류 중 하나로, 접근 제한이 없다.
	// class란 객체(완성된 프로그램,object)를 생성하기 위한 설계도 이다.
	// class의 이름은 관례상 영문 대문자로 만든다.
	// 소스파일의 이름과 class 파일의 이름은 같아야한다.
	
	// 설계도(class)를 생성하는 요소 :  1.멤버변수(), 2.생성자(), 3.메서드()

	public static void main(String[] args) {
		// main() :맨처음 실행하는 메서드 이다.(필수는 아니다.)
		// public main() 메서드는 접근제한이 없다.
		// static : 객체생성 없이 main( ) 메서드를 사용 할 수있다.
		// void : 호출한 곳으로 되돌려 줄 값이 없다.
		// 접근제한없이(public) 객체생성없이(static) 가장 처음(main) {}을 실행 후 돌아오지 않는다(void)
		
		System.out.println("hello java");
		// 콘솔창에(out) 문자를 출력한다(print)
		// println : print(출력) 후 ln(줄바꿈)
		System.out.print("안녕하세요");
		// java언어에서 문자열을 출력 할 때는 " " 사용한다. 
		System.out.println("i love you");
		System.out.print("java");
		System.out.println(); // 줄 변경시 공백 ""없어도 가능 
		System.out.println("*");
		System.out.println("**");
		System.out.println("***");
		System.out.println("****");
		System.out.println("*****");
		System.out.println("sysout = ctrl + space");
		
		
		

		

		
	
	}
}








