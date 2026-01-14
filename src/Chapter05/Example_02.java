package Chapter05;

public class Example_02 {
	
	
	
	
	
	
	
	
	
//----------------------------
	public static void main(String[] args) {

		int num1 = 10;
		int num2 = 20;

		// 반환값이 있는 메서드
		int result = sum(num1, num2);
		System.out.println("반환값 출력 : " + result);

		// 반환값이 없는 메서드
		total(num1, num2); // void 메소드 출력 : 30
	}// main
	
	//있는
	public static int sum(int a, int b) {
		
		int hap = a+b;
		
		return hap;
	}
	//없는
	public static void total(int a, int b) {
		System.out.println("void 메소드 출력 : "+ (a + b));
	}
	

}// class
