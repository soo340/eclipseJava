package middle;

public class Method {
	//접근제한자 반환형 메서드명 (매개변수) {
	//	return;s
	//}
	
	public void sayHello()
	{
		// 호출한 곳으로 되돌려 줄 값이 없다
		System.out.println("안녕하세요 반갑습니다!");
	}
	// 매개변수X, 리턴값 X
	public void printLine()
	{
		System.out.println("====================");
	}
	public void greet(String name, int age)
	{
		System.out.println("이름 : "+name);
		System.out.println("나이 : "+age);
		System.out.println("안녕하세요 "+name+"님");
		
	}
	//반환값 있는 메서드
	public int add(int a, int b)
	{
		int sum = a+b;
		return sum;
	}
	public int sub(int a, int b)
	{
		return a - b;
	}
	public boolean inAdu(int age)
	{
		if(age >= 18)
		{
			return true;
		}
		else
		{
			return false;
		}
		
	}
	public String getGrade(int score)
	{
		if(score >= 80)return "합격";
		else return "불합격";
	}
	// 배열을 이용한 합계구하는 메서드(arrSum)
	public int arrSum(int[] arr)
	{
		int sum = 0;
		for(int i : arr)
		{
			sum += i;
		}
		return sum;
	}
}
