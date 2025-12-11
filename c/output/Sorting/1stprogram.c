//  #include<stdio.h>
//  int main(){
// int arr[6]={1,4,3,6,7,9};
// for(int i=0;i<5;i++){
//     for(int j=i+1;j<6;j++){
//         if(arr[i]+arr[j]==10){
//             printf("(%d %d)\n",arr[i],arr[j]); 
//         }
//     }
// }
//     return 0;
//  }
#include<stdio.h>
int main(){
   int arr[10]={1,3,5,7,9,2,4,5,6,7};
   int i=0,j=9;
while(i<j){
    if(arr[i]+arr[j]==16){
        printf("%d %d\n",arr[i],arr[j]);
        break;
    }
    else if(arr[i]+arr[j]>=16) j--;
    else i++;
}
    return 0;
}