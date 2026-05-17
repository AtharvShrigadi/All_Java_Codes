
import java.io.*;


class MyClass{

	public static void main(String args[])throws IOException{


		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.println("Enter String");
		String str= br.readLine();

		String[] splitarray = str.split(" ");
		int arr[] = new int[splitarray.length];

		for(int i=0;i<splitarray.length;i++){
			arr[i]= Integer.parseInt(splitarray[i]);
		}


		System.out.println("Enter value of k");

		int k= Integer.parseInt(br.readLine());

		for(int i=0;i<arr.length;i++){
			int sum=0;
			for(int j=i;j<arr.length;j++){
				sum=sum+arr[j];
		            
			    if(sum==k){
		    			System.out.println("["+i+"_"+"_"+"_"+j+"]");
			    }		
			}
		
		}
	}
}
		

		
		



