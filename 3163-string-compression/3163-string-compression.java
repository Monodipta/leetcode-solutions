class Solution {
    public int compress(char[] chars) {
        int write =0;
        int read=0;

        while(read<chars.length){
            char currentChar=chars[read];
            int count=0;

            while(read<chars.length && chars[read] == currentChar){
                read++;
                count++;
            }
            chars[write++]=currentChar;

            if(count>1){
                for(char digit:Integer.toString(count).toCharArray()){
                    chars[write++]=digit;
                }
            }
        }
        return write;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna