//even no, in reverese order and odd no are in straight order

#include<stdio.h>
void main(){
     int x,i,y,j;

     printf("enter a start no\n");
     scanf("%d",&x);
    
     printf("enter a start no\n");
     scanf("%d",&y);
     for(i=y;i>=x;i--){
	     if(i%2==0){
		     printf("%d ",i);
	     }
         }printf("\n");
         
     for(j=x;j<=y;j++){ 
                 if(j%2==1){
	              printf("%d ",j);
      }
   }     
}

