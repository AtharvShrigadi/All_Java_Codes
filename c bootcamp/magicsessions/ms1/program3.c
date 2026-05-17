/* WAP TO PRINT ALL COPOiSITE NO BETEWEEN A GIVEN RANGE
  IP=START NO=1
     END NO=15

     OP=4 6 8 9 10 12 14 15 */



#include<stdio.h>
void main(){
	int num1,num2;

	printf("enter a start num\n");
	scanf("%d",&num1);

	printf("enter a end num\n");
	scanf("%d",&num2);
        
	for(int i=num1;i<=num2;i++){
                int count=0;
		for(int j=2;j<num2;j++){
			if(i%j==0){
				count++;
			}
		}
			if(count>=2){
				printf("%d ",i);
			}
		
	}
}


