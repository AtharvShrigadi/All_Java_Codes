//find the smallest and second smallest element in array



import java.io.*;


class find{

	
	public void small(int arr[]){

		int Small=Integer.MAX_VALUE;
		int SecondSmall= Integer.MAX_VALUE;

		for(int i=0;i<arr.length;i++){
			if(arr[i]<Small){
				Small=arr[i];
			}
		}

		for(int i=0;i<arr.length;i++){
			if(arr[i]<SecondSmall && arr[i]>Small){
				SecondSmall= arr[i];
			}
		}

		System.out.println("Small and SecondSmall elements Are:"+Small+" "+SecondSmall);

	}

       




	public static void main(String[] args)throws IOException{

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		System.out.println("Enter Size Of Array");
		int Size=Integer.parseInt(br.readLine());

		System.out.println("enter Array");

		int[]  arr= new int[Size];

		for(int i =0;i<Size;i++){
		   
			arr[i]=Integer.parseInt(br.readLine());
		}	
		
		find obj = new find();

		obj.small(arr);
	}

				
}


















