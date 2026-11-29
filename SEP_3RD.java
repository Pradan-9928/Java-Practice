// class SEP_3RD{
//     static int[] LC_34(int[] arr,int target){
//         int[] ans={-1,-1};
//         int start=Binary_Search(arr,7,true);
//         int end=Binary_Search(arr,7,false);
//         ans[0]=start;
//         ans[1]=end;
//         return ans;


//     }
//     //This Function just returns the index of the target- Classic Binary Search
//     static int Binary_Search(int[] arr,int target,boolean findStartIndex){
//         int ans=-1;
//         int start=0;
//         int end=arr.length-1;
//         while(start<end){
//             int mid=start+(end-start)/2;
//             if(arr[mid]<target){
//                 start=mid+1;
//             }
//             else if(arr[mid]>target){
//                 end=mid-1;
//             }
//             else{
//                 ans=mid;
//                 if(findStartIndex){
//                     end=mid-1;
//                 }
//                 else{
//                     start=mid+1;
//                 }
//             }
//         }
//         return ans;

//     }

//     public static int Infinity_Arr(int[] arr,int target){
//         ans={-1,-1};
//         for(int i=0;i<100;i++){
//             int start=0;
//             int end=2^i;
//             if(target<arr[end]){
//                 ans[0]=Binary_Search(arr,target,true);
//                 ans[1]=Binary_Search(arr, target, false);
//                 return ans;
//             }

//         }

//     }
//     public static void main(String[] args){
//         int[] arr={5,7,7,8,8,10};
//         int target=7;
//         LC_34(arr, target);


//     }
// }