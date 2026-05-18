package com.cmic.promopush.bean;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class b implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private String f4013a;
    private String b;
    private List<c> c;
    private String d;
    private boolean e;

    public b(String str, List<c> list, String str2) {
        this.f4013a = str;
        this.c = list;
        this.b = str2;
    }

    public String a() {
        List<c> list = this.c;
        String str = "";
        if (list != null && list.size() > 0) {
            for (int i = 0; i < this.c.size(); i++) {
                str = str + this.c.get(i).a();
                if (i != this.c.size() - 1) {
                    str = str + ",";
                }
            }
        }
        return str;
    }

    public String b() {
        StringBuilder sb = new StringBuilder();
        List<c> list = this.c;
        if (list != null && list.size() > 0) {
            for (c cVar : this.c) {
                if (!TextUtils.isEmpty(cVar.e())) {
                    if (!TextUtils.isEmpty(sb.toString())) {
                        sb.append(",");
                    }
                    sb.append(cVar.e());
                }
            }
        }
        return sb.toString();
    }

    public String c() {
        return this.f4013a;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.b;
    }

    public boolean f() {
        return this.e;
    }

    public boolean g() {
        List<c> list = this.c;
        if (list == null || list.size() <= 0) {
            return false;
        }
        return this.c.get(0).m();
    }
}
