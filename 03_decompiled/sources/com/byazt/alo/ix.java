package com.byazt.alo;

import android.util.ArrayMap;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 212, 13})
@RequiresApi(api = 21)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {

    @com.byazt.od.st(st = {0, 1, 212, 29})
    public static class st {
        public final byte[] ix;
        public final X509Certificate[][] st;

        public st(X509Certificate[][] x509CertificateArr, byte[] bArr) {
            this.st = x509CertificateArr;
            this.ix = bArr;
        }
    }

    private static boolean st(int i) {
        if (i == 513 || i == 514 || i == 769 || i == 1057 || i == 1059 || i == 1061) {
            return true;
        }
        switch (i) {
            case 257:
            case 258:
            case 259:
            case 260:
                return true;
            default:
                return false;
        }
    }

    public static X509Certificate[][] st(RandomAccessFile randomAccessFile, String str) throws ax, SecurityException, IOException {
        t tVar = re.st.get(str).get(1896449818);
        if (tVar != null) {
            return st(randomAccessFile, tVar, true).st;
        }
        throw new ax("findVerifiedSigner, No APK Signature Scheme v2 signature in package");
    }

    private static st st(RandomAccessFile randomAccessFile, t tVar, boolean z) throws SecurityException, IOException {
        ArrayMap arrayMap = new ArrayMap();
        ArrayList arrayList = new ArrayList();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer st2 = re.st(tVar.st);
                int i = 0;
                while (st2.hasRemaining()) {
                    i++;
                    try {
                        arrayList.add(st(re.st(st2), arrayMap, certificateFactory));
                    } catch (IOException | SecurityException | BufferUnderflowException e) {
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    }
                }
                if (i > 0) {
                    if (!arrayMap.isEmpty()) {
                        if (z) {
                            re.st(arrayMap, randomAccessFile, tVar);
                        }
                        return new st((X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]), arrayMap.containsKey(3) ? re.st((byte[]) arrayMap.get(3), randomAccessFile.length(), tVar) : null);
                    }
                    throw new SecurityException("No content digests found");
                }
                throw new SecurityException("No signers found");
            } catch (IOException e2) {
                throw new SecurityException("Failed to read list of signers", e2);
            }
        } catch (CertificateException e3) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e3);
        }
    }

    private static X509Certificate[] st(ByteBuffer byteBuffer, Map<Integer, byte[]> map, CertificateFactory certificateFactory) throws SecurityException, IOException {
        ByteBuffer st2 = re.st(byteBuffer);
        ByteBuffer st3 = re.st(byteBuffer);
        byte[] ix = re.ix(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = null;
        int i = 0;
        int i2 = -1;
        byte[] bArr2 = null;
        while (st3.hasRemaining()) {
            i++;
            try {
                ByteBuffer st4 = re.st(st3);
                if (st4.remaining() >= 8) {
                    int i3 = st4.getInt();
                    arrayList.add(Integer.valueOf(i3));
                    if (st(i3)) {
                        if (i2 != -1 && re.st(i3, i2) <= 0) {
                        }
                        bArr2 = re.ix(st4);
                        i2 = i3;
                    }
                } else {
                    throw new SecurityException("Signature record too short");
                }
            } catch (IOException e) {
                e = e;
                throw new SecurityException("Failed to parse signature record #".concat(String.valueOf(i)), e);
            } catch (BufferUnderflowException e2) {
                e = e2;
                throw new SecurityException("Failed to parse signature record #".concat(String.valueOf(i)), e);
            }
        }
        if (i2 == -1) {
            if (i == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        String l = re.l(i2);
        Pair<String, ? extends AlgorithmParameterSpec> k = re.k(i2);
        String str = (String) k.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) k.second;
        try {
            PublicKey generatePublic = KeyFactory.getInstance(l).generatePublic(new X509EncodedKeySpec(ix));
            Signature signature = Signature.getInstance(str);
            signature.initVerify(generatePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(st2);
            if (signature.verify(bArr2)) {
                st2.clear();
                ByteBuffer st5 = re.st(st2);
                ArrayList arrayList2 = new ArrayList();
                int i4 = 0;
                while (st5.hasRemaining()) {
                    i4++;
                    try {
                        ByteBuffer st6 = re.st(st5);
                        if (st6.remaining() >= 8) {
                            int i5 = st6.getInt();
                            arrayList2.add(Integer.valueOf(i5));
                            if (i5 == i2) {
                                bArr = re.ix(st6);
                            }
                        } else {
                            throw new IOException("Record too short");
                        }
                    } catch (IOException e3) {
                        e = e3;
                        throw new IOException("Failed to parse digest record #".concat(String.valueOf(i4)), e);
                    } catch (BufferUnderflowException e4) {
                        e = e4;
                        throw new IOException("Failed to parse digest record #".concat(String.valueOf(i4)), e);
                    }
                }
                if (arrayList.equals(arrayList2)) {
                    int st7 = re.st(i2);
                    byte[] put = map.put(Integer.valueOf(st7), bArr);
                    if (put != null && !MessageDigest.isEqual(put, bArr)) {
                        throw new SecurityException(re.ix(st7) + " contents digest does not match the digest specified by a preceding signer");
                    }
                    ByteBuffer st8 = re.st(st2);
                    ArrayList arrayList3 = new ArrayList();
                    int i6 = 0;
                    while (st8.hasRemaining()) {
                        i6++;
                        byte[] ix2 = re.ix(st8);
                        try {
                            arrayList3.add(new e((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(ix2)), ix2));
                        } catch (CertificateException e5) {
                            throw new SecurityException("Failed to decode certificate #".concat(String.valueOf(i6)), e5);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        if (Arrays.equals(ix, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                            st(re.st(st2));
                            return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
                        }
                        throw new SecurityException("Public key mismatch between certificate and signature record");
                    }
                    throw new SecurityException("No certificates listed");
                }
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            throw new SecurityException(str + " signature did not verify");
        } catch (InvalidAlgorithmParameterException e6) {
            e = e6;
            throw new SecurityException("Failed to verify " + str + " signature", e);
        } catch (InvalidKeyException e7) {
            e = e7;
            throw new SecurityException("Failed to verify " + str + " signature", e);
        } catch (NoSuchAlgorithmException e8) {
            e = e8;
            throw new SecurityException("Failed to verify " + str + " signature", e);
        } catch (SignatureException e9) {
            e = e9;
            throw new SecurityException("Failed to verify " + str + " signature", e);
        } catch (InvalidKeySpecException e10) {
            e = e10;
            throw new SecurityException("Failed to verify " + str + " signature", e);
        }
    }

    private static void st(ByteBuffer byteBuffer) throws SecurityException, IOException {
        while (byteBuffer.hasRemaining()) {
            ByteBuffer st2 = re.st(byteBuffer);
            if (st2.remaining() >= 4) {
                if (st2.getInt() == -1091571699) {
                    if (st2.remaining() >= 4) {
                        if (st2.getInt() == 3) {
                            throw new SecurityException("V2 signature indicates APK is signed using APK Signature Scheme v3, but none was found. Signature stripped?");
                        }
                    } else {
                        throw new IOException("V2 Signature Scheme Stripping Protection Attribute  value too small. Expected 4 bytes, but found " + st2.remaining());
                    }
                }
            } else {
                throw new IOException("Remaining buffer too short to contain additional attribute ID. Remaining: " + st2.remaining());
            }
        }
    }
}
