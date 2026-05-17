// Ceil the Floor





import java.io.*;



class Ceil {

      
	public void ceilthefloor(int arr[],int k){

		//int max = Integer.MIN_VALUE;
		//int min = Integer.MIN_VALUE;

		int Ceil=0;
		int floor=0;
		int count=1;

		for(int i=0;i<arr.length;i++){

			if(arr[i]<k){
				floor= arr[i];
			}
			if(arr[i]>k && count>0){

				Ceil =arr[i];
				count--;
			}
		}
		
		System.out.println("The Floor value Of "+k+"is "+floor);		
		System.out.println("The Ceil value Of "+k+"is "+Ceil);
	}		


	public static void main(String[] args)throws IOException{

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

	        System.out.println("Enter Size OF an Array");
	        int Size = Integer.parseInt(br.readLine());

		System.out.println("Enter Array");
		int[] arr= new int[Size];

		for(int i=0;i<Size;i++){
			arr[i]= Integer.parseInt(br.readLine());
		}

		System.out.println("Enter K th Value");
		int k = Integer.parseInt(br.readLine());


		Ceil obj = new Ceil();

		obj.ceilthefloor(arr,k);
	}

}
