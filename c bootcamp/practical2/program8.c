//take a input from user and print the product of digit


#include<stdio.h>
void main(){
	int num,y,ans=1;

	printf("enter a num\n");
	scanf("%d",&num);

	int i=num;

	while(i!=0){
                 y=i%10;
		 ans=ans*y;
		 i=i/10;
	}
        printf("product of digit:%d\n",ans);
}	
	
