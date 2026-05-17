//Count the number of element beteween two given elements


// 3  2   1  4

import java.io.*;

class Demo{



	public int elements(int arr[],int num1,int num2){
		
		int i=0;
		for( i=0;i<arr.length;i++){
			if(arr[i]==num1){
				break;
			}
		}
	       
		if(i>arr.length-1)
			return 0;

		int j;
		for(j=arr.length-1;j>=i+1;j--){
			if(arr[j]==num2){
                                break;   
	                 }			
		}

		if(j==i)
		     return 0;

	      return (j-i-1);	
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

                System.out.println("Enter num1");
                int num1=Integer.parseInt(br.readLine());
                
		System.out.println("Enter num1");
                int num2=Integer.parseInt(br.readLine());

                 Demo obj = new Demo();

                int ret =  obj.elements(arr,num1,num2);
                System.out.println("count the number of elemnt beteween two given element is :"+ret);



        }

}

