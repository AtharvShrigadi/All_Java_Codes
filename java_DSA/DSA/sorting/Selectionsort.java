


import java.io.*;

class Demo{

	void selectionsort(int arr[]){

		for(int i=0;i<arr.length;i++){
			int smallest=i;
		  for(int j=i+1;j<arr.length;j++){
		 
	           if(arr[smallest]>arr[j]){
			  smallest=j;
		     }
		  }
		  int temp=arr[smallest];
		  arr[smallest]=arr[i];
		  arr[i]=temp;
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

                 obj.selectionsort(arr);
                 obj.printSort(arr);
        }
}

