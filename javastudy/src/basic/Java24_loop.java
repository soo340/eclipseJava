package basic;

public class Java24_loop {

	public static void main(String[] args) {
		// 구구단 
//		for(int i=2; i<=9; i++) {
//			System.out.println(i+"단");
//			for(int j=1; j<=9; j++) {
//				System.out.println(i+"*"+j+"="+(i*j));
//			}
//		}

		for(int i=1; i<=9; i++) {			
			for(int j=2; j<=9; j++) {
				System.out.print(j+"*"+i+"="+(i*j)+"\t");
			}
			System.out.println();
		}
	}

}
