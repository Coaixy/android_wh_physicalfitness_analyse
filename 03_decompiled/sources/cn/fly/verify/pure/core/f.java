package cn.fly.verify.pure.core;

import android.text.TextUtils;
import cn.fly.verify.common.exception.VerifyErr;
import cn.fly.verify.common.exception.VerifyException;
import cn.fly.verify.g;
import cn.fly.verify.h;
import cn.fly.verify.i;
import cn.fly.verify.j;
import cn.fly.verify.util.dh;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private static volatile f f1640a;

    private f() {
    }

    public static f a() {
        if (f1640a == null) {
            synchronized (f.class) {
                try {
                    if (f1640a == null) {
                        f1640a = new f();
                    }
                } finally {
                }
            }
        }
        return f1640a;
    }

    public HashMap b() throws VerifyException {
        HashMap<String, Object> b = g.a().b();
        if (TextUtils.isEmpty((String) b.get("appkey"))) {
            throw new VerifyException(VerifyErr.C_Init_APPKEY_NULL);
        }
        String str = h.a(1) + "api/initSec";
        cn.fly.verify.e.a().b("[FlyVerify] ==>%s", "init start");
        return i.a(false).b(b, str);
    }

    public HashMap a(cn.fly.verify.d dVar) throws VerifyException {
        if (TextUtils.isEmpty(cn.fly.verify.util.a.a())) {
            throw new VerifyException(VerifyErr.C_Init_APPKEY_NULL);
        }
        String str = h.a(3, dVar) + "api/initSecCdn/1/";
        StringBuilder sb = new StringBuilder();
        String e = cn.fly.verify.util.a.e();
        String a2 = dh.a();
        sb.append(cn.fly.verify.util.a.a());
        sb.append("/");
        sb.append(e);
        sb.append("/");
        sb.append(a2);
        return i.a(false).a(str + sb.toString(), dVar);
    }

    public String[] a(String str, String str2, j jVar, String str3) throws VerifyException {
        try {
            String[] a2 = g.a().a(jVar, str3, str, str2);
            if (a2 == null || a2.length < 1) {
                throw new VerifyException(VerifyErr.INNER_TOKEN_NULL_ERR);
            }
            return new String[]{"0:" + cn.fly.verify.util.c.a(a2[0]), a2[1]};
        } catch (Throwable th) {
            cn.fly.verify.e.a().a(th);
            if (th instanceof VerifyException) {
                throw th;
            }
            throw new VerifyException(VerifyErr.INNER_TOKEN_NULL_ERR.getCode(), cn.fly.verify.util.h.b(th));
        }
    }
}
