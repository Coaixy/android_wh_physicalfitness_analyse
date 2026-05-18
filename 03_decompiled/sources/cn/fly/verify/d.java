package cn.fly.verify;

import android.os.SystemClock;
import cn.fly.verify.common.exception.VerifyErr;
import cn.fly.verify.common.exception.VerifyException;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class d {
    private long b;
    private f c;
    private boolean e;
    private Integer f;
    private String g;
    private Integer h;
    private Integer i;
    private Integer j;
    private Integer k;
    private String l;
    private String m;

    /* renamed from: a, reason: collision with root package name */
    private long f1598a = 0;
    private String d = UUID.randomUUID().toString();

    /* renamed from: cn.fly.verify.d$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1599a;

        static {
            int[] iArr = new int[f.values().length];
            f1599a = iArr;
            try {
                iArr[f.PREVERIFY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1599a[f.VERIFY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1599a[f.INIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1599a[f.AUTHPAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public d(f fVar) {
        this.c = fVar;
        if (fVar == f.INIT) {
            ah.a().b(this.d);
        } else if (fVar == f.PREVERIFY) {
            ah.a().a(this.d);
        }
    }

    private String j() {
        int i = AnonymousClass1.f1599a[this.c.ordinal()];
        if (i == 1) {
            return "preVerify";
        }
        if (i == 2) {
            return "verify";
        }
        if (i == 3) {
            return "init";
        }
        if (i != 4) {
            return null;
        }
        return "authPageOpend";
    }

    public String a() {
        return this.d;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0176 A[Catch: all -> 0x0196, TryCatch #0 {all -> 0x0196, blocks: (B:9:0x000e, B:12:0x001c, B:14:0x0025, B:16:0x002e, B:19:0x0039, B:21:0x0045, B:24:0x0176, B:26:0x0180, B:29:0x004f, B:31:0x005b, B:32:0x0063, B:34:0x006f, B:36:0x0077, B:38:0x0083, B:39:0x008b, B:41:0x0097, B:42:0x009d, B:44:0x00a9, B:45:0x00b1, B:47:0x00bd, B:48:0x00c3, B:50:0x00cf, B:51:0x00d5, B:53:0x00e1, B:54:0x00e7, B:56:0x00f3, B:57:0x00fa, B:59:0x0106, B:60:0x010f, B:62:0x011b, B:64:0x0127, B:66:0x0133, B:69:0x0140, B:70:0x0145, B:71:0x014e, B:73:0x0154, B:75:0x015e), top: B:8:0x000e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public cn.fly.verify.common.exception.VerifyException b(cn.fly.verify.common.exception.VerifyException r8) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.verify.d.b(cn.fly.verify.common.exception.VerifyException):cn.fly.verify.common.exception.VerifyException");
    }

    public b c(String str) {
        long j;
        long j2 = 0;
        if (this.f1598a == 0) {
            long uptimeMillis = SystemClock.uptimeMillis();
            this.f1598a = uptimeMillis;
            this.b = uptimeMillis;
            j = 0;
        } else {
            long uptimeMillis2 = SystemClock.uptimeMillis();
            long j3 = uptimeMillis2 - this.f1598a;
            long j4 = uptimeMillis2 - this.b;
            this.b = uptimeMillis2;
            j = j3;
            j2 = j4;
        }
        b bVar = new b(this.c, str);
        bVar.a(this.d);
        bVar.c(j2);
        bVar.b(j);
        bVar.a(System.currentTimeMillis());
        Integer num = this.f;
        if (num != null) {
            bVar.a(num);
        }
        String str2 = this.g;
        if (str2 != null) {
            bVar.f(str2);
        }
        Integer num2 = this.h;
        if (num2 != null) {
            bVar.b(num2);
        }
        Integer num3 = this.i;
        if (num3 != null) {
            bVar.c(num3);
        }
        Integer num4 = this.j;
        if (num4 != null) {
            bVar.c(num4.intValue());
        }
        Integer num5 = this.k;
        if (num5 != null) {
            bVar.d(num5);
        }
        bVar.e(this.m);
        bVar.d(this.l);
        bVar.a(200);
        bVar.b("success");
        bVar.b(this.e ? 300 : 200);
        return bVar;
    }

    public void d() {
        c.a();
    }

    public String e() {
        int i = AnonymousClass1.f1599a[this.c.ordinal()];
        String str = null;
        String str2 = i != 1 ? i != 2 ? null : "verify" : "preVerify";
        if ("preVerify".equals(str2)) {
            str = ah.a().c();
        } else if ("verify".equals(str2)) {
            str = ah.a().b();
        }
        if (str == null || str.equals(this.d)) {
            return this.d;
        }
        return this.d + "," + str;
    }

    public boolean f() {
        return this.e;
    }

    public String g() {
        return this.g;
    }

    public Integer h() {
        return this.h;
    }

    public VerifyException i() {
        int t = ah.a().t();
        String a2 = cn.fly.verify.util.h.a();
        VerifyErr verifyErr = VerifyErr.INNER_TIMEOUT_ERR;
        int code = verifyErr.getCode();
        if (this.c == f.PREVERIFY && t == 1) {
            if ("CMCC".equals(a2)) {
                code = 200023;
            } else if ("CUCC".equals(a2)) {
                code = 101005;
            } else if ("CTCC".equals(a2)) {
                code = 80000;
            }
        }
        a(true);
        return new VerifyException(code, verifyErr.getMessage());
    }

    private static VerifyException b(boolean z) {
        String a2 = cn.fly.verify.util.h.a();
        VerifyErr verifyErr = VerifyErr.C_PREVERIFY_CATCH;
        if ("CMCC".equals(a2)) {
            verifyErr = z ? VerifyErr.C_ONE_KEY_OBTAIN_CM_OPERATOR_ACCESS_CODE_ERR : VerifyErr.C_ONE_KEY_OBTAIN_CM_OPERATOR_ACCESS_TOKEN_ERR;
        } else if ("CTCC".equals(a2)) {
            verifyErr = z ? VerifyErr.C_ONE_KEY_OBTAIN_CT_OPERATOR_ACCESS_CODE_ERR : VerifyErr.C_ONE_KEY_OBTAIN_CT_OPERATOR_ACCESS_TOKEN_ERR;
        } else if ("CUCC".equals(a2)) {
            verifyErr = z ? VerifyErr.C_ONE_KEY_OBTAIN_CU_OPERATOR_ACCESS_CODE_ERR : VerifyErr.C_ONE_KEY_OBTAIN_CU_OPERATOR_ACCESS_TOKEN_ERR;
        }
        return new VerifyException(verifyErr);
    }

    public void a(int i) {
        this.j = Integer.valueOf(i);
    }

    public void c() {
        a(c(j()));
        d();
    }

    public void d(Integer num) {
        this.i = num;
    }

    public void e(String str) {
        this.l = str;
    }

    public void a(b bVar) {
        if (bVar != null) {
            c.b(bVar);
        }
    }

    public f b() {
        return this.c;
    }

    public void c(Integer num) {
        this.h = num;
    }

    public void d(String str) {
        this.g = str;
    }

    public void a(VerifyException verifyException) {
        VerifyException b = b(verifyException);
        b.setSerialId(e());
        b c = c(j());
        c.b(true);
        c.a(b.getCode());
        c.b(b.getMessage());
        c.b(verifyException.getCode());
        c.c(verifyException.getMessage());
        a(c);
        d();
    }

    public void b(Integer num) {
        this.f = num;
    }

    public void a(Integer num) {
        this.k = num;
    }

    public void b(String str) {
        a(str, null);
    }

    public void a(String str) {
        this.m = str;
    }

    public void a(String str, String str2) {
        b c = c(str);
        if (str2 != null) {
            c.b(str2);
        }
        a(c);
    }

    public void a(boolean z) {
        this.e = z;
    }
}
