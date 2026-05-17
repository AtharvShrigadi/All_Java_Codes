//Find the Closest Numbe
//r



import java.io.*;


class closest{


	public int findclosest(int arr[],int k){


	 int diff=Math.abs(arr[0]-k);
	 int num=0;

	      for(int i=1;i<arr.length;i++){
		if(Math.abs(arr[i]-k)<diff){
	               diff=Math.abs(arr[i]-k);
		       num=arr[i];
		       
		}
	      }
            
            return num;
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
                
		System.out.println("Enter value of K");
                int k=Integer.parseInt(br.readLine());


                 closest obj = new closest();

                int ret = obj.findclosest(arr,k);


                System.out.println("closest no is :"+ret);


        }

}


