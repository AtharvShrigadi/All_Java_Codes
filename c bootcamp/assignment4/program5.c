/*  D  C  B  A
    e  d  c  b
    F  E  D  C
    i  g  e  d take a no. of rows from user */


#include<stdio.h>
void main(){
	int row;
        char  ch='D',sch='e';

	printf("enter no. of rows\n");
	scanf("%d",&row);

	for(int i=1;i<=row;i++){
	// char  ch='D',sch='e'; 

	 for(int j=1;j<=row;j++){ 
	   if(i%2==0){
		   printf("%c ",sch);
		   sch--;
	   }else{
		   printf("%c ",ch);
		   ch--;
	   }
	}
	printf("\n");
	ch++;
	sch++;
   }
}
