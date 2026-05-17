// Assign array to an array


#include<stdio.h>
void main(){

	int size;
	

	printf("enter the size of an array\n");
	scanf("%d",&size);

	int arr[size];
        printf("enter the element of array\n");
	for(int i=0;i<size;i++){
		scanf("%d",&arr[i]);
	}
}
