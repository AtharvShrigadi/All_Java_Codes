//Quick Sort    10 7 8 9 1 5


import java.io.*;

public class Quicksort{
         
	public static void swap(int arr[],int i,int j){

		int temp= arr[i];
		arr[i]=arr[j];
		arr[j]=temp;
	}



	public static int partition(int arr[], int low,int high){

		int pivot= arr[high];

		int i=(low-1);

		for(int j=low;j<=high-1;j++){

			if(arr[j]<pivot){
			  i++;
			  swap(arr,i,j);
			}
		}

		swap(arr,i+1,high);
		return i+1;
	}




	public static void  quicksort(int arr[],int low,int high){
	    
		if(low<high){
			
			int pi= partition(arr,low,high);
			

			quicksort(arr,low,pi-1);
			quicksort(arr,pi+1,high);
		}
	
	
	}


	public static void printArr(int arr[]){

		for(int i=0;i<arr.length;i++){
			System.out.print(arr[i]+" ");
		}
	}


	public static void main(String[] args)throws IOException{
		

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		System.out.println("Enter Size of Array");
		int size = Integer.parseInt(br.readLine());

		int[] arr= new int[size];

		System.out.println("ENter Array");

		for(int i=0;i<size;i++){
		   arr[i]=Integer.parseInt(br.readLine());
		}
		
		
		quicksort(arr,0,size-1);
		
		System.out.println("Sorted Aray is");
	        
		printArr(arr);	

	

	}
}

		
