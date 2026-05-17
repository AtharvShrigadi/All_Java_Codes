// MaximuM Repeating Number




import java.io.*;
import java.util.*;


class Demo{

	
	public int maxrepetation(int arr[]){

			Arrays.sort(arr); 
		
		int x= arr[0];
		int count=1 ;

		for(int i=0;i<arr.length-1;i++){
			int count2=1;
			//int j=i+1;
			if(arr[i]==arr[i+1]){
				count2++;

			}if(i>=1 && arr[i]==arr[i-1] && arr[i]==arr[i+1]){
				count++;
			}if(count<count2){
				count=count2;
				x=arr[i];
			}if(count==count2 && arr[i]>x){
				x=x;
			}
		}

			return x;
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

                 int ret = obj.maxrepetation(arr);

                 System.out.println("maximum repeating no is:"+ret);


        }

}


