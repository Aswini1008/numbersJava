class Main {

    static String[] ones = {
        "", "One", "Two", "Three", "Four", "Five",
        "Six", "Seven", "Eight", "Nine", "Ten",
        "Eleven", "Twelve", "Thirteen", "Fourteen",
        "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"
    };

    static String[] tens = {
        "", "", "Twenty", "Thirty", "Forty",
        "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
    };

    // Function to convert number to words
    public static String convert(int num) {
        if (num == 0)
            return "Zero";

        if (num < 20)
            return ones[num];

        if (num < 100)
            return tens[num / 10] + " " + ones[num % 10];

        if (num < 1000)
            return ones[num / 100] + " Hundred " + convert(num % 100);

        if (num < 100000)
            return convert(num / 1000) + " Thousand " + convert(num % 1000);

        return "";
    }

    public static void main(String[] args) {
        int num = 1234;
        System.out.println(convert(num));
    }
}
