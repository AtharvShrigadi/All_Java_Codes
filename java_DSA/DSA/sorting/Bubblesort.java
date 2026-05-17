

import java.io.*;

class Demo{


	void bubblesort(int arr[]){

		for(int i=0;i<arr.length;i++){
		    boolean swapped=false;
		    for(int j=0;j<arr.length-i-1;j++){

			    if(arr[j]>arr[j+1]){

				int temp = arr[j];
				arr[j] = arr[j+1];
				arr[j+1] = temp;
				swapped =true;
			    }
		    }
		    if(swapped==false){
			    break;
		    }
		}
		    		
	}


	void printSort(int arr[]){

		System.out.println("Bubble Sorted Array is");

		for(int i=0;i<arr.length;i++){
			System.out.print( arr[i] );
		}
		System.out.println();
	}

	public static void main(String args[])throws IOException{

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

	         System.out.println("Enter Size of Array");
		 int size= Integer.parseInt(br.readLine());

		 System.out.println("Enter Array");
		
		 int arr[] = new int[size];
		
		 for(int i=0;i<size;i++){
			 arr[i]=Integer.parseInt(br.readLine());
		 }

		 Demo obj=new Demo();

		 obj.bubblesort(arr);
		 obj.printSort(arr);
	}
}

