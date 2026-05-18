package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ao implements aj {

    /* renamed from: a, reason: collision with root package name */
    private static volatile ao f12050a;

    /* renamed from: a, reason: collision with other field name */
    private int f156a = an.f12049a;

    /* renamed from: a, reason: collision with other field name */
    private Context f157a;

    /* renamed from: a, reason: collision with other field name */
    private aj f158a;

    private ao(Context context) {
        this.f157a = context.getApplicationContext();
        this.f158a = an.a(context);
        com.xiaomi.channel.commonutils.logger.b.m131a("create id manager is: " + this.f156a);
    }

    public static ao a(Context context) {
        if (f12050a == null) {
            synchronized (ao.class) {
                try {
                    if (f12050a == null) {
                        f12050a = new ao(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f12050a;
    }

    public String b() {
        return null;
    }

    public String c() {
        return null;
    }

    public String d() {
        return null;
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a */
    public String mo219a() {
        return j.m708a(this.f157a) ? a(this.f158a.mo219a()) : "";
    }

    private String a(String str) {
        return str == null ? "" : str;
    }

    public void a() {
    }

    public void a(Map<String, String> map) {
        if (map == null) {
            return;
        }
        String b = b();
        if (!TextUtils.isEmpty(b)) {
            map.put("udid", b);
        }
        String mo219a = mo219a();
        if (!TextUtils.isEmpty(mo219a)) {
            map.put(com.hihonor.adsdk.base.g.j.e.a.hnadsw, mo219a);
        }
        String c = c();
        if (!TextUtils.isEmpty(c)) {
            map.put("vaid", c);
        }
        String d = d();
        if (!TextUtils.isEmpty(d)) {
            map.put("aaid", d);
        }
        map.put("oaid_type", String.valueOf(this.f156a));
    }

    @Override // com.xiaomi.push.aj
    /* renamed from: a */
    public boolean mo220a() {
        return this.f158a.mo220a();
    }
}
