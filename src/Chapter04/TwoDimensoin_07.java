package Chapter04;

public class TwoDimensoin_07 {

	public static void main(String[] args) {
		
		//이차원 배열
		int arr[] [] = new int[2] [3];
		int n = 0;
		int arr1[] [] = {{1,2,3}, {4,5,6}};
		
		for(int i = 0; i<arr.length; i++) {
			for(int j = 0; j<arr[i].length; j++) {
				n++; //1
				System.out.println((arr[i] [j] = n)+ " ");
			}//for 안에
			System.out.println();
		}//for 밖에
		
		System.out.println("-------------------------");
		System.out.println(arr.length + "행");
		System.out.println(arr[0].length + "열");
		System.out.println("---------------------------");
		
		
		
		for(int i = 0; i<arr.length; i++) {
			for(int j = 0; j<arr[i].length; j++) {
				n++; //1
				System.out.println(arr[i] [j] + " ");
			}//for 안에
			System.out.println();
		}//for 밖에
			
		}
	
}

