// addition of 1 to 10 0dd no

#include<stdio.h>
 void main (){
         int x,y,ans=0,i;
         printf("enter a 1st no.\n");
         scanf("%d",&x);
         printf("enter a 2nd no.\n");
         scanf("%d",&y);
       
	 for(i=x;i<=y;i++){
	    if(i%2==1){	 
		 if(x==1 && y==10){
		   ans=ans+i;
	         }
          }

      }	    
      printf("addition of odd no. 1 to 10 is=%d\n",ans);
 }      
