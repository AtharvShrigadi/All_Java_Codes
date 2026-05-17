/* 3  b  1  d
   a  2  c  0
   3  b  1  d
   a  2  c  0 take a no of rows from user*/


#include<stdio.h>
void main(){
	int row;

	    printf("enter no of rows\n");
	    scanf("%d",&row);

	   for(int i=1;i<=row;i++){
		  int x=row-1;
		 char ch='a';
		 for(int j=1;j<=row;j++) {
			    if(i%2!=0){
			         if(j%2==0){
				      ch++;
			              printf("%c ",ch);
				      
				      }else{
					 printf("%d ",x);
                                          x--;
                                          x--;
				      }
			    }if(i%2==0){
				    if(j%2!=0){
					    printf("%c ",ch);
					    ch++;
					    ch++;
				    }else{
					    x--;
					    printf("%d ",x);
					    x--;
					    
				    }
			    }
		 }
		 printf("\n");
	   }
}







