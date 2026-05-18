package com.xiaomi.push;

import android.os.Bundle;
import com.acse.ottn.p3;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class fn extends fp {

    /* renamed from: a, reason: collision with root package name */
    private a f12209a;

    /* renamed from: a, reason: collision with other field name */
    private final Map<String, String> f496a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f12210a = new a(p3.f);
        public static final a b = new a(p3.h);
        public static final a c = new a("result");
        public static final a d = new a("error");
        public static final a e = new a("command");

        /* renamed from: a, reason: collision with other field name */
        private String f497a;

        private a(String str) {
            this.f497a = str;
        }

        public static a a(String str) {
            if (str == null) {
                return null;
            }
            String lowerCase = str.toLowerCase();
            a aVar = f12210a;
            if (aVar.toString().equals(lowerCase)) {
                return aVar;
            }
            a aVar2 = b;
            if (aVar2.toString().equals(lowerCase)) {
                return aVar2;
            }
            a aVar3 = d;
            if (aVar3.toString().equals(lowerCase)) {
                return aVar3;
            }
            a aVar4 = c;
            if (aVar4.toString().equals(lowerCase)) {
                return aVar4;
            }
            a aVar5 = e;
            if (aVar5.toString().equals(lowerCase)) {
                return aVar5;
            }
            return null;
        }

        public String toString() {
            return this.f497a;
        }
    }

    public fn() {
        this.f12209a = a.f12210a;
        this.f496a = new HashMap();
    }

    @Override // com.xiaomi.push.fp
    public Bundle a() {
        Bundle a2 = super.a();
        a aVar = this.f12209a;
        if (aVar != null) {
            a2.putString("ext_iq_type", aVar.toString());
        }
        return a2;
    }

    public String b() {
        return null;
    }

    public fn(Bundle bundle) {
        super(bundle);
        this.f12209a = a.f12210a;
        this.f496a = new HashMap();
        if (bundle.containsKey("ext_iq_type")) {
            this.f12209a = a.a(bundle.getString("ext_iq_type"));
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public a m513a() {
        return this.f12209a;
    }

    @Override // com.xiaomi.push.fp
    /* renamed from: a, reason: collision with other method in class */
    public String mo514a() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("<iq ");
        if (j() != null) {
            sb.append("id=\"" + j() + "\" ");
        }
        if (l() != null) {
            sb.append("to=\"");
            sb.append(fy.a(l()));
            sb.append("\" ");
        }
        if (m() != null) {
            sb.append("from=\"");
            sb.append(fy.a(m()));
            sb.append("\" ");
        }
        if (k() != null) {
            sb.append("chid=\"");
            sb.append(fy.a(k()));
            sb.append("\" ");
        }
        for (Map.Entry<String, String> entry : this.f496a.entrySet()) {
            sb.append(fy.a(entry.getKey()));
            sb.append("=\"");
            sb.append(fy.a(entry.getValue()));
            sb.append("\" ");
        }
        if (this.f12209a == null) {
            str = "type=\"get\">";
        } else {
            sb.append("type=\"");
            sb.append(m513a());
            str = "\">";
        }
        sb.append(str);
        String b = b();
        if (b != null) {
            sb.append(b);
        }
        sb.append(o());
        ft m515a = m515a();
        if (m515a != null) {
            sb.append(m515a.m518a());
        }
        sb.append("</iq>");
        return sb.toString();
    }

    public void a(a aVar) {
        if (aVar == null) {
            this.f12209a = a.f12210a;
        } else {
            this.f12209a = aVar;
        }
    }

    public synchronized void a(Map<String, String> map) {
        this.f496a.putAll(map);
    }
}
