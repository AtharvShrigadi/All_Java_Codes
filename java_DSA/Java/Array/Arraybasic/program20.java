//Countries War





import java.io.*;


class Demo{


	public char Winneris(int arr1[],int arr2[]){

		int count1=0;
		int count2=0;
		char A='A';
		char B='B';

		for(int i=0;i<arr1.length;i++){
		  if(arr1[i]>arr2[i]){
			  count1++;
		  }else if(arr2[i]>arr1[i]){
			  count2++;
		  }
	      } 

	      if(count1>count2){
		      return A;
	      }else {
		      return B;
	      }

	      //return -1;
	}



	public static void main(String[] args)throws IOException{

                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

                System.out.println("Enter Size Of Array");
                int Size=Integer.parseInt(br.readLine());

                System.out.println("enter  Array");

                int[]  arr1= new int[Size];

                for(int i =0;i<Size;i++){

                        arr1[i]=Integer.parseInt(br.readLine());
                }
                
                System.out.println("enter 2nd Array");
		
		int[]  arr2= new int[Size];

                for(int i =0;i<Size;i++){

                        arr2[i]=Integer.parseInt(br.readLine());
                }




                 Demo obj = new Demo();

                char  ret =  obj.Winneris(arr1,arr2);
                System.out.println("wineer is :"+ret);



        }

}


