package com.xiaomi.push;

import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class fc implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public static String f12201a = "wcc-ml-test10.bj";
    public static String b;

    /* renamed from: a, reason: collision with other field name */
    private int f481a;

    /* renamed from: a, reason: collision with other field name */
    private ff f482a;

    /* renamed from: a, reason: collision with other field name */
    private boolean f483a = fb.f466a;

    /* renamed from: b, reason: collision with other field name */
    private boolean f484b = true;
    private String c;
    private String d;
    private String e;

    public fc(Map<String, Integer> map, int i, String str, ff ffVar) {
        a(map, i, str, ffVar);
    }

    /* renamed from: a, reason: collision with other method in class */
    public int m503a() {
        return this.f481a;
    }

    public String b() {
        return this.e;
    }

    public String c() {
        if (this.d == null) {
            this.d = a();
        }
        return this.d;
    }

    public static final String a() {
        String str = b;
        return str != null ? str : y.m850a() ? "sandbox.xmpush.xiaomi.com" : y.b() ? "10.38.162.35" : "app.chat.xiaomi.net";
    }

    public void b(String str) {
        this.e = str;
    }

    public void c(String str) {
        this.d = str;
    }

    public static final void a(String str) {
        if (y.b()) {
            return;
        }
        b = str;
    }

    private void a(Map<String, Integer> map, int i, String str, ff ffVar) {
        this.f481a = i;
        this.c = str;
        this.f482a = ffVar;
    }

    public void a(boolean z) {
        this.f483a = z;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m504a() {
        return this.f483a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public byte[] mo505a() {
        return null;
    }
}
