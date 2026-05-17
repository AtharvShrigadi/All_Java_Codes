/*1 2 3 
  a b c
  1 2 3
  a b c */

#include<stdio.h>
void main(){
	int row;
	char ch;
	     printf("enter no of rows\n");
             scanf("%d",&row);
              
	     for(int i=1;i<=row;i++){
		ch='a';
		for(int j=1;j<=3;j++){
		     if(i%2==0){
			 printf("%c ",ch);
			 ch++;
		    }else{
			   printf("%d ",j);
		    }
		}
	       printf("\n");
	     }
}	     


