// wrong type  (Singly Linked List)

#include<stdio.h>
#include<stdlib.h>

typedef struct Node{
          int data;
  	struct Node *next;
}nd;

void main(){

	nd*head=NULL;

//First Node

	nd*newNode=(nd*)malloc(sizeof(nd));

	newNode->data=10;
	newNode->next=NULL;

//Connecting first node

	head=newNode;
//Second Node

	newNode=(nd*)malloc(sizeof(nd));

 	newNode->data=20;
	newNode->next=NULL;

//Connecting second node

	head->next=newNode;

//Third Node

	newNode=(nd*)malloc(sizeof(nd));

	newNode->data=30;
	newNode->next=NULL;

//Connecting Third Node

	head->next->next=newNode;

//print datas

	nd*temp=head;

	while(temp !=NULL){
		
		printf("%d\n",temp->data);
		temp = temp->next;
	}
}
















