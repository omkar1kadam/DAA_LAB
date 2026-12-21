public class exp1{
	public static void main(String[] main){
		System.out.println("Starting");
		//
		int[] nums = {1,5,2,3,5};
		int size = 5;
		checker(nums,size);
		functionexp1(nums,size);
	}
	public static void checker(int[] nums,int size){
		for(int i=0;i<size;i++){
			System.out.print(nums[i]+" ");
		}
		System.out.println(" ");
		System.out.println("Size is: "+size);
	}
	
	public static void functionexp1(int[] nums,int size){
		int[] answer = new int[size];
		for(int i = 0;i<size; i++){
			int k = i+1;
			boolean flag = false;
			while(k < size){
				if(nums[k] > nums[i]){
					answer[i] = nums[k];
					flag = true;
				}
				break;
			}
			if(!flag){
				answer[i] = -1;
			}
		}
		System.out.print("Answer array: ");
		for(int i=0;i<size;i++){
			System.out.print(answer[i]+" ");
		}
	}
}
