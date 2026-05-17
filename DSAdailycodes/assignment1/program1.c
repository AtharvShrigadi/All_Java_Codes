/*Write a program for the linked list for mall connect 3 mall (name,number,&revenue)*/

 

#include<stdio.h>
#include<stdlib.h>

typedef struct mall{
	     
		char Mname[20];
		int  no;
	       float rev;
       	       struct mall*next;
}mall;

mall*head=NULL;

void createNode(){

	mall*newNode=(mall*)malloc(sizeof(mall));
	getchar();






void main(){
	int Nnodes;

	printf("enter no. of nodes\n");
	scanf("%d",&Nnodes);

	for(i=1;i<=Nnodes;i++){
		
		addNode();
	}

	printLL();
}
