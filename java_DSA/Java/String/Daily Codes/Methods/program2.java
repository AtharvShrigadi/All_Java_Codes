//method 2: Length


import java.io.*;
class stringDemo{

	static int mylength(String str1){

		char arr1[]= str1.toCharArray();
		int count=0;

		for(int i=0;i<arr1.length;i++){
			count++;
		}

		return count;
	}

	public static void main(String[] args)throws IOException{
	
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.println("Enter string");
		String str1 = br.readLine();

		int ret = mylength(str1);

		System.out.println("length of string is:"+ret);
	}
}
