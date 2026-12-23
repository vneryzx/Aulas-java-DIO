public class Bitwise {
    public static void main(String[] args)  {
        int a = 10; // 0101
        int b = 12; // 0011

        // AND bit a bit
        int andResult = a & b; // 0001
        System.out.println("AND: " + andResult);

        // OR bit a bit
        int orResult = a | b; // 0111
        System.out.println("OR: " + orResult);

        // XOR bit a bit
        int xorResult = a ^ b; // 0110
        System.out.println("XOR: " + xorResult);

        // NOT bit a bit
        int notResult = ~a; // 1010 (em complemento de dois)
        System.out.println("NOT: " + notResult);
    }
}
