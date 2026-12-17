class Solution {
    public int reverseBits(int n) {
int count = 0;

        String str = String.format("%32s",
                Integer.toBinaryString(n)).replace(' ', '0');

        for (int i = 0; i < 32; i++) {

            if (str.charAt(i) == '1') {
                count += (long) Math.pow(2, i);
            }
        }

        return count;
}
}