package com.getui.gs.f;

import com.getui.gs.b.e;
import com.getui.gs.e.g;
import com.getui.gs.g.e;
import com.getui.gs.h.b;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class d extends a {
    private final int c;
    private final String d;
    private final String e;
    private List<e> f;

    public d(int i) {
        String str;
        this.c = i;
        if (i == 8) {
            this.d = "%s/sdk/v2/bbt";
            str = "8";
        } else {
            if (i != 11) {
                throw new IllegalArgumentException("illegal type : ".concat(String.valueOf(i)));
            }
            this.d = "%s/sdk/v2/bgbt";
            str = "11";
        }
        this.e = str;
    }

    private static String a(List<e> list, int i, int i2) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i <= i2) {
            sb.append(list.get(i).f4592a);
            sb.append(",");
            i++;
        }
        return sb.deleteCharAt(sb.length() - 1).toString();
    }

    private long e() {
        int i = this.c;
        if (i == 8) {
            return com.getui.gs.ias.core.a.d();
        }
        if (i == 11) {
            return com.getui.gs.ias.core.a.e();
        }
        throw new IllegalArgumentException("illegal type : " + this.c);
    }

    @Override // com.getui.gs.f.a
    public final int b() {
        return com.getui.gs.c.a.a(this.c == 8 ? "sdk.ido.type8.patch.size" : "sdk.ido.type11.patch.size", 5);
    }

    @Override // com.getui.gs.f.a
    public final boolean c() {
        if (System.currentTimeMillis() - this.b >= e()) {
            return true;
        }
        b.a.f4600a.f4599a.d(this + " upload task is waiting for interval : " + e());
        return false;
    }

    @Override // com.getui.gs.f.a
    public final int d() {
        com.getui.gs.b.e eVar;
        eVar = e.a.f4572a;
        List<com.getui.gs.g.e> a2 = eVar.c.a(this.c);
        this.f = a2;
        if (a2 == null) {
            return 0;
        }
        return a2.size();
    }

    public final String toString() {
        return "type" + this.c;
    }

    @Override // com.getui.gs.f.a
    public final void a(int i, int i2) throws Throwable {
        com.getui.gs.b.e eVar;
        List<com.getui.gs.g.e> list = this.f;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.f.size();
        if (i < 0 || i2 > size - 1) {
            throw new IndexOutOfBoundsException();
        }
        g.a(this.c, this.d, this.e, this.f, i, i2);
        eVar = e.a.f4572a;
        eVar.c.a(a(this.f, i, i2));
        com.getui.gs.h.a.a(this + " upload patch success: size(" + ((i2 - i) + 1) + "), " + com.getui.gs.h.d.a(this.f, i, i2) + "， " + e());
    }
}
