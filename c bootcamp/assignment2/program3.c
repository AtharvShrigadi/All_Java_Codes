//WAP TO PRINT THE FIRST 10 THREE DIGIT NO

#include<stdio.h>
void main(){
	int x,y,i;
	printf("enter a first 3 digit number\n");
	scanf("%d",&x);
	printf("enter a second 3 digit number\n");
	scanf("%d",&y);
        
	for(i=x;i<=y;i++){
		if(x==100 && y==109){
			printf("%d\n",i);
		}
	}
}	

