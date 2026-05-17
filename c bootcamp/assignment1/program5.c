#include<stdio.h>
void main (){
	int x;
	 printf("enter a x\n");
	 scanf("%d",&x);

	 if( x%5==0 && x%11==0){
		 printf("it is divisible by 5 and 11 \n");
	 }else{
	     printf("it is not divisible by 5 and 11\n");
        }
}	 
