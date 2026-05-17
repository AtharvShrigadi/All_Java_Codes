// Find Common elements from threesorted Array



import java.io.*;
import java.util.*;


class Demo{
          
	public ArrayList<Integer> Common(int arr1[],int arr2[],int arr3[]){
		
		ArrayList<Integer> arl= new ArrayList<>();

		int common=0;
		int i=0,j=0,k=0;

		while(i<arr1.length && j<arr2.length && k<arr3.length){
			
			if(arr1[i]==arr2[j] && arr2[j]==arr3[k]){
				common=arr1[i];
				arl.add(common);
				i++;
				j++;
				k++;
			}else if(arr1[i]<arr2[j]){
				i++;
			}else if(arr2[j]<arr3[k]){
				j++;
			}else{
				k++;
			}
		}

		return arl;
	}
		

 public static void main(String[] args)throws IOException{



           BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

           System.out.println("Enter Size Of Array");
           int Size1=Integer.parseInt(br.readLine());

           System.out.println("Enter Array");
           int[] arr1 = new int[Size1];


           for(int i=0;i<Size1;i++){

                   arr1[i]=Integer.parseInt(br.readLine());
           }

           System.out.println("Enter Size Of 2nd  Array");
           int Size2=Integer.parseInt(br.readLine());

           System.out.println("Enter 2nd Array");
           int[] arr2 = new int[Size2];


           for(int i=0;i<Size2;i++){

                   arr2[i]=Integer.parseInt(br.readLine());
           }

           System.out.println("Enter Size Of 3rd Array");
           int Size3=Integer.parseInt(br.readLine());

           System.out.println("Enter Array");
           int[] arr3 = new int[Size3];


           for(int i=0;i<Size3;i++){

                   arr3[i]=Integer.parseInt(br.readLine());
           }
     

          Demo obj = new Demo();
         ArrayList<Integer> ret= obj.Common(arr1,arr2,arr3);
	
	 Iterator it = ret.iterator();
           
	 System.out.println("Common elements are");

	 while(it.hasNext()){
		 System.out.print(it.next()+" ");	
       }
       System.out.println(" ");
       
}
}

