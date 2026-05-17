//write a program to check wheather input is leap year or not 


#include<stdio.h>
void main(){
	int x;
       
       printf("enter a year\n");
       scanf("%d",&x);
       
        if(x%4==0){
		printf("%d it is a leap year",x);
	}else{
		printf("%d it is not leap year",x);
	}


}	
