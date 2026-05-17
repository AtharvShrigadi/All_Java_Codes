// Merger Sort





import java.io.*;


class Mergesort{

	
	void merge(int arr[],int l,int m, int r){
                 
		int conquer[]= new int[r-l+1];

		   int idx1=l;
		   int idx2=m+1;
		   int x=0;

		   while(idx1 <=m && idx2<=r){

			   if(arr[idx1]<=arr[idx2]){
				   conquer[x++]=arr[idx1++];
			   }else{
				   conquer[x++]=arr[idx2++];
			   }
		   }

		   while(idx1<=m){
			   conquer[x++]=arr[idx1++];
		   }
		   while(idx2 <= r){
			   conquer[x++]= arr[idx2++];
		   }

		   int j=l;
		   for(int i=0;i<conquer.length;i++){
			   arr[j]=conquer[i];
			   j++;
		   }
	}
	

	void sort(int arr[],int l, int r){

		if(l<r){

		   // Find the Middle point
		   int m= l + (r-l)/2;
		
		 // Sort first And Second halves
		   sort(arr,l,m);
		   sort(arr,m+1,r);

			
		   //Merge The Sorted halves
	           merge(arr,l,m,r);
		}
	}

	static void printArray(int arr[]){

		for(int i=0;i<arr.length;++i){
			System.out.print(" "+arr[i]);
		}

			System.out.println();
        }

	public static void main(String args[])throws IOException{

		
	        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

		System.out.println("Enter Size Of Array");
		int Size= Integer.parseInt(br.readLine());

		
		int arr[] = new int[Size];

		System.out.println("Enter Array");

		for(int i=0;i<Size;i++){
		 arr[i]= Integer.parseInt(br.readLine());
		}
                 
		System.out.println("Given Array is");
		printArray(arr);

		Mergesort obj = new Mergesort();

		obj.sort(arr,0,arr.length-1);
			
		System.out.println("\nSorted Array is");
		printArray(arr);
	}
}

