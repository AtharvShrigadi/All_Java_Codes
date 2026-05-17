// String Concat


import java.io.*;
class cocatDemo{


	static String  mystringconcat(String str1, String str2){
		
		char arr1[] = str1.toCharArray();
		char arr2[] = str2.toCharArray();

		char str3[] = new char[arr1.length+arr2.length];
                int k=0;
		for(int i=0;i<arr1.length;i++){
			str3[i]=arr1[i];
		}
		for(int j=arr1.length+1;j<str3.length;j++){
			str3[j]= arr2[k];
			k++;
		}
		
		String str4 = new String(str3);

		return str4;
	}

	public static void main(String[] args)throws IOException{
		
		BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
		
		String str1 = br.readLine();
		String str2 = br.readLine();

		String ret = mystringconcat(str1,str2);

		System.out.println(ret);
	}
}

          
