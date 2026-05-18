package com.igexin.push.core.b;

import com.igexin.push.core.d;
import com.igexin.push.extension.mod.BaseActionBean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class s extends BaseActionBean {

    /* renamed from: a, reason: collision with root package name */
    public String f6112a;
    public boolean b;
    public boolean c;
    public String d;

    private String b() {
        return this.f6112a;
    }

    private boolean c() {
        return this.b;
    }

    private void d() {
        this.b = true;
    }

    private boolean e() {
        return this.c;
    }

    private void f() {
        this.c = true;
    }

    private String g() {
        return this.d;
    }

    public final String a() {
        StringBuilder sb;
        String str;
        StringBuilder sb2;
        String str2;
        String str3 = this.f6112a;
        if (this.b) {
            if (str3.indexOf("?") > 0) {
                sb2 = new StringBuilder();
                sb2.append(str3);
                str2 = "&cid=";
            } else {
                sb2 = new StringBuilder();
                sb2.append(str3);
                str2 = "?cid=";
            }
            sb2.append(str2);
            sb2.append(com.igexin.push.core.e.A);
            str3 = sb2.toString();
        }
        if (!this.c) {
            return str3;
        }
        com.igexin.push.core.d unused = d.a.f6125a;
        String h = com.igexin.push.core.d.h();
        if (h == null) {
            return str3;
        }
        if (str3.indexOf("?") > 0) {
            sb = new StringBuilder();
            sb.append(str3);
            str = "&nettype=";
        } else {
            sb = new StringBuilder();
            sb.append(str3);
            str = "?nettype=";
        }
        sb.append(str);
        sb.append(h);
        return sb.toString();
    }

    private void a(String str) {
        this.f6112a = str;
    }

    private void b(String str) {
        this.d = str;
    }
}
