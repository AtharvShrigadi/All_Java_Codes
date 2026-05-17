//WAP in which according to the month no. print the no. of days in month
// ip =7 o/p july has 31 days


#include<stdio.h>
void main(){
	int x;
	printf("enter a no of month\n");
	scanf("%d",&x);

       	switch(x){

		case 1:
		    printf("january has 31 days\n");
		    break;
		    
                case 2:
		      printf("february has 28/29 days\n");
		      break;
                case 3:      
                     printf("march has 31 days\n");
		     break;
	        case 4:
		     printf("april has 30 days\n");
		     break;     
                case 5:
		     printf("may has 31 days\n");
		     break;
		case 6:
		     printf("june has 30 days\n");
		     break;
                case 7:
		     printf("july has 31 days\n");
		     break;
                case 8:
		     printf("august has 31 days\n");
		     break;
                case 9:
		     printf("september has 30 days\n");
		     break;
                case 10:
		     printf("october has 31 days\n");
		     break;
                case 11:
		     printf("november has 30 days\n");
		     break;
                case 12:
                     printf("december has 31 days\n");
		     break;
		default:
		     printf("it is not a month\n");
	}

}	


