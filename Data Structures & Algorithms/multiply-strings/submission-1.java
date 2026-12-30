class Solution {
    public String multiply(String num1, String num2) {
        
        if(num1.equals("0") || num2.equals("0")){
            return "0";
        }
        int m = num1.length(), n = num2.length();
        int[] res = new int[m + n];

        for(int i=m-1; i>=0; i--){
            for(int j = n-1; j>=0; j--){
                int c1 = num1.charAt(i) - '0';
                int c2 = num2.charAt(j) - '0';

                int sum = c1 * c2 + res[i+j+1];
                res[i+j+1] = sum % 10;
                res[i+j] += sum / 10;
            }
        }
        int k = 0;
        while(k < res.length && res[k] == 0){
            k++;
        }

        StringBuilder sb = new StringBuilder();
        for(int i = k;i<res.length;i++){
            sb.append(res[i]);
        }

        return sb.toString();
        
    }
}
