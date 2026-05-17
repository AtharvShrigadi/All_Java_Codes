//take input from user and print the no im reverse




#include<stdio.h>
void main(){
	 int num,y,rev=0;

	 printf("enter the num\n");
	 scanf("%d",&num);

        int i=num;
	while(i!=0){
		y=i%10;
		rev=rev*10+y;
	        i=i/10;
	}
         printf("reverse num is:%d\n",rev);
}	 
