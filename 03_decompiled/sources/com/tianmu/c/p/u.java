package com.tianmu.c.p;

import android.content.Context;
import android.text.TextUtils;
import com.tianmu.biz.dr.IUnifiedAd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class u {
    private static u e;

    /* renamed from: a, reason: collision with root package name */
    private IUnifiedAd f10777a;
    private String c;
    private boolean b = false;
    private com.tianmu.g.b.a d = new a(this);

    public class a extends com.tianmu.g.c.a {

        /* renamed from: a, reason: collision with root package name */
        final u f10778a;

        public a(u uVar) {
            this.f10778a = uVar;
        }

        @Override // com.tianmu.g.b.a
        public void a(ClassLoader classLoader) {
            try {
                Class<?> loadClass = classLoader.loadClass(this.f10778a.c);
                this.f10778a.f10777a = (IUnifiedAd) loadClass.newInstance();
                this.f10778a.f10777a.init();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private u() {
    }

    public IUnifiedAd a() {
        return this.f10777a;
    }

    public static u b() {
        if (e == null) {
            synchronized (u.class) {
                try {
                    if (e == null) {
                        e = new u();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public void a(Context context, String str, String str2) {
        IUnifiedAd iUnifiedAd;
        if (this.b || context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            if (!this.b || (iUnifiedAd = this.f10777a) == null) {
                return;
            }
            iUnifiedAd.init();
            return;
        }
        this.c = str2;
        this.b = true;
        try {
            com.tianmu.g.b.a aVar = this.d;
            if (aVar != null) {
                aVar.a(context, str);
            }
        } catch (Exception unused) {
        }
    }
}
