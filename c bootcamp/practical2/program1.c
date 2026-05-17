//wap to print the sum of no that are not divisible bu3 up to given no


#include<stdio.h>
void main(){
	int x,i,sum=0;
		printf("enter the no\n");
		scanf("%d",&x);
	       
	for(i=1;i<=x;i++){
		if(i%3!=0){

			sum=sum+i;
		}	
			
	}	
              printf("sum of not dividible by3 and their sum is %d\n",sum);

	 
}	
		
