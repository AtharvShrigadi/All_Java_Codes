//Find Min And Max element in Array


import java.io.*;

class ArrDemo{

	static int min(int arr[],int size1){

		int min=arr[0];
	
		for(int i=1;i<arr.length;i++){
			if(arr[i]<min){
				min=arr[i];
			}
		}
		     return min;
	}


	public static void main(String[] args) throws IOException{

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
               
		System.out.println("Enter size of array");
		int size1 = Integer.parseInt(br.readLine());

		int arr[] = new int[size1];

		System.out.println("Enter array elements");

		for(int i=0;i<arr.length;i++){

			arr[i]= Integer.parseInt(br.readline());
		}

		int ret1 =min(arr,size1);

		System.out.println("minimum = "+ret1);
	}

}	
