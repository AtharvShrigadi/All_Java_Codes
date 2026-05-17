//WAP find Occurences of vowels



import java.io.*;
import java.util.*;

class Demo{


public static void main(String[] args)throws IOException{
                BufferedReader br= new BufferedReader(new InputStreamReader(System.in));

		
		System.out.println("Enter A String");
                 String str = br.readLine();

	        int arr[]=new int[26];

		for(int i=0;i<str.length();i++){
			if(str.charAt(i)=='a' || str.charAt(i)=='e' || str.charAt(i)=='i'|| str.charAt(i)=='o' || str.charAt(i)=='u'){
			   char c = str.charAt(i);
			    arr[c-'a']++;
			}
		}

		for(int i=0;i<26;i++){
			if(arr[i]>0){
				System.out.println((char)(97+i)+"="+arr[i]);
			}
		}

        }
}

