// Exceptionally Odd





import java.io.*;

class odd{


	public static void main(String[] args)throws IOException{

		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		System.out.println("Enter Size of Array");
		int size = Integer.parseInt(br.readLine());

		int[] arr= new int[size];
		
		int m=0;

		System.out.println("Enter Array");
		for(int i=0;i<size;i++){
			arr[i]= Integer.parseInt(br.readLine());
		}
		
		
		for(int i=0;i<arr.length;i++){
		    int count=0;	
		   for(int j=0;j<arr.length;j++){

			   if(arr[i]==arr[j]){
					
				   count++;
			   }
		   }
		   if(count%2==1){
			   m = arr[i];
			   System.out.println("Exceptionally odd no. is :"+m);
			   break;
		   }
		}
	}
}










