//product of 1to 10

#include<stdio.h>
 void main (){
         int x,y,ans=1,i;
         printf("enter a 1st no.\n");
         scanf("%d",&x);
         printf("enter a 2nd no.\n");
         scanf("%d",&y);
       for(i=x;i<=y;i++){
	       if(x==1 && y==10){
		    ans=ans*i;
	       }
     }	       
		    printf("ans=%d\n",ans);
 }		    
