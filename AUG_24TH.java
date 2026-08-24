 class AUG_24TH{
    static int binarysearch(int[] arr,int target){
        int start=0;
        int end=arr.length-1;
        while(start <=end){
            int mid=start+(end-start)/2;

            if(arr[mid]>target){
                end=mid-1;
            }
            else if(arr[mid]<target){
                start=mid+1;
            }
            else if(arr[mid]==target){
                return mid;
            }
            

        }
        return -1;

    }
    static int binarysearchdecreasing(int[] arr,int target){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;

            if(arr[mid]<target){
                end=mid-1;
            }
            else if(arr[mid]>target){
                start=mid+1;
            }
            else{
                return mid;
            }

        }
        return -1;
    }

    static void orderAgnosticBinarySearch(int[] arr,int target){
        int start=arr[0];
        int end=arr[arr.length-1];
        if(start<end){
            binarysearch(arr, target);
        }
        else if(start>end){
            binarysearchdecreasing(arr, target);
        }
        else{
            System.out.println("All the elements are same");
        }
    }
    public static void main(String[] args){
        int[] arr={-71,-9,-2,0,3,5,67,91};
        System.out.println(binarysearch(arr, -71)); 
    
    }


//     static int CeilingProblem(int[] arr,int target){
//         int start=0;
//         int end=arr.length;
//         while(start<end){
//             int mid=start+(end-start)/2;
//             if(arr[mid]>target){
//                 end=mid-1;
//             }
//             else if(arr[mid]<target){
//                 start=mid+1;
//             }
//             else{
//                 return mid;
//             }
//         }
//     }
// }

    
