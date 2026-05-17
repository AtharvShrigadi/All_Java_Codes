//revese order no 100-1

#include<stdio.h>
void main(){
	int x,y,i;
	printf("enter a 1st no.\n");
	scanf("%d",&x);
	printf("enter a 2nd no.\n");
	scanf("%d",&y);

       for(i=y;i>=x;i--){
	     if(y==100 && x==1){
		 printf("%d\n",i);
	}
  }
}       
