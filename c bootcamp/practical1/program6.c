//WAP TO get 10 numbers from user and find their average


#include<stdio.h>
void main(){
     int i,x,avg=0,ans=0;
     printf("enter a 10 no\n");
     

     for(i=1;i<=10;i++){
	     scanf("%d",&x);
	     ans=ans+x;
	     
	     
     }
       avg=ans/10;
       printf("average=%d",avg);

}      
