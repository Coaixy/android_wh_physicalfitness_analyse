package com.hihonor.secure.android.common.encrypt.hash;

import android.text.TextUtils;
import androidx.datastore.preferences.protobuf.RopeByteString;
import com.hihonor.secure.android.common.encrypt.utils.HexUtil;
import com.hihonor.secure.android.common.encrypt.utils.a;
import com.hihonor.secure.android.common.encrypt.utils.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class FileSHA256 {
    private static final String TAG = "FileSHA256";
    private static final String i = "";
    private static final int p = 8192;
    private static final String q = "SHA-256";
    private static final String[] r = {"SHA-256", MessageDigestAlgorithms.SHA_384, MessageDigestAlgorithms.SHA_512};

    private static boolean a(File file) {
        return file != null && file.exists() && file.length() > 0;
    }

    private static boolean d(String str) {
        for (String str2 : r) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static String fileSHA256Encrypt(File file) {
        return fileSHAEncrypt(file, "SHA-256");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String fileSHAEncrypt(File file, String str) {
        FileInputStream fileInputStream;
        MessageDigest messageDigest;
        if (TextUtils.isEmpty(str) || !d(str)) {
            b.f(TAG, "algorithm is empty or not safe");
            return "";
        }
        if (!a(file)) {
            b.f(TAG, "file is not valid");
            return "";
        }
        RopeByteString.RopeInputStream ropeInputStream = 0;
        r0 = null;
        r0 = null;
        String str2 = null;
        try {
            try {
                messageDigest = MessageDigest.getInstance(str);
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th) {
                th = th;
                ropeInputStream = "";
                a.a((InputStream) ropeInputStream);
                throw th;
            }
        } catch (IOException e) {
            e = e;
            fileInputStream = null;
        } catch (NoSuchAlgorithmException e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            a.a((InputStream) ropeInputStream);
            throw th;
        }
        try {
            byte[] bArr = new byte[8192];
            boolean z = false;
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    break;
                }
                messageDigest.update(bArr, 0, read);
                z = true;
            }
            if (z) {
                str2 = HexUtil.byteArray2HexStr(messageDigest.digest());
            }
        } catch (IOException e3) {
            e = e3;
            b.f(TAG, "IOException" + e.getMessage());
            a.a((InputStream) fileInputStream);
            return str2;
        } catch (NoSuchAlgorithmException e4) {
            e = e4;
            b.f(TAG, "NoSuchAlgorithmException" + e.getMessage());
            a.a((InputStream) fileInputStream);
            return str2;
        }
        a.a((InputStream) fileInputStream);
        return str2;
    }

    public static String inputStreamSHA256Encrypt(InputStream inputStream) {
        return inputStream == null ? "" : inputStreamSHAEncrypt(inputStream, "SHA-256");
    }

    public static String inputStreamSHAEncrypt(InputStream inputStream, String str) {
        if (inputStream == null) {
            return "";
        }
        byte[] bArr = new byte[8192];
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str);
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read < 0) {
                        String byteArray2HexStr = HexUtil.byteArray2HexStr(messageDigest.digest());
                        a.a(inputStream);
                        return byteArray2HexStr;
                    }
                    if (read > 0) {
                        messageDigest.update(bArr, 0, read);
                    }
                }
            } catch (IOException | NoSuchAlgorithmException unused) {
                b.f(TAG, "inputstraem exception");
                a.a(inputStream);
                return "";
            }
        } catch (Throwable th) {
            a.a(inputStream);
            throw th;
        }
    }

    public static boolean validateFileSHA(File file, String str, String str2) {
        if (!TextUtils.isEmpty(str) && d(str2)) {
            return str.equals(fileSHAEncrypt(file, str2));
        }
        b.f(TAG, "hash value is null || algorithm is illegal");
        return false;
    }

    public static boolean validateFileSHA256(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals(fileSHA256Encrypt(file));
    }

    public static boolean validateInputStreamSHA(InputStream inputStream, String str, String str2) {
        if (!TextUtils.isEmpty(str) && d(str2)) {
            return str.equals(inputStreamSHAEncrypt(inputStream, str2));
        }
        b.f(TAG, "hash value is null || algorithm is illegal");
        return false;
    }

    public static boolean validateInputStreamSHA256(InputStream inputStream, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals(inputStreamSHA256Encrypt(inputStream));
    }
}
