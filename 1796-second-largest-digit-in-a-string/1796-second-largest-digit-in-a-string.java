class Solution {
    public int secondHighest(String s) {
        int i = 0;
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        while(i < s.length())
        {
            int digit = s.charAt(i) - '0';
            if(Character.isDigit(s.charAt(i)))
            {
                if (digit > largest) {
                    secondLargest = largest;
                    largest = digit;
                }
                else if (digit > secondLargest && digit != largest) {
                    secondLargest = digit;
                }
            }
            i++;
        }
        if(secondLargest == Integer.MIN_VALUE)
        {
            return -1;
        }
        return secondLargest;
    }
}