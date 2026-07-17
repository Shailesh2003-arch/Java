class Operators {
    // In this specific lecture we will understand operators in Java...

    public static void main(String[] args) {

        // Arithmetic Operator

        int number_1 = 10;
        int number_2 = 5;

        // addition operator
        int result = number_1 + number_2;
        System.out.println(result);

        // substraction operator
        int substraction = number_1 - number_2;
        System.out.println(substraction);

        // multiplication
        int product = number_1 * number_2;
        System.out.println(product);

        // divide
        int division = number_1 / number_2;
        System.out.println(division);

        // remainder

        int remainder = number_1 % number_2;
        System.out.println(remainder);

        // operation & assignment operation...

        // int number_3 = number_1 += 1;
        // System.out.println(number_3); // 11

        // int number_4 = number_2 -= 2;
        // System.out.println(number_4); // 3

        // int number_5 = number_1 *= 2;
        // System.out.println(number_5); // 22

        // int number_6 = number_2 /= 2;
        // System.out.println(number_6);

        // int number_7 = number_2 %= 2;
        // System.out.println(number_7);

        // System.out.println(number_1 + " " + number_2);

        // Preincrement...
        // int preincrement = ++number_1 + 2;
        // System.out.println(preincrement); // 25

        // Postincrement...

        // int postincrement = preincrement++ + 2;
        // System.out.println(postincrement); // 27

        // Relational Opertors...

        // 1. ==
        // 2. !=
        // 3. >
        // 4. <
        // 5. >=
        // 6. <=

        System.out.println(2 > 3); // false
        System.out.println(2 < 3); // true
        System.out.println(2 >= 3); // false
        System.out.println(2 <= 3); // true
        System.out.println(2 == 3); // false
        System.out.println(2 != 3); // true

        // Bitwise operator

        // 1. & (Bitwise AND)
        // 2. | (Bitwise OR)
        // 3. ^ (Exclusive OR)
        // 4. ~ (Bitwise NOT)
        // 5. >> (Bitwise Right Shift)
        // 6. << (Bitwise Left Shift)

        int a = 2;
        int b = 3;

        int c = a & b;
        System.out.println(c); // 2

        // Exclusive OR (Odd number of 1s) 0 1 1 0

        // Exclusive NOT
        // Reverse Bits

        // Left Shift Operator <<
        int b_ = 8;
        b_ = b_ << 1;
        System.out.println(b_);
        b_ = b_ << 1;
        System.out.println(b_);

        // Relational Operators
        // &&
        // ||
        // !
    }
}