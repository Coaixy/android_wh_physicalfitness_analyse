package com.xiaomi.push;

import android.os.Bundle;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class fr extends fp {

    /* renamed from: a, reason: collision with root package name */
    private int f12213a;

    /* renamed from: a, reason: collision with other field name */
    private a f505a;

    /* renamed from: a, reason: collision with other field name */
    private b f506a;
    private String b;

    public enum a {
        chat,
        available,
        away,
        xa,
        dnd
    }

    public enum b {
        available,
        unavailable,
        subscribe,
        subscribed,
        unsubscribe,
        unsubscribed,
        error,
        probe
    }

    public fr(Bundle bundle) {
        super(bundle);
        this.f506a = b.available;
        this.b = null;
        this.f12213a = Integer.MIN_VALUE;
        this.f505a = null;
        if (bundle.containsKey("ext_pres_type")) {
            this.f506a = b.valueOf(bundle.getString("ext_pres_type"));
        }
        if (bundle.containsKey("ext_pres_status")) {
            this.b = bundle.getString("ext_pres_status");
        }
        if (bundle.containsKey("ext_pres_prio")) {
            this.f12213a = bundle.getInt("ext_pres_prio");
        }
        if (bundle.containsKey("ext_pres_mode")) {
            this.f505a = a.valueOf(bundle.getString("ext_pres_mode"));
        }
    }

    @Override // com.xiaomi.push.fp
    public Bundle a() {
        Bundle a2 = super.a();
        b bVar = this.f506a;
        if (bVar != null) {
            a2.putString("ext_pres_type", bVar.toString());
        }
        String str = this.b;
        if (str != null) {
            a2.putString("ext_pres_status", str);
        }
        int i = this.f12213a;
        if (i != Integer.MIN_VALUE) {
            a2.putInt("ext_pres_prio", i);
        }
        a aVar = this.f505a;
        if (aVar != null && aVar != a.available) {
            a2.putString("ext_pres_mode", aVar.toString());
        }
        return a2;
    }

    public fr(b bVar) {
        this.f506a = b.available;
        this.b = null;
        this.f12213a = Integer.MIN_VALUE;
        this.f505a = null;
        a(bVar);
    }

    @Override // com.xiaomi.push.fp
    /* renamed from: a */
    public String mo514a() {
        StringBuilder sb = new StringBuilder();
        sb.append("<presence");
        if (p() != null) {
            sb.append(" xmlns=\"");
            sb.append(p());
            sb.append("\"");
        }
        if (j() != null) {
            sb.append(" id=\"");
            sb.append(j());
            sb.append("\"");
        }
        if (l() != null) {
            sb.append(" to=\"");
            sb.append(fy.a(l()));
            sb.append("\"");
        }
        if (m() != null) {
            sb.append(" from=\"");
            sb.append(fy.a(m()));
            sb.append("\"");
        }
        if (k() != null) {
            sb.append(" chid=\"");
            sb.append(fy.a(k()));
            sb.append("\"");
        }
        if (this.f506a != null) {
            sb.append(" type=\"");
            sb.append(this.f506a);
            sb.append("\"");
        }
        sb.append(">");
        if (this.b != null) {
            sb.append("<status>");
            sb.append(fy.a(this.b));
            sb.append("</status>");
        }
        if (this.f12213a != Integer.MIN_VALUE) {
            sb.append("<priority>");
            sb.append(this.f12213a);
            sb.append("</priority>");
        }
        a aVar = this.f505a;
        if (aVar != null && aVar != a.available) {
            sb.append("<show>");
            sb.append(this.f505a);
            sb.append("</show>");
        }
        sb.append(o());
        ft m515a = m515a();
        if (m515a != null) {
            sb.append(m515a.m518a());
        }
        sb.append("</presence>");
        return sb.toString();
    }

    public void a(int i) {
        if (i >= -128 && i <= 128) {
            this.f12213a = i;
            return;
        }
        throw new IllegalArgumentException("Priority value " + i + " is not valid. Valid range is -128 through 128.");
    }

    public void a(a aVar) {
        this.f505a = aVar;
    }

    public void a(b bVar) {
        if (bVar == null) {
            throw new NullPointerException("Type cannot be null");
        }
        this.f506a = bVar;
    }

    public void a(String str) {
        this.b = str;
    }
}
