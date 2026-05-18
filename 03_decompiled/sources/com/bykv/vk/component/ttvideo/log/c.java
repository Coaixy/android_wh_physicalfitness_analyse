package com.bykv.vk.component.ttvideo.log;

import android.content.Context;
import com.kuaishou.weapon.p0.t;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public a f3832a;
    public String b;
    public String g;
    public String c = "";
    public String d = "";
    public String e = "";
    public int h = Integer.MIN_VALUE;
    public String f = com.bykv.vk.component.ttvideo.utils.b.a(null);

    public c(a aVar, Context context) {
        this.f3832a = aVar;
    }

    public void a() {
        b();
    }

    public void b() {
        Map versionInfo;
        a aVar = this.f3832a;
        if (aVar == null || (versionInfo = aVar.versionInfo()) == null) {
            return;
        }
        this.c = (String) versionInfo.get(t.x);
        this.d = (String) versionInfo.get(com.alipay.sdk.sys.a.h);
        this.e = (String) versionInfo.get("sdk_version");
    }

    public void a(String str) {
        this.b = str;
        this.f = com.bykv.vk.component.ttvideo.utils.b.b(str);
    }

    public void b(String str) {
    }
}
