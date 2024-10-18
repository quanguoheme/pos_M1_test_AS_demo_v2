package com.dspread.demoui.utils;
import com.dspread.xpos.Util;

//import org.bouncycastle.jce.provider.BouncyCastleProvider;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class DES {
	/**
	 * 加密函数 　　
	 * @param data 加密数据 　　
	 * @param key  密钥 　　
	 * @return 返回加密后的数据 　
	 */
	public static byte[] encrypt(byte[] key, byte[] data) {

		try {

			// DES算法要求有一个可信任的随机数源

			SecureRandom sr = new SecureRandom();

			// 从原始密钥数据创建DESKeySpec对象

			DESKeySpec dks = new DESKeySpec(key);

			// 创建一个密匙工厂，然后用它把DESKeySpec转换成

			// 一个SecretKey对象

			SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");

			SecretKey secretKey = keyFactory.generateSecret(dks);

			// using DES in ECB mode

			Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");

			// 用密匙初始化Cipher对象

			cipher.init(Cipher.ENCRYPT_MODE, secretKey, sr);

			// 执行加密操作

			byte encryptedData[] = cipher.doFinal(data);

			return encryptedData;

		} catch (Exception e) {

			System.err.println("DES算法，加密数据出错!");

			e.printStackTrace();

		}

		return null;

	}

	/**
	 * 解密函数 　　 　　
	 * @param data 解密数据 　　
	 * @param key 密钥 　　
	 * @return	返回解密后的数据 
	 */

	public static byte[] decrypt(byte[] key, byte[] data) {

		try {

			// DES算法要求有一个可信任的随机数源

			SecureRandom sr = new SecureRandom();

			// byte rawKeyData[] = /* 用某种方法获取原始密匙数据 */;

			// 从原始密匙数据创建一个DESKeySpec对象

			DESKeySpec dks = new DESKeySpec(key);

			// 创建一个密匙工厂，然后用它把DESKeySpec对象转换成

			// 一个SecretKey对象

			SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");

			SecretKey secretKey = keyFactory.generateSecret(dks);

			// using DES in ECB mode

			Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");

			// 用密匙初始化Cipher对象

			cipher.init(Cipher.DECRYPT_MODE, secretKey, sr);

			// 正式执行解密操作

			byte decryptedData[] = cipher.doFinal(data);

			return decryptedData;

		} catch (Exception e) {

			System.err.println("DES算法，解密出错。");

			e.printStackTrace();

		}

		return null;

	}
	
	// 3DES加密
	public static byte[] TriDesEncryption(byte[] byteKey, byte[] dec) {

		try {
			byte[] en_key = new byte[24];
			if (byteKey.length == 16) {
				System.arraycopy(byteKey, 0, en_key, 0, 16);
				System.arraycopy(byteKey, 0, en_key, 16, 8);
			} else if (byteKey.length == 8) {
				System.arraycopy(byteKey, 0, en_key, 0, 8);
				System.arraycopy(byteKey, 0, en_key, 8, 8);
				System.arraycopy(byteKey, 0, en_key, 16, 8);
			} else {
				en_key = byteKey;
			}
			SecretKeySpec key = new SecretKeySpec(en_key, "DESede");

			Cipher ecipher = Cipher.getInstance("DESede/ECB/NoPadding");
			ecipher.init(Cipher.ENCRYPT_MODE, key);

			// Encrypt
			byte[] en_b = ecipher.doFinal(dec);

			// String en_txt = parseByte2HexStr(en_b);
			// String en_txt =byte2hex(en_b);
			return en_b;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	// 3DES解密 CBC
	public static byte[] TriDesDecryptionCBC(byte[] byteKey, byte[] dec) {
		byte[] en_key = new byte[24];
		if (byteKey.length == 16) {
			System.arraycopy(byteKey, 0, en_key, 0, 16);
			System.arraycopy(byteKey, 0, en_key, 16, 8);
		} else if (byteKey.length == 8) {
			System.arraycopy(byteKey, 0, en_key, 0, 8);
			System.arraycopy(byteKey, 0, en_key, 8, 8);
			System.arraycopy(byteKey, 0, en_key, 16, 8);
		} else {
			en_key = byteKey;
		}

		try {
			Key deskey = null;
			byte[] keyiv=new byte[8];
	        DESedeKeySpec spec = new DESedeKeySpec(en_key);
	        SecretKeyFactory keyfactory = SecretKeyFactory.getInstance("desede");
	        deskey = keyfactory.generateSecret(spec);

	        Cipher cipher = Cipher.getInstance("desede" + "/CBC/NoPadding");
	        IvParameterSpec ips = new IvParameterSpec(keyiv);

	        cipher.init(Cipher.DECRYPT_MODE, deskey, ips);

			byte[] de_b = cipher.doFinal(dec);

			return de_b;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static void main(String[] args) {
		String s = Util.byteArray2Hex(TriDesDecryptionCBC2(Util.HexStringToByteArray("a10e7f02e0e9eafe7cc4c16ef1f2236d1f2c518cb0b5dc1f"),Util.HexStringToByteArray("5816df38aec7c0e569c011db7212278a767c8934770c7e994e9508e256b693973fbb4b47a78a9f6b1ab2d326cc2a76a53e3731b8a8128b1de4bedcca51e0e740c1a474c21c8cf4a4726f4fbe0dc5ce41c4db7a2cdbb2ef7b2c0f61b50e34a1a327a5069eb23524db0d8119c4c407b90277b806288ecac2826af8af6d092b29e90c03554986f38345b6bb247bc1498c2185661bde318adecaf199e798d70a058305f686ecc3a267d28eed6052483401eb5b5b84f897caea7968b8eeab23f465ce3f1e7f7f7e402d1aa681d76d34cf9ec0b6bbbe9a513b8c42e5ea5319e218ac996f87767966dbd8f8")));
		System.out.println("s = "+s);

	}

	// 3DES解密 CBC
	public static byte[] TriDesDecryptionCBC2(byte[] byteKey, byte[] dec) {
		byte[] en_key = new byte[24];
		if (byteKey.length == 16) {
			System.arraycopy(byteKey, 0, en_key, 0, 16);
			System.arraycopy(byteKey, 0, en_key, 16, 8);
		} else if (byteKey.length == 8) {
			System.arraycopy(byteKey, 0, en_key, 0, 8);
			System.arraycopy(byteKey, 0, en_key, 8, 8);
			System.arraycopy(byteKey, 0, en_key, 16, 8);
		} else {
			en_key = byteKey;
		}

		try {
			Key deskey = null;
			byte[] keyiv=Util.HexStringToByteArray("c8fa8f2094e10311");
			DESedeKeySpec spec = new DESedeKeySpec(en_key);
			SecretKeyFactory keyfactory = SecretKeyFactory.getInstance("desede");
			deskey = keyfactory.generateSecret(spec);

			Cipher cipher = Cipher.getInstance("desede" + "/CBC/NoPadding");
			IvParameterSpec ips = new IvParameterSpec(keyiv);

			cipher.init(Cipher.DECRYPT_MODE, deskey, ips);

			byte[] de_b = cipher.doFinal(dec);

			return de_b;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}



	// 3DES解密
	public static byte[] TriDesDecryption(byte[] byteKey, byte[] dec) {
		// private String TriDesDecryption(String dnc_key, byte[] dec){
		// byte[] byteKey = parseHexStr2Byte(dnc_key);
		byte[] en_key = new byte[24];
		if (byteKey.length == 16) {
			System.arraycopy(byteKey, 0, en_key, 0, 16);
			System.arraycopy(byteKey, 0, en_key, 16, 8);
		} else if (byteKey.length == 8) {
			System.arraycopy(byteKey, 0, en_key, 0, 8);
			System.arraycopy(byteKey, 0, en_key, 8, 8);
			System.arraycopy(byteKey, 0, en_key, 16, 8);
		} else {
			en_key = byteKey;
		}
		SecretKey key = null;

		try {
			key = new SecretKeySpec(en_key, "DESede");
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}

		try {
			Cipher dcipher = Cipher.getInstance("DESede/ECB/NoPadding");
			dcipher.init(Cipher.DECRYPT_MODE, key);

			// byte[] dec = parseHexStr2Byte(en_data);

			// Decrypt
			byte[] de_b = dcipher.doFinal(dec);

			// String de_txt = parseByte2HexStr(removePadding(de_b));
			return de_b;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

//	public static byte[] tdesECBEncypt(byte[] keyBytes, byte[] input) throws NoSuchAlgorithmException, NoSuchProviderException, NoSuchPaddingException, InvalidKeyException, ShortBufferException, IllegalBlockSizeException, BadPaddingException, InvalidAlgorithmParameterException {
//		SecretKeySpec key = new SecretKeySpec(keyBytes, "DES");
//		Cipher cipher = Cipher.getInstance("DESede/ECB/NoPadding", new BouncyCastleProvider());
//		cipher.init(1, key);
//		byte[] cipherText = new byte[cipher.getOutputSize(input.length)];
//		int ctLength = cipher.update(input, 0, input.length, cipherText, 0);
//		ctLength += cipher.doFinal(cipherText, ctLength);
//		return cipherText;
//	}
//
//	public static byte[] tdesECBDecrypt(byte[] keyBytes, byte[] input) throws NoSuchAlgorithmException, NoSuchProviderException, NoSuchPaddingException, InvalidKeyException, ShortBufferException, IllegalBlockSizeException, BadPaddingException, InvalidAlgorithmParameterException {
//		SecretKeySpec key = new SecretKeySpec(keyBytes, "DES");
//		Cipher cipher = Cipher.getInstance("DESede/ECB/NoPadding", new BouncyCastleProvider());
//		cipher.init(2, key);
//		byte[] plainText = new byte[cipher.getOutputSize(input.length)];
//		int ptLength = cipher.update(input, 0, input.length, plainText, 0);
//		ptLength += cipher.doFinal(plainText, ptLength);
//		return plainText;
//	}
	
}
