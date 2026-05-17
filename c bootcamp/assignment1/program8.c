#include<stdio.h>
 void main(){
	 char ch;
	 printf("enter a character\n");
	 scanf("%c",&ch);

	 if(ch>='A'&& ch<='Z'){
		 printf("%c is capital letter\n",ch);
	 }
         if(ch>='a' && ch<='z'){
	            printf("%c is a small letters\n",ch);
	 }
 }	 

