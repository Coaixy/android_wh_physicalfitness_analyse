package com.getui.gtc.base.crypt;

import android.content.Context;
import android.os.Process;
import java.security.KeyPair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    a f4663a;
    c b;
    Map<String, SecretKey> c = new HashMap();
    Map<String, SecretKey> d = new HashMap();
    Map<String, KeyPair> e = new HashMap();
    Map<String, IvParameterSpec> f = new HashMap();
    String g;

    private KeyPair d(String str) {
        try {
            String digestToHexString = CryptTools.digestToHexString("MD5", (str + "-rsa1024alias").getBytes());
            if (this.e.containsKey(digestToHexString)) {
                return this.e.get(digestToHexString);
            }
            KeyPair a2 = this.f4663a.a(null, digestToHexString, false);
            if (a2 == null) {
                return null;
            }
            this.e.put(digestToHexString, a2);
            return a2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final List<CryptException> a(Context context) throws CryptException {
        SecretKey secretKey;
        ArrayList arrayList = new ArrayList();
        this.g = String.valueOf(Process.myPid());
        String str = this.g + "-rsa1024alias";
        String str2 = this.g + "-aes128alias";
        String str3 = this.g + "-ivalias";
        String digestToHexString = CryptTools.digestToHexString("MD5", str.getBytes());
        String digestToHexString2 = CryptTools.digestToHexString("MD5", str2.getBytes());
        String digestToHexString3 = CryptTools.digestToHexString("MD5", str3.getBytes());
        a aVar = new a();
        this.f4663a = aVar;
        try {
            KeyPair a2 = aVar.a(context, digestToHexString, true);
            this.e.put(digestToHexString, a2);
            c cVar = new c(context, a2);
            this.b = cVar;
            secretKey = cVar.a(digestToHexString2);
        } catch (Throwable th) {
            arrayList.add(new CryptException("above api 18, but second secret key create failed with android key store!", th));
            secretKey = null;
        }
        if (secretKey == null) {
            try {
                c cVar2 = new c(context, null);
                this.b = cVar2;
                secretKey = cVar2.a(digestToHexString2);
            } catch (Throwable th2) {
                throw new CryptException("second secret key create failed!", th2);
            }
        }
        this.d.put(digestToHexString2, secretKey);
        try {
            c cVar3 = this.b;
            IvParameterSpec b = cVar3.b(digestToHexString3, true, cVar3.f4662a);
            if (b == null) {
                throw new CryptException("iv parameter spec create failed!");
            }
            this.f.put(digestToHexString3, b);
            return arrayList;
        } catch (Throwable th3) {
            throw new CryptException("iv parameter spec create failed!", th3);
        }
    }

    public final SecretKey b(String str) {
        try {
            String digestToHexString = CryptTools.digestToHexString("MD5", (str + "-aes128alias").getBytes());
            if (this.d.containsKey(digestToHexString)) {
                return this.d.get(digestToHexString);
            }
            SecretKey a2 = this.b.a(digestToHexString, false, d(str));
            if (a2 == null) {
                return null;
            }
            this.d.put(digestToHexString, a2);
            return a2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final IvParameterSpec c(String str) {
        try {
            String digestToHexString = CryptTools.digestToHexString("MD5", (str + "-ivalias").getBytes());
            if (this.f.containsKey(digestToHexString)) {
                return this.f.get(digestToHexString);
            }
            IvParameterSpec b = this.b.b(digestToHexString, false, d(str));
            if (b == null) {
                return null;
            }
            this.f.put(digestToHexString, b);
            return b;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final SecretKey a() {
        return b(this.g);
    }

    public final IvParameterSpec b() {
        return c(this.g);
    }

    public final SecretKey a(String str) {
        try {
            String digestToHexString = CryptTools.digestToHexString("MD5", (str + "-aes128alias").getBytes());
            if (this.c.containsKey(digestToHexString)) {
                return this.c.get(digestToHexString);
            }
            SecretKey a2 = this.f4663a.a(digestToHexString);
            if (a2 == null) {
                return null;
            }
            this.c.put(digestToHexString, a2);
            return a2;
        } catch (Throwable unused) {
            return null;
        }
    }
}
