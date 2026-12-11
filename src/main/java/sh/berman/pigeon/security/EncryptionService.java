package sh.berman.pigeon.security;

public interface EncryptionService {
    String encrypt (String plainText);
    String decrypt (String cipherText);
}
