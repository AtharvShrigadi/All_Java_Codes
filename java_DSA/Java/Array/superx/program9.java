// conver all even indexes of string to uppercase and odd indexes of a string to lowercase





import java.io.*;
import java.util.*;

class Demo{


	char[] convertstring(String str){

		char[] ch=str.toCharArray();

		for(int i=0;i<ch.length;i++){

			if(i%2==0){
				ch[i]=Character.toUpperCase(ch[i]);
			}else{
				ch[i]=Character.toLowerCase(ch[i]);
			}
		}
			return ch;                                                                                            // if we return the chaear array then they write a string
	}


public static void main(String[] args)throws IOException{
                BufferedReader br= new BufferedReader(new InputStreamReader(System.in));


                System.out.println("Enter A String");
                 String str = br.readLine();

		 Demo obj= new Demo();
		 
		 System.out.println(obj.convertstring(str));
	}
}
