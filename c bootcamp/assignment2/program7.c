// table of 12

#include<stdio.h>
 void main (){
	 int x,y,z,ans=1,i;
         printf("enter a 1st no.\n");
	 scanf("%d",&x);
	 printf("enter a 2nd no.\n");
         scanf("%d",&y);

	for(i=x;i<=y;i++){
		   z=ans*12;
		   printf("%d\n",z);
	           ans++;	
	          }
 }	
	        	
         
