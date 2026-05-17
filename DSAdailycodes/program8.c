// Take Input From User



#include<stdio.h>
#include<stdlib.h>

typedef struct movie{
	char Mname[20];
       float imdb;
       struct movie*next;
}mov;

mov*head=NULL;

void addNode(){

	mov*newNode=(mov*)malloc(sizeof(mov));

	printf("enter Movie Name\n");
	fgets(newNode->Mname,15,stdin);


	printf("Enter Rating\n");
	scanf("%f",&newNode->imdb);
	
	getchar();
 

	newNode->next=NULL;

	if(head==NULL){
		
		head=newNode;
	}else{
		mov*temp=head;

		while(temp->next!=NULL){
			temp=temp->next;
		}
		temp->next=newNode;
	}
    }


void printLL(){

	mov*temp=head;

	while(temp!=NULL){
		printf("%s=%f",temp->Mname,temp->imdb);
		temp=temp->next;
	}
  }
void main(){

	addNode();
	addNode();
	printLL();
}

