package com.byazt.alo;

import android.content.pm.Signature;
import androidx.annotation.RequiresApi;
import com.byazt.alo.l;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;

@com.byazt.od.st(st = {0, 1, 212, 44})
@RequiresApi(api = 21)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static ek st(String str, int i) throws iy {
        int[] iArr;
        if (i > 3) {
            throw new iy(4, "No signature found in package of version " + i + " or newer for package " + str);
        }
        RandomAccessFile randomAccessFile = null;
        Signature[] signatureArr = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(str, com.kuaishou.weapon.p0.t.k);
                try {
                    try {
                        re.st(str, randomAccessFile2, -262969152, 1896449818);
                        try {
                            l.C0106l st = l.st(randomAccessFile2, str);
                            Signature[] st2 = st(new Certificate[][]{st.st});
                            l.ix ixVar = st.ix;
                            if (ixVar != null) {
                                int size = ixVar.st.size();
                                Signature[] signatureArr2 = new Signature[size];
                                iArr = new int[st.ix.ix.size()];
                                for (int i2 = 0; i2 < size; i2++) {
                                    signatureArr2[i2] = new Signature(st.ix.st.get(i2).getEncoded());
                                    iArr[i2] = st.ix.ix.get(i2).intValue();
                                }
                                signatureArr = signatureArr2;
                            } else {
                                iArr = null;
                            }
                            ek ekVar = new ek(st2, 3, signatureArr, iArr);
                            try {
                                randomAccessFile2.close();
                            } catch (Exception unused) {
                            }
                            return ekVar;
                        } catch (ax e) {
                            if (i >= 3) {
                                throw new iy(4, "No APK Signature Scheme v3 signature in package ".concat(String.valueOf(str)), e);
                            }
                            if (i > 2) {
                                throw new iy(4, "No signature found in package of version " + i + " or newer for package " + str);
                            }
                            try {
                                ek ekVar2 = new ek(st(ix.st(randomAccessFile2, str)), 2);
                                try {
                                    randomAccessFile2.close();
                                } catch (Exception unused2) {
                                }
                                return ekVar2;
                            } catch (ax e2) {
                                if (i >= 2) {
                                    throw new iy(4, "No APK Signature Scheme v2 signature in package ".concat(String.valueOf(str)), e2);
                                }
                                if (i <= 1) {
                                    ek st3 = st.st(str, true);
                                    try {
                                        randomAccessFile2.close();
                                    } catch (Exception unused3) {
                                    }
                                    return st3;
                                }
                                throw new iy(4, "No signature found in package of version " + i + " or newer for package " + str);
                            } catch (Exception e3) {
                                throw new iy(4, "Failed to collect certificates from " + str + " using APK Signature Scheme v2", e3);
                            }
                        } catch (Exception e4) {
                            throw new iy(4, "Failed to collect certificates from " + str + " using APK Signature Scheme v3", e4);
                        }
                    } catch (Exception e5) {
                        throw new iy(4, "Failed to collect certificates from " + str + " when findSignatureInfo at once", e5);
                    }
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused4) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception unused5) {
            throw new iy(6, "failed to read apk file, minSignatureSchemeVersion : " + i + ", apkPath : " + str);
        }
    }

    public static Signature[] st(Certificate[][] certificateArr) throws CertificateEncodingException {
        Signature[] signatureArr = new Signature[certificateArr.length];
        for (int i = 0; i < certificateArr.length; i++) {
            if (com.byazt.qi.lg.k()) {
                Constructor st = com.byazt.pi.st.st((Class<?>) Signature.class, (Class<?>[]) new Class[]{Certificate[].class});
                if (st != null) {
                    st.setAccessible(true);
                }
                if (st != null && st.isAccessible()) {
                    try {
                        signatureArr[i] = (Signature) st.newInstance(certificateArr[i]);
                    } catch (IllegalAccessException e) {
                        com.byazt.ip.re.st(e);
                    } catch (InstantiationException e2) {
                        com.byazt.ip.re.st(e2);
                    } catch (InvocationTargetException e3) {
                        com.byazt.ip.re.st(e3);
                    }
                }
            } else {
                signatureArr[i] = new Signature(certificateArr[i][0].getEncoded());
            }
        }
        return signatureArr;
    }
}
