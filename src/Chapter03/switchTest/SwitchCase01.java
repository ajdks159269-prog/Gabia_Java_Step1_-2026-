package Chapter03.switchTest;

public class SwitchCase01 {

	public static void main(String[] args) {
		
		int ranking=1;
		char medalColar;
		
		switch (ranking) {
		case 1: {
			medalColar = 'G';
			break;
		}
		case 2: {
			medalColar = 'S';
			break;
		}case 3: {
			medalColar = 'B';
			break;
		}
		default:
			medalColar='A';
		//switch
			
		System.out.println(ranking+ "동 매달은 "+ medalColar+"입니다");
			
			
			
			
			
			
			
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		throw new IllegalArgumentException("Unexpected value: " + ranking);
		}

	}

}
