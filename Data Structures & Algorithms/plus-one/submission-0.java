class Solution {
    public int[] plusOne(int[] digits) {
        int carry = 1;
        int[] res = new int[digits.length];

        for(int i = digits.length-1;i>=0;i--){
            int sum = digits[i] + carry;
            int rem = sum % 10;
            carry = sum /10;

            res[i] = rem;
        }
        if(carry == 1){
            int[] result = new int[res.length + 1];
            result[0] = carry;
            for(int i=1;i<result.length;i++){
                result[i] = res[i-1];
            }
            return result;
        }
        return res;

    }
}
