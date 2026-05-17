//product of maximum in first array and minimum in second array


import java.io.*;

class Demo{

	public void product(int arr1[],int arr2[]){

		int max=Integer.MIN_VALUE;
		int min=Integer.MAX_VALUE;


		for(int i=0;i<arr1.length;i++){
			if(arr1[i]>max){
				max=arr1[i];
			}
		}
		for(int i=0;i<arr2.length;i++){
			if(arr2[i]<min){
				min=arr2[i];
			}
		}

		System.out.println("product is:"+max*min);
	}


	       public static void main(String[] args)throws IOException{

                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

                System.out.println("Enter Size Of 1st  Array");
                int Size1=Integer.parseInt(br.readLine());

                System.out.println("enter  1st Array");

                int[]  arr1= new int[Size1];

                for(int i =0;i<Size1;i++){

                        arr1[i]=Integer.parseInt(br.readLine());
                }

              
                System.out.println("Enter Size Of 2nd Array");
                int Size2=Integer.parseInt(br.readLine());

                System.out.println("enter 2nd Array");

                int[]  arr2= new int[Size2];

                for(int i =0;i<Size2;i++){

                        arr2[i]=Integer.parseInt(br.readLine());
                }

              

                 Demo obj = new Demo();

                 obj.product(arr1,arr2);


        }

}

