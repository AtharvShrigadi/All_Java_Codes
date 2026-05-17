// find uncommon element in array


import java.io.*;

class Demo{

	public static void main(String[] args) throws IOException{

		BufferedReader br= new BufferedReader(new InputStreamReader(System.in));

		System.out.println("enter size of array1");
		int size1 = Integer.parseInt(br.readLine());

		int arr1[] = new int[size1];

		System.out.println("enter 1st array elements");
		for(int i =0;i<arr1.length;i++){
			arr1[i]=Integer.parseInt(br.readLine());
		}


		System.out.println("enter size of array2");
		int size2 = Integer.parseInt(br.readLine());

                int arr2[] = new int[size2];

                System.out.println("enter 2nd array elements");
                for(int i =0;i<arr2.length;i++){
                        arr2[i]=Integer.parseInt(br.readLine());
                }

		
		System.out.println("uncommon elements are");
		for(int i=0;i<arr1.length;i++){
		   boolean x = false;
		   for(int j=0;j<arr2.length;j++){
			
		           if(arr1[i]==arr2[j]){
				   
				   x = true;
                                    break;
			}
		   }
		 if(x== false){
			 System.out.println(arr1[i]);
		}
	}
	for(int i=0;i<arr2.length;i++){
		 boolean x= false;
                   for(int j=0;j<arr1.length;j++){

                           if(arr2[i]==arr1[j]){

                                   x = true;
                                    break;
                        }
                   }
                 if(x== false){
                         System.out.println(arr2[i]);
                }
        }

    }
}



