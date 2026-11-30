class Solution {
    public int[] searchRange(int[] nums, int target) {
        int n=nums.length;
        int first=findFirst(nums,target,n);
        int last=findLast(nums,target,n);
    return new int[]{first,last};
    }
    private int findFirst(int[] nums,int x,int n){
        int first=-1;
        int l=0;
        int h=n-1;
        while(l<=h){
            int mid=(l+h)/2;
            if(nums[mid]==x){
                first=mid;
                h=mid-1;
            }
            else if(nums[mid]<x) l=mid+1;
            else h=mid-1;
        }
        return first;
    }
    private int findLast(int[] nums,int x,int n){
        int last=-1;
        int l=0;
        int h=n-1;
        while(l<=h){
            int mid=(l+h)/2;
            if(nums[mid]==x){
                last=mid;
                l=mid+1;
            }
            else if(nums[mid]<x) l=mid+1;
            else h=mid-1;
        }
        return last;
    }
    }