/*_ _ _ _ A
  _ _ _ A B
  _ _ A B C
  _ A B C D
  A B C D E*/

#include<stdio.h>
void main(){
	int row;
	char ch;
	
	 printf("enter no of rows\n");
	 scanf("%d",&row);

	 for(int i=1;i<=row;i++){
		 ch='A';
	       for(int sp=row-1;sp>=i;sp--){
                     printf("_ ");
	       }
	       
	       for(int j=1;j<=i;j++){
		   printf("%c ",ch);
	           ch++;
	     }
            printf("\n");
          }
}	 	 
