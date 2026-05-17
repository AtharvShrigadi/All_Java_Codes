//Print An Array in pendulum Argument

// 12345
// 1234


import java.io.*;
import java.util.*;

class Demo{
       
	public void pendulum(int arr[],int Size){
	
		Arrays.sort(arr);

		int[] arr2= new int[Size];
                int mid=(arr.length-1)/2;                                           //   3124

		arr2[mid]= arr[0];
		int j =1;
		int i=1;

		for( i=1;i<=mid;i++){
			arr2[mid+i]=arr[j++];
			arr2[mid-i]=arr[j++];
		}
		if(arr.length%2==0){
			arr2[mid+i]=arr[j];
			
		}

		System.out.println("pendulum of Array is:");
		for( i=0;i<arr2.length;i++){
                      System.out.print( arr2[i]+" " );
		}
	}


public static void main(String[] args)throws IOException{

                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

                System.out.println("Enter Size Of Array");
                int Size=Integer.parseInt(br.readLine());

                System.out.println("enter  Array");

                int[]  arr= new int[Size];

                for(int i =0;i<Size;i++){

                        arr[i]=Integer.parseInt(br.readLine());
                }


                 Demo obj = new Demo();

                 obj.pendulum(arr,Size);
          


        }

}



