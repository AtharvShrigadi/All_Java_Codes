//print the divisors and count of divisors and its addiion



#include<stdio.h>
void main(){
	int x,i,count=0,sum=0;
	printf("enter a no\n");
	scanf("%d",&x);
        
	printf("the divisors are %d\n",x);
       	for(i=1;i<=x;i++){
           
		if(x%i==0){
		printf("%d\n",i);	
                        count++;
	                sum=sum+i;
		}
	}
	      
              printf("the count divisors are %d\t",count);
              printf("the addition divisors are %d\t",sum);
}	      
				


