// wrond code but for knowledge (singly linked list)


#include<stdio.h>
#include<stdlib.h>

typedef struct student{
        int id;
       float ht;
       struct student*next;
}stud;

stud* addNode(stud*head){

        stud*newNode=(stud*)malloc(sizeof(stud));

        newNode->id=1;
        newNode->ht=5.5;
        newNode->next=NULL;
        head=newNode;

	return head;

}
stud*printLL(stud*head){

        stud*temp=head;

        while(temp !=NULL){

        printf("%d",temp->id);
        printf("%f",temp->ht);
        temp=temp->next;

        }
}

void main(){

	stud*head=NULL;
        addNode(head);
        printLL(head);
}

