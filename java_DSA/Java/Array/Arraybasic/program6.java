// Maximum product of two numbers


import java.io.*;



class product{



	public int maxproduct(int arr[]){

		int max=arr[0];

		for(int i=0;i<arr.length;i++){
			for(int j=i+1;j<arr.length;j++){
			if(arr[i]*arr[j]>max){
				max=arr[i]*arr[j];
			}
		   }
		}

		return max;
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

                product obj = new product();

                int ret = obj.maxproduct(arr);
               
	       	System.out.println("Maximum product in array is "+ret);
        }

}
