package com.getui.gs.f;

import com.getui.gs.b.e;
import com.getui.gs.d.a;
import com.getui.gs.h.b;
import com.getui.gs.ias.core.GsConfig;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class b extends a {
    private final a.EnumC0389a c;
    private final String d;
    private final String e;
    private final long f;
    private List<com.getui.gs.d.a> g;

    public b(a.EnumC0389a enumC0389a) {
        int a2;
        long eventForceUploadSize;
        this.c = enumC0389a;
        if (enumC0389a == a.EnumC0389a.TYPE_PROFILE) {
            this.d = "%s/sdk/v2/uud";
            this.e = "upload profile";
            a2 = com.getui.gs.c.a.a("sdk.ido.type14.forceUpload.size", 5);
            eventForceUploadSize = GsConfig.getProfileForceUploadSize();
        } else {
            if (enumC0389a != a.EnumC0389a.TYPE_NORMAL && enumC0389a != a.EnumC0389a.TYPE_DURATION) {
                throw new IllegalArgumentException("illegal type : ".concat(String.valueOf(enumC0389a)));
            }
            this.d = "%s/sdk/v2/ued";
            this.e = "upload event";
            a2 = com.getui.gs.c.a.a("sdk.ido.type13.forceUpload.size", 30);
            eventForceUploadSize = GsConfig.getEventForceUploadSize();
        }
        this.f = Math.max(eventForceUploadSize, a2);
    }

    private static String a(List<com.getui.gs.d.a> list, int i, int i2) {
        if (list == null || list.size() <= 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        while (i <= i2) {
            sb.append(list.get(i).f4578a);
            sb.append(",");
            i++;
        }
        return sb.deleteCharAt(sb.length() - 1).toString();
    }

    private long e() {
        a.EnumC0389a enumC0389a = this.c;
        if (enumC0389a == a.EnumC0389a.TYPE_PROFILE) {
            return com.getui.gs.ias.core.a.g();
        }
        if (enumC0389a == a.EnumC0389a.TYPE_NORMAL || enumC0389a == a.EnumC0389a.TYPE_DURATION) {
            return com.getui.gs.ias.core.a.f();
        }
        throw new IllegalArgumentException("illegal type : " + this.c);
    }

    @Override // com.getui.gs.f.a
    public final int b() {
        return com.getui.gs.c.a.a(this.c == a.EnumC0389a.TYPE_PROFILE ? "sdk.ido.type14.patch.size" : "sdk.ido.type13.patch.size", 20);
    }

    @Override // com.getui.gs.f.a
    public final boolean c() {
        e eVar;
        long a2;
        e eVar2;
        if (System.currentTimeMillis() - this.b >= e()) {
            return true;
        }
        if (this.c == a.EnumC0389a.TYPE_PROFILE) {
            eVar2 = e.a.f4572a;
            a2 = eVar2.b.c();
        } else {
            eVar = e.a.f4572a;
            a2 = eVar.b.a();
        }
        if (a2 >= this.f) {
            return true;
        }
        b.a.f4600a.f4599a.d(this + " upload task is waiting for interval : " + e());
        return false;
    }

    @Override // com.getui.gs.f.a
    public final int d() {
        e eVar;
        List<com.getui.gs.d.a> b;
        e eVar2;
        if (this.c == a.EnumC0389a.TYPE_PROFILE) {
            eVar2 = e.a.f4572a;
            b = eVar2.b.d();
        } else {
            eVar = e.a.f4572a;
            b = eVar.b.b();
        }
        this.g = b;
        List<com.getui.gs.d.a> list = this.g;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public final String toString() {
        return this.c == a.EnumC0389a.TYPE_PROFILE ? CommonConstant.SCOPE.SCOPE_ACCOUNT_PROFILE : "event";
    }

    @Override // com.getui.gs.f.a
    public final void a(int i, int i2) throws Throwable {
        e eVar;
        List<com.getui.gs.d.a> list = this.g;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.g.size();
        if (i < 0 || i2 > size - 1) {
            throw new IndexOutOfBoundsException();
        }
        com.getui.gs.e.c.a(this.c, this.d, this.e, this.g, i, i2);
        eVar = e.a.f4572a;
        eVar.b.a(a(this.g, i, i2));
        com.getui.gs.h.a.a(this + " upload patch success: size(" + ((i2 - i) + 1) + "), " + com.getui.gs.h.d.a(this.g, i, i2) + "， " + e());
    }
}
