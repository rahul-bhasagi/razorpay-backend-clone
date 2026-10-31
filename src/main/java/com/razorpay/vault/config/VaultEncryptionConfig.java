package com.razorpay.vault.config;

import java.util.Base64;

import javax.crypto.spec.SecretKeySpec;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.encrypt.AesBytesEncryptor;
import org.springframework.security.crypto.encrypt.AesBytesEncryptor.CipherAlgorithm;
import org.springframework.security.crypto.encrypt.BytesEncryptor;
import org.springframework.security.crypto.keygen.KeyGenerators;

@Configuration
public class VaultEncryptionConfig {
	
	private String masterKey = "dgjjjjjjgftfgjdfjgjhfhf46567895656";
	
	public static BytesEncryptor panEncrypter(byte[] dek) {
        SecretKeySpec decKey = new SecretKeySpec(dek, "AES");
        return new AesBytesEncryptor(decKey, KeyGenerators.secureRandom(12),
                CipherAlgorithm.GCM);
    }
	
	@Bean
	public BytesEncryptor dekEncrypter() {
		byte[] masterKeyBytes = Base64.getDecoder().decode(masterKey);
		SecretKeySpec masterDecKey = new SecretKeySpec(masterKeyBytes, "AES");
		return new AesBytesEncryptor(masterDecKey, KeyGenerators.secureRandom(12), 
				AesBytesEncryptor.CipherAlgorithm.GCM);
	}
		
}
