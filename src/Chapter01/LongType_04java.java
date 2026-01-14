package Chapter01;

public class LongType_04java {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Long Type
		//int num1=12345678900; //int 4byte=4*8=>32bit
		long num2=12345678900L;
		long num3=1000; //long형 이지만 대문자(L)또는 소문자(l) 표시가 없으면 자동으로 int형으로 자동변환
		
		System.out.println(
			    ((Object)(num3)).getClass().getName()
			    );
		
		System.out.println(num2);
		System.out.println(num3);
		System.out.println(num2+num3);
		
		//----------------------------------
		int level; //선언만 하고 초기화 하지 않음
		level=10; //리터널 값
		
		System.out.println(level);
		
		

	}

}   
