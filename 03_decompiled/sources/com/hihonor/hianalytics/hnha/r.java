package com.hihonor.hianalytics.hnha;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.base.ErrorCode;
import com.hihonor.hianalytics.util.SystemUtils;
import com.hihonor.secure.android.common.encrypt.aes.AesCbc;
import com.uc.crashsdk.export.LogType;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    private final s f5118a = new s();
    private final s b = new s();
    private final s c = new s();
    private p d;
    private q e;
    private o f;

    @NonNull
    public Pair<Boolean, String> a(String str) {
        return a(str, false);
    }

    @Nullable
    public Pair<String, String> b(String str, String str2) {
        return c().a(str, str2);
    }

    public q c() {
        q qVar = this.e;
        if (qVar != null) {
            return qVar;
        }
        synchronized (this) {
            try {
                q qVar2 = this.e;
                if (qVar2 != null) {
                    return qVar2;
                }
                q qVar3 = new q();
                this.e = qVar3;
                return qVar3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public Pair<String, String> d() {
        return c().b();
    }

    public Pair<Long, String> a(String str, String str2) {
        StringBuilder sb;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            long currentTimeMillis = System.currentTimeMillis();
            return Pair.create(Long.valueOf(currentTimeMillis), w1.a(messageDigest.digest((str + str2 + currentTimeMillis).getBytes(i.f5086a))));
        } catch (UnsatisfiedLinkError e) {
            e = e;
            sb = new StringBuilder();
            sb.append("getNetHMacInfo failE=");
            sb.append(SystemUtils.getDesensitizedException(e));
            j2.g("SafeManager", sb.toString());
            return null;
        } catch (NoSuchAlgorithmException e2) {
            e = e2;
            sb = new StringBuilder();
            sb.append("getNetHMacInfo failE=");
            sb.append(SystemUtils.getDesensitizedException(e));
            j2.g("SafeManager", sb.toString());
            return null;
        }
    }

    public p b() {
        o oVar = this.f;
        if (oVar != null) {
            return oVar;
        }
        synchronized (this) {
            try {
                o oVar2 = this.f;
                if (oVar2 != null) {
                    return oVar2;
                }
                o oVar3 = new o();
                this.f = oVar3;
                return oVar3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public Pair<Boolean, String> a(String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            long a2 = com.hihonor.hianalytics.util.r.a();
            Pair<Boolean, String> a3 = s1.a(str, a(z).b());
            this.b.a(((Boolean) a3.first).booleanValue(), str.length(), com.hihonor.hianalytics.util.r.a() - a2);
            return a3;
        }
        j2.g("SafeManager", "decrypt illegal ciphertext=" + str);
        return Pair.create(Boolean.FALSE, str);
    }

    public String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return com.hihonor.hianalytics.util.i.a(MessageDigest.getInstance("MD5").digest(str.getBytes()));
        } catch (Throwable th) {
            j2.g("SafeManager", "getMd5 text=" + str.length() + ",failE=" + SystemUtils.getDesensitizedException(th));
            return null;
        }
    }

    public p a() {
        p pVar = this.d;
        if (pVar != null) {
            return pVar;
        }
        synchronized (this) {
            try {
                p pVar2 = this.d;
                if (pVar2 != null) {
                    return pVar2;
                }
                p pVar3 = new p();
                this.d = pVar3;
                return pVar3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(@NonNull j0 j0Var) {
        b(j0Var, false);
    }

    public p a(boolean z) {
        return z ? b() : a();
    }

    public void b(@NonNull j0 j0Var, boolean z) {
        String g = j0Var.g();
        if (TextUtils.isEmpty(g)) {
            j2.g("SafeManager", "encrypt illegal idAttrs=" + j0Var);
            j0Var.b(null);
            return;
        }
        long a2 = com.hihonor.hianalytics.util.r.a();
        Pair<Boolean, String> b = s1.b(g, a(z).b());
        this.f5118a.a(((Boolean) b.first).booleanValue(), g.length(), com.hihonor.hianalytics.util.r.a() - a2);
        if (((Boolean) b.first).booleanValue()) {
            j0Var.b((String) b.second);
            j0Var.c(b((String) b.second));
        } else {
            j0Var.b(null);
        }
        j0Var.d(a(z).c());
        j0Var.e(a(z).d());
    }

    public String a(byte[] bArr, String str) {
        StringBuilder sb;
        String str2;
        int length = bArr == null ? 0 : bArr.length;
        if (length <= 0) {
            sb = new StringBuilder();
            str2 = "encryptNetData emptyPlainData=";
        } else {
            if (SystemUtils.o()) {
                return w1.a(bArr);
            }
            if (TextUtils.isEmpty(str)) {
                sb = new StringBuilder();
                sb.append("encryptNetData illegalKey=");
                sb.append(SystemUtils.a(str));
                j2.g("SafeManager", sb.toString());
                return null;
            }
            byte[] a2 = w1.a(str);
            if (a2.length > 0) {
                long a3 = com.hihonor.hianalytics.util.r.a();
                byte[] encrypt = AesCbc.encrypt(bArr, a2);
                this.c.a(encrypt.length > 16, bArr.length, com.hihonor.hianalytics.util.r.a() - a3);
                return w1.a(encrypt);
            }
            sb = new StringBuilder();
            str2 = "encryptNetData emptyKeyData=";
        }
        sb.append(str2);
        sb.append(length);
        j2.g("SafeManager", sb.toString());
        return null;
    }

    public void b(@NonNull n0 n0Var, boolean z) {
        String h = n0Var.h();
        if (TextUtils.isEmpty(h)) {
            j2.g("SafeManager", "encrypt illegal event=" + n0Var);
            n0Var.a((String) null);
            return;
        }
        long a2 = com.hihonor.hianalytics.util.r.a();
        p a3 = a(z);
        Pair<Boolean, String> b = s1.b(h, a3.b());
        this.f5118a.a(((Boolean) b.first).booleanValue(), h.length(), com.hihonor.hianalytics.util.r.a() - a2);
        if (((Boolean) b.first).booleanValue()) {
            n0Var.a((String) b.second);
            n0Var.b(b((String) b.second));
        } else {
            n0Var.a((String) null);
        }
        n0Var.c(a3.c());
        n0Var.d(a3.d());
    }

    public void a(@NonNull j0 j0Var) {
        a(j0Var, false);
    }

    public void a(@NonNull j0 j0Var, boolean z) {
        String d = j0Var.d();
        if (TextUtils.isEmpty(d)) {
            j2.g("SafeManager", "decrypt illegal idAttrs=" + j0Var);
            j0Var.a(null, 30002);
            return;
        }
        long a2 = com.hihonor.hianalytics.util.r.a();
        Pair<Boolean, String> a3 = s1.a(d, a(z).b());
        this.b.a(((Boolean) a3.first).booleanValue(), d.length(), com.hihonor.hianalytics.util.r.a() - a2);
        if (((Boolean) a3.first).booleanValue()) {
            j0Var.a((String) a3.second, 0);
        } else {
            j0Var.a(null, !Objects.equals(j0Var.l(), a(z).c()) ? LogType.UNEXP_KNOWN_REASON : !Objects.equals(j0Var.m(), a(z).d()) ? 32001 : !Objects.equals(j0Var.e(), b(d)) ? 32002 : 32003);
        }
    }

    public void a(@NonNull n0 n0Var) {
        a(n0Var, false);
    }

    public void a(@NonNull n0 n0Var, boolean z) {
        String e = n0Var.e();
        if (TextUtils.isEmpty(e)) {
            j2.g("SafeManager", "decrypt illegal event=" + n0Var);
            n0Var.a(null, 30001);
            return;
        }
        long a2 = com.hihonor.hianalytics.util.r.a();
        Pair<Boolean, String> a3 = s1.a(e, a(z).b());
        this.b.a(((Boolean) a3.first).booleanValue(), e.length(), com.hihonor.hianalytics.util.r.a() - a2);
        if (((Boolean) a3.first).booleanValue()) {
            n0Var.a((String) a3.second, 0);
        } else {
            n0Var.a(null, !Objects.equals(n0Var.p(), a(z).c()) ? 31000 : !Objects.equals(n0Var.q(), a(z).d()) ? ErrorCode.AD_LOADED_LISTENER_IS_NULL : !Objects.equals(n0Var.f(), b(e)) ? ErrorCode.AD_ADAPTER_IS_NULL : ErrorCode.AD_RENDER_FAIL);
        }
    }
}
