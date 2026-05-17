//count the no.of digit


#include<stdio.h>
void main(){
	int x,y,count=0;

	printf("enter a no\n");
	scanf("%d",&x);
        
	int i=x;
	while(i!=0){
		y=i%10;
        	count++;
		i=i/10;
	}
        printf("%d",count );
}	

