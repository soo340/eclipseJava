package basic;

public class Java27_loop {

	public static void main(String[] args) {
		// 별 찍기 
		System.out.println("단일for");
		for(int i=1; i<=5; i++) {
			System.out.println("*****");
		}
		System.out.println("중첩 for");
		for(int i=1; i<=5; i++) {
			for(int j=1; j<=5; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		System.out.println("직각삼각형");
		for(int i=1; i<=5; i++) {
			for(int j=1; j<=i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		System.out.println("역직각삼각형");
		for(int i=1; i<=5; i++) {
			for(int j=5; j>=i; j--) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		System.out.println("우측 직각삼각형");
		for(int i=1; i<=5; i++) {           // 줄 i= 1.2.3.4.5
			for(int j=1; j<=5-i; j++) {     // 공백 j= 4.3.2.1.0
				System.out.print(" ");
			}
			for(int k=1; k<=i; k++) {
				System.out.print("*");      // 별 k= 1.2.3.4.5
			}
			System.out.println();
		}
		
		System.out.println("역우측 직각삼각형");
		for(int i=1; i<=5; i++) {           
			for(int j=1; j<i; j++) {     
				System.out.print(" ");
			}
			for(int k=1; k<=6-i; k++) {
				System.out.print("*");      
			}
			System.out.println();
		}
		
		System.out.println("삼각형");
		for(int i=1; i<=5; i++) {           //i = 1.2.3.4.5
			for(int j=1; j<6-i; j++) {      //j = 5.4.3.2.1
				System.out.print(" "); 
			}
			for(int k=1; k<=i*2-1; k++) {   //k = 1.3.5.7.9
				System.out.print("*");      
			}
			System.out.println();		
		
		}
		
		
		System.out.println("역삼각형");
		for(int i=1; i<=5; i++) {               //i = 1.2.3.4.5
			for(int j=1; j<i; j++) {            //j = 0.1.2.3.4
				System.out.print(" "); 
			}
			for(int k=1; k<=(6-i)*2-1; k++) {   //k = 9.7.5.3.1
				System.out.print("*");      
			}
			System.out.println();		
		
		}
		
		
	}
}
