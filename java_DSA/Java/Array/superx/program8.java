// find a number which number on its left is less than or equal to its self


import java.io.*;

class Demo{

	 
       public int max(int no){

	       int count=0;
	       int leftno=0;
	       int max=Integer.MIN_VALUE;

	       while(no>0){

		       leftno=no%10;

		       if(leftno>max){
			       max=leftno;
			       
		       }
		    	
		        count++; 
		       no=no/10;
	       }
		
	       if(count==0){
		        return -1;
	       }

	       return max;
       }
	
	
	
	public static void main(String[] args)throws IOException {

             BufferedReader br= new BufferedReader(new InputStreamReader(System.in));

	     System.out.println("Enter A no.");
	     int no= Integer.parseInt(br.readLine());

	     Demo obj = new Demo();

	     int ret=obj.max(no);

	     System.out.println(ret);
	}

}
