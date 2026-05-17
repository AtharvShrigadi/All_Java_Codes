//WAP that takes angles of a triangle from the user and print wheather that triangle is valid or not
//30 60 90 is invalid


#include<stdio.h>
    void main(){
	    int x,y,z;
	    printf("enter values of x,y,z\n");
	    scanf("%d %d %d",&x,&y,&z);

	    if(x+y+z==180){
		    printf("triangle is valid\n");
	    }else{
		printf("triangle is invalid\n");
	    }
    }    	    
