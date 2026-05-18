package com.vivo.push;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class z implements k {

    /* renamed from: a, reason: collision with root package name */
    private y f11734a = new y();
    private y b = new y();
    private com.vivo.push.c.a c;
    private volatile String d;
    private com.vivo.push.restructure.b.a e;

    public z(com.vivo.push.c.a aVar, com.vivo.push.restructure.b.a aVar2) {
        this.c = aVar;
        this.e = aVar2;
    }

    private int c() {
        if (!this.c.d()) {
            return 8013;
        }
        if (this.b.a()) {
            com.vivo.push.util.t.d("SubscribeImpl", "isAppSubscribe 两秒内重复调用  ");
            return 1002;
        }
        int i = 1;
        try {
            String a2 = new e(1, com.vivo.push.restructure.a.a().b().getPackageName(), "", "", com.vivo.push.restructure.a.a().e().f()).a();
            com.vivo.push.util.t.d("SubscribeImpl", "isAppSubscribe parameter = ".concat(String.valueOf(a2)));
            String a3 = com.vivo.push.c.a.a(com.vivo.push.restructure.a.a().b(), a2);
            com.vivo.push.util.t.d("SubscribeImpl", "isAppSubscribe isSubscribe = ".concat(String.valueOf(a3)));
            if (!TextUtils.isEmpty(a3)) {
                i = 1 ^ (Boolean.parseBoolean(((g) g.f11649a.a(a3)).b()) ? 1 : 0);
            }
        } catch (Exception e) {
            com.vivo.push.util.t.a("SubscribeImpl", "isAppSubscribe", e);
        }
        com.vivo.push.util.t.d("SubscribeImpl", "isAppSubscribe code = ".concat(String.valueOf(i)));
        return i;
    }

    private String d() {
        String concat;
        String str = "";
        if (!this.c.d()) {
            concat = "getRegidByCoreSdk 系统不支持查询regid  ";
        } else if (this.f11734a.a()) {
            concat = "getRegidByCoreSdk 两秒内重复调用  ";
        } else {
            try {
                String a2 = new e(2, com.vivo.push.restructure.a.a().b().getPackageName(), "", "", com.vivo.push.restructure.a.a().e().f()).a();
                com.vivo.push.util.t.d("SubscribeImpl", "getRegidByCoreSdk parameter = ".concat(String.valueOf(a2)));
                String a3 = com.vivo.push.c.a.a(com.vivo.push.restructure.a.a().b(), a2);
                com.vivo.push.util.t.d("SubscribeImpl", "getRegidByCoreSdk isSubscribe = ".concat(String.valueOf(a3)));
                if (!TextUtils.isEmpty(a3)) {
                    str = ((g) g.f11649a.a(a3)).b();
                }
            } catch (Exception e) {
                com.vivo.push.util.t.a("SubscribeImpl", "getRegidByCoreSdk", e);
            }
            concat = "getRegidByCoreSdk code = ".concat(String.valueOf(str));
        }
        com.vivo.push.util.t.d("SubscribeImpl", concat);
        return str;
    }

    @Override // com.vivo.push.k
    public final int a() {
        return c();
    }

    @Override // com.vivo.push.k
    public final String b() {
        if (!TextUtils.isEmpty(this.d)) {
            return this.d;
        }
        String d = d();
        if (TextUtils.isEmpty(d)) {
            d = this.e.f();
            t.b(new aa(this, d));
        }
        this.d = d;
        com.vivo.push.util.t.d("SubscribeImpl", "getRegidByCoreSdk code = ".concat(String.valueOf(d)));
        return d;
    }

    private void d(String str) {
        this.d = str;
        this.e.c(this.d);
    }

    @Override // com.vivo.push.k
    public final void b(String str) {
        d(str);
        m.a().e();
        this.e.h();
        this.e.d();
        this.e.b();
    }

    @Override // com.vivo.push.k
    public final void c(String str) {
        d(str);
    }

    @Override // com.vivo.push.k
    public final void a(IPushActionListener iPushActionListener, String str, String str2) {
        if (this.c.c() || iPushActionListener == null) {
            m.a().b(iPushActionListener, str, str2);
        } else {
            iPushActionListener.onStateChanged(AVMDLDataLoader.KeyIsLiveRecvDataTimeout);
        }
    }

    @Override // com.vivo.push.k
    public final void a(String str) {
        d(str);
        this.e.d();
        this.e.b();
    }

    @Override // com.vivo.push.k
    public final void a(String str, String str2, String str3) {
        d(str);
        this.e.a(str2);
        this.e.b(str3);
    }
}
