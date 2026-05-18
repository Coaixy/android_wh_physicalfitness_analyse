package com.getui.gtc.a.a;

import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public f f4624a;
    private HttpURLConnection b;
    private boolean c = false;
    private SecretKeySpec d;

    public b(f fVar) {
        this.f4624a = fVar;
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        this.d = new SecretKeySpec(bArr, "AES/CFB/NoPadding");
    }

    private void a() {
        HttpURLConnection httpURLConnection = this.b;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
                this.b = null;
            } catch (Throwable th) {
                com.getui.gtc.i.c.a.c(th);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01a2 A[Catch: all -> 0x01a6, TryCatch #2 {all -> 0x01a6, blocks: (B:71:0x019e, B:73:0x01a2, B:74:0x01a8), top: B:70:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @android.annotation.TargetApi(21)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private byte[] b(java.util.Map<java.lang.String, java.util.List<java.lang.String>> r10) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.a.a.b.b(java.util.Map):byte[]");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Process.setThreadPriority(10);
            if (this.c) {
                return;
            }
            this.c = false;
            f fVar = this.f4624a;
            if (fVar == null || TextUtils.isEmpty(fVar.f4627a)) {
                return;
            }
            HashMap hashMap = new HashMap();
            byte[] b = this.f4624a.b == null ? b(hashMap) : a(hashMap);
            if (b != null) {
                this.f4624a.a(hashMap, b);
            }
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ae, code lost:
    
        throw new java.lang.SecurityException("sdk config response error, error code is ".concat(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private byte[] a(java.net.HttpURLConnection r6, byte[] r7) {
        /*
            r5 = this;
            com.getui.gtc.a.a.f r0 = r5.f4624a     // Catch: java.lang.Throwable -> L13
            boolean r1 = r0.d     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto L17
            boolean r6 = r0.g     // Catch: java.lang.Throwable -> L13
            if (r6 == 0) goto L16
            byte[] r6 = com.getui.gtc.a.a.c.a(r7)     // Catch: java.lang.Throwable -> L13
            byte[] r7 = com.getui.gtc.a.a.p.b(r6)     // Catch: java.lang.Throwable -> L13
            goto L16
        L13:
            r6 = move-exception
            goto Lb8
        L16:
            return r7
        L17:
            java.lang.String r0 = "GT_ERR"
            java.lang.String r0 = r6.getHeaderField(r0)     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto La0
            java.lang.String r1 = "0"
            boolean r1 = r1.equals(r0)     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto L28
            goto La0
        L28:
            java.lang.String r0 = "GT_T"
            java.lang.String r0 = r6.getHeaderField(r0)     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L97
            byte[] r0 = r0.getBytes()     // Catch: java.lang.Throwable -> L13
            java.lang.String r1 = "MD5"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch: java.lang.Throwable -> L13
            r1.update(r0)     // Catch: java.lang.Throwable -> L13
            javax.crypto.spec.IvParameterSpec r2 = new javax.crypto.spec.IvParameterSpec     // Catch: java.lang.Throwable -> L13
            byte[] r1 = r1.digest()     // Catch: java.lang.Throwable -> L13
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L13
            java.lang.String r1 = "GT_C_S"
            java.lang.String r6 = r6.getHeaderField(r1)     // Catch: java.lang.Throwable -> L13
            if (r6 == 0) goto L8e
            r1 = 2
            byte[] r6 = android.util.Base64.decode(r6, r1)     // Catch: java.lang.Throwable -> L13
            java.lang.String r3 = "AES/CFB/NoPadding"
            javax.crypto.Cipher r3 = javax.crypto.Cipher.getInstance(r3)     // Catch: java.lang.Throwable -> L13
            javax.crypto.spec.SecretKeySpec r4 = r5.d     // Catch: java.lang.Throwable -> L13
            r3.init(r1, r4, r2)     // Catch: java.lang.Throwable -> L13
            byte[] r7 = r3.doFinal(r7)     // Catch: java.lang.Throwable -> L13
            int r1 = r7.length     // Catch: java.lang.Throwable -> L13
            int r2 = r0.length     // Catch: java.lang.Throwable -> L13
            int r1 = r1 + r2
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L13
            int r2 = r0.length     // Catch: java.lang.Throwable -> L13
            r3 = 0
            java.lang.System.arraycopy(r0, r3, r1, r3, r2)     // Catch: java.lang.Throwable -> L13
            int r0 = r0.length     // Catch: java.lang.Throwable -> L13
            int r2 = r7.length     // Catch: java.lang.Throwable -> L13
            java.lang.System.arraycopy(r7, r3, r1, r0, r2)     // Catch: java.lang.Throwable -> L13
            java.lang.String r0 = "SHA1"
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch: java.lang.Throwable -> L13
            r0.update(r1)     // Catch: java.lang.Throwable -> L13
            byte[] r0 = r0.digest()     // Catch: java.lang.Throwable -> L13
            boolean r6 = java.util.Arrays.equals(r0, r6)     // Catch: java.lang.Throwable -> L13
            if (r6 == 0) goto L85
            return r7
        L85:
            java.lang.SecurityException r6 = new java.lang.SecurityException     // Catch: java.lang.Throwable -> L13
            java.lang.String r7 = "sdk config response error, response body sign check failed"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L13
            throw r6     // Catch: java.lang.Throwable -> L13
        L8e:
            java.lang.SecurityException r6 = new java.lang.SecurityException     // Catch: java.lang.Throwable -> L13
            java.lang.String r7 = "sdk config response error, GT_C_S header not found"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L13
            throw r6     // Catch: java.lang.Throwable -> L13
        L97:
            java.lang.SecurityException r6 = new java.lang.SecurityException     // Catch: java.lang.Throwable -> L13
            java.lang.String r7 = "sdk config response error, GT_T header not found"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L13
            throw r6     // Catch: java.lang.Throwable -> L13
        La0:
            if (r0 == 0) goto Laf
            java.lang.SecurityException r6 = new java.lang.SecurityException     // Catch: java.lang.Throwable -> L13
            java.lang.String r7 = "sdk config response error, error code is "
            java.lang.String r7 = r7.concat(r0)     // Catch: java.lang.Throwable -> L13
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L13
            throw r6     // Catch: java.lang.Throwable -> L13
        Laf:
            java.lang.SecurityException r6 = new java.lang.SecurityException     // Catch: java.lang.Throwable -> L13
            java.lang.String r7 = "sdk config response error, GT_ERR header not found"
            r6.<init>(r7)     // Catch: java.lang.Throwable -> L13
            throw r6     // Catch: java.lang.Throwable -> L13
        Lb8:
            com.getui.gtc.i.c.a.c(r6)
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.getui.gtc.a.a.b.a(java.net.HttpURLConnection, byte[]):byte[]");
    }

    private byte[] a(Map<String, List<String>> map) {
        InputStream inputStream;
        DataOutputStream dataOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr;
        InputStream inputStream2;
        ByteArrayOutputStream byteArrayOutputStream2;
        DataOutputStream dataOutputStream2;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.f4624a.f4627a).openConnection();
            this.b = httpURLConnection;
            httpURLConnection.setConnectTimeout(this.f4624a.h);
            this.b.setReadTimeout(this.f4624a.i);
            this.b.setDoInput(this.f4624a.k);
            this.b.setDoOutput(this.f4624a.j);
            this.b.setRequestMethod("POST");
            this.b.setUseCaches(this.f4624a.l);
            this.b.setInstanceFollowRedirects(this.f4624a.m);
            for (String str : this.f4624a.n.keySet()) {
                this.b.setRequestProperty(str, this.f4624a.n.get(str));
            }
            f fVar = this.f4624a;
            bArr = fVar.b;
            if (fVar.d) {
                bArr = a(bArr);
            } else if (fVar.f) {
                bArr = p.a(bArr);
            }
        } catch (Throwable th) {
            th = th;
            inputStream = null;
            dataOutputStream = null;
            byteArrayOutputStream = null;
        }
        if (bArr == null) {
            a();
            return null;
        }
        this.b.connect();
        DataOutputStream dataOutputStream3 = new DataOutputStream(this.b.getOutputStream());
        try {
            dataOutputStream3.write(bArr, 0, bArr.length);
            dataOutputStream3.flush();
            if (this.b.getResponseCode() == 200) {
                if (this.b.getHeaderFields() != null) {
                    map.putAll(this.b.getHeaderFields());
                }
                inputStream2 = this.b.getInputStream();
                try {
                    byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        byte[] bArr2 = new byte[1024];
                        while (true) {
                            int read = inputStream2.read(bArr2);
                            if (read == -1) {
                                break;
                            }
                            byteArrayOutputStream2.write(bArr2, 0, read);
                        }
                        if (byteArrayOutputStream2.toByteArray() != null) {
                            byte[] a2 = a(this.b, byteArrayOutputStream2.toByteArray());
                            try {
                                dataOutputStream3.close();
                            } catch (Throwable th2) {
                                com.getui.gtc.i.c.a.c(th2);
                            }
                            try {
                                inputStream2.close();
                            } catch (Throwable th3) {
                                com.getui.gtc.i.c.a.c(th3);
                            }
                            try {
                                byteArrayOutputStream2.close();
                            } catch (Throwable th4) {
                                com.getui.gtc.i.c.a.c(th4);
                            }
                            a();
                            return a2;
                        }
                    } catch (Throwable th5) {
                        dataOutputStream2 = dataOutputStream3;
                        inputStream = inputStream2;
                        th = th5;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        dataOutputStream = dataOutputStream2;
                        try {
                            f fVar2 = this.f4624a;
                            if (fVar2 != null) {
                                fVar2.a();
                            }
                            com.getui.gtc.i.c.a.d(th.toString());
                            if (dataOutputStream != null) {
                                try {
                                    dataOutputStream.close();
                                } catch (Throwable th6) {
                                    com.getui.gtc.i.c.a.c(th6);
                                }
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable th7) {
                                    com.getui.gtc.i.c.a.c(th7);
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Throwable th8) {
                                    th = th8;
                                    com.getui.gtc.i.c.a.c(th);
                                    a();
                                    return null;
                                }
                            }
                            a();
                            return null;
                        } finally {
                            if (dataOutputStream != null) {
                                try {
                                    dataOutputStream.close();
                                } catch (Throwable th9) {
                                    com.getui.gtc.i.c.a.c(th9);
                                }
                            }
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Throwable th10) {
                                    com.getui.gtc.i.c.a.c(th10);
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                try {
                                    byteArrayOutputStream.close();
                                } catch (Throwable th11) {
                                    com.getui.gtc.i.c.a.c(th11);
                                }
                            }
                            a();
                        }
                    }
                } catch (Throwable th12) {
                    byteArrayOutputStream = null;
                    dataOutputStream2 = dataOutputStream3;
                    inputStream = inputStream2;
                    th = th12;
                }
            } else {
                f fVar3 = this.f4624a;
                if (fVar3 != null) {
                    fVar3.a(this.b.getResponseCode());
                }
                inputStream2 = null;
                byteArrayOutputStream2 = null;
            }
            try {
                dataOutputStream3.close();
            } catch (Throwable th13) {
                com.getui.gtc.i.c.a.c(th13);
            }
            if (inputStream2 != null) {
                try {
                    inputStream2.close();
                } catch (Throwable th14) {
                    com.getui.gtc.i.c.a.c(th14);
                }
            }
            if (byteArrayOutputStream2 != null) {
                try {
                    byteArrayOutputStream2.close();
                } catch (Throwable th15) {
                    th = th15;
                    com.getui.gtc.i.c.a.c(th);
                    a();
                    return null;
                }
            }
        } catch (Throwable th16) {
            th = th16;
            byteArrayOutputStream = null;
            dataOutputStream = dataOutputStream3;
            inputStream = null;
        }
        a();
        return null;
    }

    private byte[] a(byte[] bArr) {
        try {
            byte[] a2 = g.a(bArr);
            byte[] bArr2 = new byte[0];
            if (a2 == null) {
                a2 = bArr2;
            }
            String valueOf = String.valueOf(System.currentTimeMillis());
            byte[] bArr3 = new byte[16];
            new SecureRandom().nextBytes(bArr3);
            PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(com.igexin.push.a.k, 0)));
            Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPWithSHA1AndMGF1Padding");
            cipher.init(1, generatePublic);
            byte[] doFinal = cipher.doFinal(this.d.getEncoded());
            byte[] bArr4 = new byte[doFinal.length + 16];
            System.arraycopy(bArr3, 0, bArr4, 0, 16);
            System.arraycopy(doFinal, 0, bArr4, 16, doFinal.length);
            String encodeToString = Base64.encodeToString(bArr4, 2);
            byte[] bytes = valueOf.getBytes();
            byte[] bArr5 = new byte[bytes.length + a2.length];
            System.arraycopy(bytes, 0, bArr5, 0, bytes.length);
            System.arraycopy(a2, 0, bArr5, bytes.length, a2.length);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            messageDigest.update(bArr5);
            String encodeToString2 = Base64.encodeToString(messageDigest.digest(), 2);
            MessageDigest messageDigest2 = MessageDigest.getInstance("MD5");
            messageDigest2.update(encodeToString2.getBytes());
            IvParameterSpec ivParameterSpec = new IvParameterSpec(messageDigest2.digest());
            Cipher cipher2 = Cipher.getInstance("AES/CFB/NoPadding");
            cipher2.init(1, this.d, ivParameterSpec);
            byte[] doFinal2 = cipher2.doFinal(a2);
            this.b.addRequestProperty("GT_T", valueOf);
            this.b.addRequestProperty("GT_C_T", "1");
            this.b.addRequestProperty("GT_C_K", com.igexin.push.a.j);
            this.b.addRequestProperty("GT_C_V", encodeToString);
            this.b.addRequestProperty("GT_C_S", encodeToString2);
            return doFinal2;
        } catch (Throwable th) {
            com.getui.gtc.i.c.a.c(th);
            return null;
        }
    }
}
