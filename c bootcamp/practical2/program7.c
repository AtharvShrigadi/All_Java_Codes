//take an input frpm user and sum of digit

#include<stdio.h>
void main(){
	int x,i,y,sum=0;

	printf("enter the no:\n");
	scanf("%d",&x);
       
	i=x;
	while(i!=0){
                y=i%10;

	        sum=sum+y;

	        i=i/10;
	}
        
        printf("sum of digit=%d\n",sum);
}	



