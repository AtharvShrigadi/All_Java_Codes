#include<stdio.h>
void main(){
	char var1,var2;

	printf("enter 1st variable\n");
	scanf(" %c",&var1);
	printf("enter 2nd variable\n");
	scanf(" %c",&var2);

	while(var1<=var2){
		if(var1== 'A' ||var1== 'E' ||var1== 'I' ||var1== 'O' ||var1== 'U'){
			printf("%d is a vowel\n",var1);
		}else{
		    printf("%d is a consonent\n",var1);
		}
               var1++;
	}
}	

