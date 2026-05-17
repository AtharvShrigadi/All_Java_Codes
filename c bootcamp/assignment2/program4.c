//WAP TO PRINT EVEN NUMBERS IN 1-100

#include<stdio.h>
void main(){
	int x,y,i;
	printf("enter a 1st no.\n");
	scanf("%d",&x);
	printf("enter a 2nd no.\n");
	scanf("%d",&y);

	for(i=x;i<=y;i++){
	   if(x==1 && y==100){
		if(i%2==0){
			printf("%d\n",i);

		}
	}
    }
}	
