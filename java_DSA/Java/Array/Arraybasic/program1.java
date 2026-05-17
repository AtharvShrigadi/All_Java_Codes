
//Last Index 1 in given binary string


import java.io.*;


class Lastone{

	
	void Last(String arr){

		char x='1';
		int m=0;

		for(int i=0;i<arr.length();i++){

			if(arr.charAt(i)==x){
				m=i;
			}
		}
		System.out.println(m);
	}


	public static void main(String[] args)throws IOException{


	    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
			

		   System.out.println("Enter A Binary String");
		   String arr= br.readLine();

	   	   Lastone obj= new Lastone();
		   obj.Last(arr);
	}
}




