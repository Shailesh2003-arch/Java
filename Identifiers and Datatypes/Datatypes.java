class Datatypes {

    // Here in this lecture we will learn Datatypes in Java as well as Identifiers.
    public static void main(String[] args) {

        // Syntax
        // Datatype_name name_of_the_variable = value;

        // Java have 2 type of datatypes.

        // 1. Primitive
        // 2. User Defined Data type (Non-Primitive) Classes and Object.

        // Integer --> int
        // Real --> Float, Double
        // Character --> Char
        // Boolean --> Boolean

        // INTEGER --> There are 4 type of Integer types
        // 1) byte
        // 2) short
        // 3) int
        // 4) long

        // bytes ranges from -128 to 127 (8 bit)
        // short ranges from -32768 to 32767 (16 bit)
        // int ranges from -2147483648 to 2147483647
        // long ranges from -9223372036854774808 to 9223372036854774807

        // Floating Numbers

        // 1) double --> 64 bits
        // 2) float --> 32 bits

        // Character

        // char --> uses 16 bits for unicode.

        // Boolean --> boolean

        byte first_number = 4;
        byte second_number = 6;

        int result = first_number + second_number;
        System.out.println(result);

        short number = 2;
        System.out.println(number);

        int newNumber = 34;
        System.out.println(newNumber);

        long hugeNumber = 78237682;
        System.out.println(hugeNumber);

        int nameInitial = 'a';
        System.out.println(nameInitial);

        // This is about type conversion...
        // Where we have --> Implicit type conversion -> Widening
        // Explicit type conversion -> Narrowing --> Need to use () and then
        // variable_name

        int numberr = 32;
        byte numberInByte = (byte) number;
        System.out.println(numberInByte);

    }
}