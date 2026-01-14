package Chapter02;

public class BitTest_13 {

	public static void main(String[] args) { 쉬프트 연산

		int num = 0B00000101; // 5  / B<이진수
		System.out.println(num);

		System.out.println(num << 2); // 5*4 = 20  /화살표 그려보기 오른쪽 줄어듬 나누기
		System.out.println(num >> 2); // 5/4 = 1   

		System.out.println("======================");

		int a, b, c;
		a = 5;
		b = 2;
		c = a >> b; // 5/4
		System.out.println(c);

		c = a << b; // 5*4
		System.out.println(c);

	}

}
