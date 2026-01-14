package Chapter04;

public class ArgsTest_02 {

	public static void main(String[] args) {
		// 배열의 선언
		int a[] = new int[5];
		
		int[] b; //fixed length
		
		b = new int[5];
		
		args = new String[2];
		args[0] = "10";
		args[1] = "20";
		
		String sum = args[0] + args[1];
		System.out.println("문자열의 병합: " + sum);
		
		int aval;
		int bval;
		
		if(args.length == 2) {
			aval = Integer.parseInt(args[0]); //10
			bval = Integer.parseInt(args[1]); //20
		}else {
			aval = 0;
			bval = 0;
		}
		
		System.out.println("------------------");
		int Total = aval + bval;
		System.out.println("산술연산: " +);

	}

}
