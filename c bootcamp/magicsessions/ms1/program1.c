/* WAP to print all the divisors of given no
  ip=30
  op=1 2 3 5 6 10 15 30 */

#include<stdio.h>
void main(){
	int x;

	printf("Enter a no\n");
	scanf("%d",&x);

	for(int i=1;i<=x;i++){
		if(x%i==0){
			printf("%d ",i);
		}
	}
}
