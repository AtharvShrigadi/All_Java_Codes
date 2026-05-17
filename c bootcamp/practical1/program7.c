//pythagoras

#include<stdio.h>
void main(){
	int a,b,c;
        printf("enter the values of a,b,c\n");
	scanf("%d %d %d",&a,&b,&c);

	if(a*a==b*b+c*c || b*b==a*a+b*b || c*c==a*a+b*b){
		printf("pythagoras applied\n");
	}else{
	     printf("pythagoras not applied\n");
	}	     
}
