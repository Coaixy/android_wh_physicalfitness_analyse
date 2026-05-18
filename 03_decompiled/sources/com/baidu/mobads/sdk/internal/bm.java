package com.baidu.mobads.sdk.internal;

import android.text.TextUtils;
import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.internal.bj;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class bm implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ IOAdEvent f3546a;
    final /* synthetic */ bj.a b;

    public bm(bj.a aVar, IOAdEvent iOAdEvent) {
        this.b = aVar;
        this.f3546a = iOAdEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        String str2;
        IOAdEvent iOAdEvent = this.f3546a;
        if (iOAdEvent == null || TextUtils.isEmpty(iOAdEvent.getType())) {
            return;
        }
        String type = this.f3546a.getType();
        if (z.J.equals(type)) {
            bj.this.a(this.f3546a);
            return;
        }
        if (z.M.equals(type)) {
            bj.this.p = this.f3546a.getMessage();
            bj.this.q();
            return;
        }
        if (z.N.equals(type)) {
            bj.this.e(this.f3546a);
            return;
        }
        if (z.O.equals(type)) {
            bj.this.f(this.f3546a);
            return;
        }
        if (z.W.equals(type)) {
            bj.this.g(this.f3546a);
            return;
        }
        String str3 = "";
        int i = 0;
        int i2 = 0;
        if (z.r.equals(type)) {
            HashMap hashMap = (HashMap) this.f3546a.getData();
            if (hashMap != null) {
                str3 = (String) hashMap.get("error_message");
                Object obj = hashMap.get("error_code");
                Object obj2 = obj;
                if (obj == null) {
                    obj2 = 0;
                }
                i = ((Integer) obj2).intValue();
                bj.this.j = (String) hashMap.get(bj.e);
                str2 = bj.this.j;
            } else {
                str2 = "";
            }
            bj.this.a(str3, i, str2);
            return;
        }
        if (z.L.equals(type)) {
            HashMap hashMap2 = (HashMap) this.f3546a.getData();
            if (hashMap2 != null) {
                str3 = (String) hashMap2.get("error_message");
                Object obj3 = hashMap2.get("error_code");
                Object obj4 = obj3;
                if (obj3 == null) {
                    obj4 = 0;
                }
                i2 = ((Integer) obj4).intValue();
                bj.this.j = (String) hashMap2.get(bj.e);
                str = bj.this.j;
            } else {
                str = "";
            }
            bj.this.a(i2, str3, str);
            return;
        }
        if (z.H.equals(type)) {
            bj.this.h(this.f3546a);
            return;
        }
        if (z.X.equals(type)) {
            bj.this.d();
            return;
        }
        if (z.Y.equals(type)) {
            bj.this.d(this.f3546a);
            return;
        }
        if (z.aa.equals(type)) {
            bj.this.s();
            return;
        }
        if (z.ab.equals(type)) {
            Map<String, Object> data = this.f3546a.getData();
            bj.this.a(data != null ? "1".equals((String) data.get("serverVerify")) : false, data);
            return;
        }
        if (z.ac.equals(type)) {
            bj.this.b();
            return;
        }
        if (z.ad.equals(type)) {
            bj.this.c();
            return;
        }
        if (z.ae.equals(type)) {
            bj.this.c();
            return;
        }
        if (z.K.equals(type)) {
            bj.this.b(this.f3546a);
            return;
        }
        if (z.af.equals(type)) {
            bj.this.a(this.f3546a.getMessage(), 1 == this.f3546a.getCode());
            return;
        }
        if (z.ag.equals(type)) {
            bj.this.e(this.f3546a.getMessage());
            return;
        }
        if (z.ah.equals(type)) {
            bj.this.f(this.f3546a.getMessage());
            return;
        }
        if (z.ai.equals(type)) {
            bj.this.d(this.f3546a.getMessage());
            return;
        }
        if (z.D.equals(type)) {
            bj.this.g(this.f3546a.getMessage());
            return;
        }
        if (z.Z.equals(type)) {
            bj.this.t();
            return;
        }
        if (z.aj.equals(type)) {
            bj.this.b(this.f3546a.getMessage(), 1 == this.f3546a.getCode());
            return;
        }
        if (z.am.equals(type)) {
            bj.this.c(this.f3546a);
            return;
        }
        if (z.ak.equals(type)) {
            bj.this.u();
            return;
        }
        if (z.al.equals(type)) {
            bj.this.v();
            return;
        }
        if (z.ao.equals(type)) {
            bj.this.i(this.f3546a);
            return;
        }
        if (z.ap.equals(type)) {
            bj.this.j(this.f3546a);
        } else if (z.an.equals(type)) {
            bj.this.k(this.f3546a);
        } else if (z.aq.equals(type)) {
            bj.this.l(this.f3546a);
        }
    }
}
