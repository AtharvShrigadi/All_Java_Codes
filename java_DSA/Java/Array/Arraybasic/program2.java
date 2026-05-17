// First element to occur K times

import java.io.*;

class Element{
		
		public void findk(int arr[],int k){
			
			int m =0;

			for(int i=0;i<arr.length;i++ ){
			    int count=0;

			    for(int j=0;j<arr.length;j++){
				    if(arr[i]==arr[j]){
					    count++;
				    }
			    }
			   
			    if(count==k){
				     m = arr[i];
				    break;
			    }
			}
			
			System.out.println("first element occur kth time is:"+m);
		}
		



   public static void main(String[] args)throws IOException{



	   BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

	   
	   

	   System.out.println("Enter Size Of Array");
	   int Size=Integer.parseInt(br.readLine());

	   System.out.println("Enter Array");
	   int[] arr = new int[Size];

	   
	   for(int i=0;i<Size;i++){
		
		   arr[i]=Integer.parseInt(br.readLine());
	   }

	  System.out.println("Enter kth no");
	  int k = Integer.parseInt(br.readLine());

	  Element obj = new Element();
	  obj.findk(arr,k);
   }	  
}



































