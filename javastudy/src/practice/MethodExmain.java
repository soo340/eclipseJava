package middle;

public class MethodExmain {
		public static void main(String[] args)
		{
			Method m1 = new Method();
			m1.sayHello();
			// 메서드를 호출하면 호출한 곳으로 다시 되돌아 온다
			m1.printLine();
			//
			m1.greet("홍길동",200);
			System.out.println(m1.add(10,20));
			
			int result = m1.add(10, 20);
			System.out.println(result);
			result += m1.add(10, 20);
			System.out.println(result);
			int sub = m1.sub(20, 10);
			System.out.println(sub);
			boolean b = m1.inAdu(16);
			if(b)
			{
			System.out.println("성인");
			}
			else
			{
				
				System.out.println("미자");
			}
			String score = m1.getGrade(90);
			System.out.println(score);
			
			
			int[] arr = {1,2,3,4,5};
			
			int Result = m1.arrSum(arr);
			System.out.println(Result);
		}

}
