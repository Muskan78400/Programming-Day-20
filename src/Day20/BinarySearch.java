package Day20;

public class BinarySearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 1,2,5,7,3,8,90,89,45,67,78};
		int start =0;
		int end = arr.length-1;
		int target  = 90;
		boolean found = false;
		while(start <= end) {
			int mid = (start+end)/2;
			if(arr[mid] == target) {
				System.out.println(mid);
				found = true;
				break;
			}
			
		}
		
		
		
	}

}
