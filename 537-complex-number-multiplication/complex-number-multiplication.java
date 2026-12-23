class Solution {
    public String complexNumberMultiply(String num1, String num2) {
        String[] a = num1.split("\\+|i");
        String[] b = num2.split("\\+|i");

        int x1 = Integer.parseInt(a[0]);
        int y1 = Integer.parseInt(a[1]);

        int x2 = Integer.parseInt(b[0]);
        int y2 = Integer.parseInt(b[1]);

        int real = x1 * x2 - y1 * y2;
        int imaginary = x1 * y2 + y1 * x2;

        return real + "+" + imaginary + "i";
    }
}