//print ASCII value of 0-127

#include<stdio.h>
void main(){
	int x,y,i;
	
	printf("enter a 1st no.\n");
        scanf("%d",&x);
        printf("enter a 2nd  no.\n"); 	
        scanf("%d",&y);

       for(i=x;i<=y;i++){
               printf(" %c=%d\n",i,i);
          }
}       
