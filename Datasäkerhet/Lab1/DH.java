import java.math.BigInteger;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.KeyAgreement;
import javax.crypto.interfaces.DHPublicKey;

import org.junit.Test;

public class DH {

    @Test
    public void testDHAgreement() throws Exception {
        for (int i = 0; i < 100; i++){
            //Generate DH keys using JCE API
            KeyPairGenerator keyGen = KeyPairGenerator.getInstance("DH");
            keyGen.initialize(1024);
            KeyPair keyPair1 = keyGen.generateKeyPair();
            KeyPair keyPair2 = keyGen.generateKeyPair();
            
            //Retrieve parameters p and g from one of the keys
            DHPublicKey pubKey1 = (DHPublicKey) keyPair1.getPublic();
            DHParameterSpec dhParams = pubKey1.getParams();
            BigInteger p = dhParams.getP();
            BigInteger g = dhParams.getG();

            //Retrieve private keys as BigInteger
            BigInteger priv1 = ((javax.crypto.interfaces.DHPrivateKey) keyPair1.getPrivate()).getX();
            BigInteger priv2 = ((javax.crypto.interfaces.DHPrivateKey) keyPair2.getPrivate()).getX();

            //Compute the shared secret using BigInteger
            BigInteger public1 = g.modPow(priv1, p);
            BigInteger public2 = g.modPow(priv2, p);
            BigInteger bigIntSecret1 = public2.modPow(priv1, p);
            BigInteger bigIntSecret2 = public1.modPow(priv2, p);

            //Compute the shared secret using JCE API
            KeyAgreement keyAgree1 = KeyAgreement.getInstance("DH");
            keyAgree1.init(keyPair1.getPrivate());
            keyAgree1.doPhase(keyPair2.getPublic(), true);
            byte[] jceSecret1 = keyAgree1.generateSecret();

            KeyAgreement keyAgree2 = KeyAgreement.getInstance("DH");
            keyAgree2.init(keyPair2.getPrivate());
            keyAgree2.doPhase(keyPair1.getPublic(), true);
            byte[] jceSecret2 = keyAgree2.generateSecret();

            //Convert shared secrets to BigInteger for comparison
            BigInteger jceSecret1BigInt = new BigInteger(1, jceSecret1);
            BigInteger jceSecret2BigInt = new BigInteger(1, jceSecret2);

            //Assert that all methods produce the same result
            assert (bigIntSecret1.equals(bigIntSecret2)): "BigInteger DH shared secrets do not match";
            assert (jceSecret1BigInt.equals(jceSecret2BigInt)): "JCE DH shared secrets do not match";
            assert (bigIntSecret1.equals(jceSecret1BigInt)): "BigInteger and JCE shared secrets do not match";
        }
    }
}