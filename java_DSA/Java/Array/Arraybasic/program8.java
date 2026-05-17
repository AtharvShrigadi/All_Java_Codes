//Remove Duplicate Elements From Unsorted Array


import java.io.*;
import java.util.*;

class removeduplicate{



	public int duplicates(int arr[]){
		
		int j=1;

		for(int i=0;i<arr.length;i++){

			if(arr[i]!=arr[j]){

				arr[j]=arr[i];
				j++;
			}
		}


			return j;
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

		 Arrays.sort(arr);

                 removeduplicate obj = new removeduplicate();

                int ret = obj.duplicates(arr);
               

		System.out.println(" no Dupiicate Element array is");
		for(int i=0;i<ret;i++){

			System.out.println(+arr[i]);
                 }
               
        }

}

