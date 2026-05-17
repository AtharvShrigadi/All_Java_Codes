// Sum of Distinct Element




import java.io.*;


class Demo{



	public int checksum(int[] arr){


		int sum=arr[0];

		for(int i=1;i<arr.length;i++){
			
			if(arr[i-1]!=arr[i]){
				sum=sum+arr[i];
			}
		}

		return sum;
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

                 int ret = obj.checksum(arr);

		 System.out.println("Sum of Distinct Element is:"+ret);


        }

}

