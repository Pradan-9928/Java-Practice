class AUG_28TH{
    static int ceilingNumber(int[] arr,int target){
        //Ceiling of a number
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;                  
            if(arr[mid]<target){
                start=mid+1;
            }
            else if(arr[mid]>target){
                end=mid-1;
            }
            else{
                return mid;
            }
        }
        return start;
    }
    static int floorNumber(int[] arr,int target){
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid=start +(end-start)/2;
            if(arr[mid]<target){
                start=mid+1;
            }
            else if(arr[mid]>target){
                end=mid-1;
            }
            else{
                return mid;
            }
        }
        return end;
    }
    public static char nextGreatestLetter(char[] letters, char target) {
        int start=0;
        int end=letters.length-1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(letters[mid]<target){
                start=mid+1;
            }
            else if(letters[mid]>target){
                end=mid-1;
            }
            else{
                return letters[mid];
            }
        
        }
        return letters[start];

    }
    public static void main(String[] args){
        int[] arr={-23,-19,-12,3,45,67,89,100};
        char[] letters={'a','e','f','i','o','o','x'};
        System.out.println(ceilingNumber(arr, 2));
        System.out.println(floorNumber(arr,2));
        System.out.println(nextGreatestLetter(letters,'b'));

    }
    
}