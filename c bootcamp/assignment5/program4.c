/*  a  B  c  D
    b  C  d  E
    c  D  e  F
    d  E  f  G take a no of rows from user */


#include<stdio.h>
void main(){
	int row;
   
      
	  printf("enter no of rows\n");
	  scanf("%d",&row);
          
          for(int i=0;i<row;i++){
              char ch1='a';
	      char ch2='A';
                for(int j=1;j<=row;j++){
			if(j%2==0){
				printf("%c ",ch2+i);
			}else{
				printf("%c ",ch1+i);
			}
			ch1++;
			ch2++;
	       }
	       printf("\n");
	       

	  }
}
    
