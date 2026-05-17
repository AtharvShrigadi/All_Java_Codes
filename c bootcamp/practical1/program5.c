//WAP to print that takes a no from 0 to 5 if the no is grater than 5 enter no, is grater than 5



#include<stdio.h>
void main(){
	int x;
	printf("enter a no in b/w o to 5\n");
	scanf("%d",&x);

	switch(x){

		case 1:
		    printf("spelling of 1 is one\n");
		    break;
		case 2:
		    printf("spelling of 2 is two\n");
		    break;
		case 3:	    
                    printf("spelling of 3 is three\n");
                    break;
		case 4:
	            printf("spelling of 4 is four\n");
                    break;
		case 5:
	            printf("spelling of 5 is five\n");
		    break;
		default:
	           printf(" %d is grater than 5\n",x);
	}
}	

