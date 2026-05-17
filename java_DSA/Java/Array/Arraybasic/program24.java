//Find Sub array With Given Sum| se1




import java.io.*;

class Demo{

	        
	public void checksum(int arr[],int K){



               for(int i=0;i<arr.length;i++){
		int sum=0;
		for(int j=i;j<arr.length;j++){
			sum=sum+arr[j];

			if(sum==K){
				System.out.print("Sub Array WIth GIven sum is: "+ i+" "+j);
			}else if(sum>K){
				break;
			}
		}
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

                System.out.println("Enter checking sum");
                int K=Integer.parseInt(br.readLine());

                 Demo obj = new Demo();

                 obj.checksum(arr,K);


        }

}


