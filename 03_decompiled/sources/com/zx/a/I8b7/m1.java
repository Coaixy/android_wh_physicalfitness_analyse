package com.zx.a.I8b7;

import android.text.TextUtils;
import com.zx.a.I8b7.w2;
import java.util.UUID;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class m1 {

    /* renamed from: a, reason: collision with root package name */
    public long f12679a;
    public String b;
    public int c;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final m1 f12680a = new m1();
    }

    public void a() {
        try {
            this.f12679a = System.currentTimeMillis();
            this.b = UUID.randomUUID().toString().replaceAll("-", "");
            w2 w2Var = w2.a.f12724a;
            String a2 = w2Var.f12723a.a(24);
            if (!TextUtils.isEmpty(a2)) {
                this.c = Integer.parseInt(a2);
            }
            this.c++;
            h4 h4Var = w2Var.f12723a;
            String str = this.c + "";
            h4Var.getClass();
            w2Var.f12723a.a(24, str, true);
            c3.a("process start pts:" + this.f12679a + ", pid:" + this.b + ", rc:" + this.c);
        } catch (Throwable th) {
            c3.a(th);
        }
    }
}
