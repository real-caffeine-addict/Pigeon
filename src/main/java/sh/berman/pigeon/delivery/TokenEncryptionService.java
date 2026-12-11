package sh.berman.pigeon.delivery;

import org.springframework.stereotype.Service;
import sh.berman.pigeon.security.EncryptionService;

@Service
public class TokenEncryptionService implements EncryptionService {
    @Override
    public String encrypt(String plainText) {
        return "";
    }

    @Override
    public String decrypt(String cipherText) {
        return "";
    }
}
