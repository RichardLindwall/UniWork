import java.math.BigInteger;

public class AoC {
    private static final BigInteger MODULO = BigInteger.valueOf(20201227);
    private static final BigInteger SUBJECT_NR = BigInteger.valueOf(7);

    public static void main(String[] args) {
        BigInteger cardPublicKey = BigInteger.valueOf(9789649);
        BigInteger doorPublicKey = BigInteger.valueOf(3647239);
        //Find loop sizes (private keys) using brute force
        int cardLoopSize = findLoopSize(cardPublicKey);
        System.out.println("i for first number: " + cardLoopSize);
        int doorLoopSize = findLoopSize(doorPublicKey);
        System.out.println("i for second number: " + doorLoopSize);
        //Perform second step of transformation
        System.out.println("encryption key: " + transform(cardPublicKey, doorLoopSize));
        System.out.println("encryption key: " + transform(doorPublicKey, cardLoopSize));
    }

    //Function to brute force the private key
    private static int findLoopSize(BigInteger target) {
        BigInteger value = BigInteger.ONE;
        int loopSize = 0;
        while (!value.equals(target)) {
            value = value.multiply(SUBJECT_NR).mod(MODULO);
            loopSize++;
        }
        return loopSize;
    }

    //Function to use modPow
    private static BigInteger transform(BigInteger subject, int loopSize) {
        return subject.modPow(BigInteger.valueOf(loopSize), MODULO);
    }
}
