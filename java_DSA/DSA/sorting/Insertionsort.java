
import java.io.*;


class Demo{

	void insertionsort(int arr[]){

                    for(int i=1;i<arr.length;i++){
	                int current=arr[i];
    			int j= i-1;

			while(j>=0 && current<arr[j]){
				arr[j+1]=arr[j];
				j--;
			}
			
			arr[j+1]=current;
		    }			                                                            
	}

	 void printSort(int arr[]){

                System.out.println("Bubble Sorted Array is");

                for(int i=0;i<arr.length;i++){
                        System.out.print( arr[i] );
                }
                System.out.println();
        }

        public static void main(String args[])throws IOException{

                BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

                 System.out.println("Enter Size of Array");
                 int size= Integer.parseInt(br.readLine());

                 System.out.println("Enter Array");

                 int arr[] = new int[size];

                 for(int i=0;i<size;i++){
                         arr[i]=Integer.parseInt(br.readLine());
                 }

                 Demo obj=new Demo();

                 obj.insertionsort(arr);
                 obj.printSort(arr);
        }
 
}


