import java.util.HashSet;
import java.util.Set;
class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums)
        {
            set.add(num);
        }
        for(int num : nums)
        {
            int rev = reverseDigit(num);
            if(!set.contains(rev)){
                return num;
            }
        }
        return -1;
    }
    private static int reverseDigit(int num)
    {
        int rev = 0;
        while(num > 0)
        {
            rev = rev * 10 + (num % 10);
            num /= 10;
        }
        return rev;
    }
}