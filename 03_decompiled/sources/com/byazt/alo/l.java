package com.byazt.alo;

import android.util.ArrayMap;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import com.tencent.smtt.sdk.TbsListener;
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
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 212, 18})
@RequiresApi(api = 21)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {

    @com.byazt.od.st(st = {0, 1, 212, 877})
    public static class ix {
        public final List<Integer> ix;
        public final List<X509Certificate> st;

        public ix(List<X509Certificate> list, List<Integer> list2) {
            this.st = list;
            this.ix = list2;
        }
    }

    @com.byazt.od.st(st = {0, 1, 212, 117})
    /* renamed from: com.byazt.alo.l$l, reason: collision with other inner class name */
    public static class C0106l {
        public final ix ix;
        public byte[] l;
        public final X509Certificate[] st;

        public C0106l(X509Certificate[] x509CertificateArr, ix ixVar) {
            this.st = x509CertificateArr;
            this.ix = ixVar;
        }
    }

    @com.byazt.od.st(st = {0, 1, 212, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st extends Exception {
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

    public static C0106l st(RandomAccessFile randomAccessFile, String str) throws IOException, ax {
        t tVar = re.st.get(str).get(-262969152);
        if (tVar != null) {
            return st(randomAccessFile, tVar, true);
        }
        throw new ax("findVerifiedSigner, No APK Signature Scheme v3 signature in package");
    }

    private static C0106l st(RandomAccessFile randomAccessFile, t tVar, boolean z) throws SecurityException, IOException {
        ArrayMap arrayMap = new ArrayMap();
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            try {
                ByteBuffer st2 = re.st(tVar.st);
                int i = 0;
                C0106l c0106l = null;
                while (st2.hasRemaining()) {
                    try {
                        c0106l = st(re.st(st2), arrayMap, certificateFactory);
                        i++;
                    } catch (st unused) {
                    } catch (IOException e) {
                        e = e;
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    } catch (SecurityException e2) {
                        e = e2;
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    } catch (BufferUnderflowException e3) {
                        e = e3;
                        throw new SecurityException("Failed to parse/verify signer #" + i + " block", e);
                    }
                }
                if (i <= 0 || c0106l == null) {
                    throw new SecurityException("No signers found");
                }
                if (i == 1) {
                    if (!arrayMap.isEmpty()) {
                        if (z) {
                            re.st(arrayMap, randomAccessFile, tVar);
                        }
                        if (arrayMap.containsKey(3)) {
                            c0106l.l = re.st((byte[]) arrayMap.get(3), randomAccessFile.length(), tVar);
                        }
                        return c0106l;
                    }
                    throw new SecurityException("No content digests found");
                }
                throw new SecurityException("APK Signature Scheme V3 only supports one signer: multiple signers found.");
            } catch (IOException e4) {
                throw new SecurityException("Failed to read list of signers", e4);
            }
        } catch (CertificateException e5) {
            throw new RuntimeException("Failed to obtain X.509 CertificateFactory", e5);
        }
    }

    private static C0106l st(ByteBuffer byteBuffer, Map<Integer, byte[]> map, CertificateFactory certificateFactory) throws SecurityException, IOException, st {
        ByteBuffer st2 = re.st(byteBuffer);
        int i = byteBuffer.getInt();
        int i2 = byteBuffer.getInt();
        ByteBuffer st3 = re.st(byteBuffer);
        byte[] ix2 = re.ix(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = null;
        int i3 = 0;
        int i4 = -1;
        byte[] bArr2 = null;
        while (st3.hasRemaining()) {
            i3++;
            try {
                ByteBuffer st4 = re.st(st3);
                if (st4.remaining() >= 8) {
                    int i5 = st4.getInt();
                    arrayList.add(Integer.valueOf(i5));
                    if (st(i5)) {
                        if (i4 != -1 && re.st(i5, i4) <= 0) {
                        }
                        bArr2 = re.ix(st4);
                        i4 = i5;
                    }
                } else {
                    throw new SecurityException("Signature record too short");
                }
            } catch (IOException e) {
                e = e;
                throw new SecurityException("Failed to parse signature record #".concat(String.valueOf(i3)), e);
            } catch (BufferUnderflowException e2) {
                e = e2;
                throw new SecurityException("Failed to parse signature record #".concat(String.valueOf(i3)), e);
            }
        }
        if (i4 == -1) {
            if (i3 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        String l = re.l(i4);
        Pair<String, ? extends AlgorithmParameterSpec> k = re.k(i4);
        String str = (String) k.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) k.second;
        try {
            PublicKey generatePublic = KeyFactory.getInstance(l).generatePublic(new X509EncodedKeySpec(ix2));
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
                int i6 = 0;
                while (st5.hasRemaining()) {
                    i6++;
                    try {
                        ByteBuffer st6 = re.st(st5);
                        if (st6.remaining() >= 8) {
                            int i7 = st6.getInt();
                            arrayList2.add(Integer.valueOf(i7));
                            if (i7 == i4) {
                                bArr = re.ix(st6);
                            }
                        } else {
                            throw new IOException("Record too short");
                        }
                    } catch (IOException e3) {
                        e = e3;
                        throw new IOException("Failed to parse digest record #".concat(String.valueOf(i6)), e);
                    } catch (BufferUnderflowException e4) {
                        e = e4;
                        throw new IOException("Failed to parse digest record #".concat(String.valueOf(i6)), e);
                    }
                }
                if (arrayList.equals(arrayList2)) {
                    int st7 = re.st(i4);
                    byte[] put = map.put(Integer.valueOf(st7), bArr);
                    if (put != null && !MessageDigest.isEqual(put, bArr)) {
                        throw new SecurityException(re.ix(st7) + " contents digest does not match the digest specified by a preceding signer");
                    }
                    ByteBuffer st8 = re.st(st2);
                    ArrayList arrayList3 = new ArrayList();
                    int i8 = 0;
                    while (st8.hasRemaining()) {
                        i8++;
                        byte[] ix3 = re.ix(st8);
                        try {
                            arrayList3.add(new e((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(ix3)), ix3));
                        } catch (CertificateException e5) {
                            throw new SecurityException("Failed to decode certificate #".concat(String.valueOf(i8)), e5);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        if (Arrays.equals(ix2, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                            if (st2.getInt() == i) {
                                if (st2.getInt() == i2) {
                                    return st(re.st(st2), arrayList3, certificateFactory);
                                }
                                throw new SecurityException("maxSdkVersion mismatch between signed and unsigned in v3 signer block.");
                            }
                            throw new SecurityException("minSdkVersion mismatch between signed and unsigned in v3 signer block.");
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

    private static C0106l st(ByteBuffer byteBuffer, List<X509Certificate> list, CertificateFactory certificateFactory) throws IOException {
        X509Certificate[] x509CertificateArr = (X509Certificate[]) list.toArray(new X509Certificate[list.size()]);
        ix ixVar = null;
        while (byteBuffer.hasRemaining()) {
            ByteBuffer st2 = re.st(byteBuffer);
            if (st2.remaining() >= 4) {
                if (st2.getInt() == 1000370060) {
                    if (ixVar == null) {
                        ixVar = st(st2, certificateFactory);
                        try {
                            if (ixVar.st.size() > 0) {
                                if (!Arrays.equals(ixVar.st.get(r1.size() - 1).getEncoded(), x509CertificateArr[0].getEncoded())) {
                                    throw new SecurityException("Terminal certificate in Proof-of-rotation record does not match APK signing certificate");
                                }
                            } else {
                                continue;
                            }
                        } catch (CertificateEncodingException e) {
                            throw new SecurityException("Failed to encode certificate when comparing Proof-of-rotation record and signing certificate", e);
                        }
                    } else {
                        throw new SecurityException("Encountered multiple Proof-of-rotation records when verifying APK Signature Scheme v3 signature");
                    }
                }
            } else {
                throw new IOException("Remaining buffer too short to contain additional attribute ID. Remaining: " + st2.remaining());
            }
        }
        return new C0106l(x509CertificateArr, ixVar);
    }

    private static ix st(ByteBuffer byteBuffer, CertificateFactory certificateFactory) throws SecurityException, IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        try {
            byteBuffer.getInt();
            HashSet hashSet = new HashSet();
            int i2 = -1;
            e eVar = null;
            while (byteBuffer.hasRemaining()) {
                i++;
                ByteBuffer st2 = re.st(byteBuffer);
                ByteBuffer st3 = re.st(st2);
                int i3 = st2.getInt();
                int i4 = st2.getInt();
                byte[] ix2 = re.ix(st2);
                if (eVar != null) {
                    Pair<String, ? extends AlgorithmParameterSpec> k = re.k(i2);
                    PublicKey publicKey = eVar.getPublicKey();
                    Signature signature = Signature.getInstance((String) k.first);
                    signature.initVerify(publicKey);
                    Object obj = k.second;
                    if (obj != null) {
                        signature.setParameter((AlgorithmParameterSpec) obj);
                    }
                    signature.update(st3);
                    if (!signature.verify(ix2)) {
                        throw new SecurityException("Unable to verify signature of certificate #" + i + " using " + ((String) k.first) + " when verifying Proof-of-rotation record");
                    }
                }
                st3.rewind();
                byte[] ix3 = re.ix(st3);
                int i5 = st3.getInt();
                if (eVar != null && i2 != i5) {
                    throw new SecurityException("Signing algorithm ID mismatch for certificate #" + i + " when verifying Proof-of-rotation record");
                }
                eVar = new e((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(ix3)), ix3);
                if (!hashSet.contains(eVar)) {
                    hashSet.add(eVar);
                    arrayList.add(eVar);
                    arrayList2.add(Integer.valueOf(i3));
                    i2 = i4;
                } else {
                    throw new SecurityException("Encountered duplicate entries in Proof-of-rotation record at certificate #" + i + ".  All signing certificates should be unique");
                }
            }
            return new ix(arrayList, arrayList2);
        } catch (IOException e) {
            e = e;
            throw new IOException("Failed to parse Proof-of-rotation record", e);
        } catch (BufferUnderflowException e2) {
            e = e2;
            throw new IOException("Failed to parse Proof-of-rotation record", e);
        } catch (InvalidAlgorithmParameterException e3) {
            e = e3;
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (InvalidKeyException e4) {
            e = e4;
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (NoSuchAlgorithmException e5) {
            e = e5;
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (SignatureException e6) {
            e = e6;
            throw new SecurityException("Failed to verify signature over signed data for certificate #0 when verifying Proof-of-rotation record", e);
        } catch (CertificateException e7) {
            throw new SecurityException("Failed to decode certificate #0 when verifying Proof-of-rotation record", e7);
        }
    }
}
