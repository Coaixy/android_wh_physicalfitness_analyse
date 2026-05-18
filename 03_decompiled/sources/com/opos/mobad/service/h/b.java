package com.opos.mobad.service.h;

import com.opos.cmn.i.o;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private String f8716a;
    private StringBuilder b = new StringBuilder();

    public b(String str) {
        this.f8716a = str;
    }

    public b a() {
        this.b.append(this.f8716a);
        return this;
    }

    public String toString() {
        return this.b.toString();
    }

    public b a(float f) {
        if (this.b.length() > 0) {
            this.b.append(this.f8716a);
        }
        this.b.append(f);
        return this;
    }

    public b a(int i) {
        if (this.b.length() > 0) {
            this.b.append(this.f8716a);
        }
        this.b.append(i);
        return this;
    }

    public b a(b bVar) {
        if (this.b.length() > 0) {
            this.b.append(this.f8716a);
        }
        this.b.append((CharSequence) bVar.b);
        return this;
    }

    public b a(String str) {
        if (this.b.length() > 0) {
            this.b.append(this.f8716a);
        }
        this.b.append(o.a(str));
        return this;
    }
}
