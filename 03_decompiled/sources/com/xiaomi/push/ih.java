package com.xiaomi.push;

import com.xiaomi.push.hx;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ih extends hx {
    private static int b = 10000;
    private static int c = 10000;
    private static int d = 10000;
    private static int e = 10485760;
    private static int f = 104857600;

    public static class a extends hx.a {
        public a() {
            super(false, true);
        }

        @Override // com.xiaomi.push.hx.a, com.xiaomi.push.id
        public ib a(il ilVar) {
            ih ihVar = new ih(ilVar, ((hx.a) this).f868a, this.b);
            int i = ((hx.a) this).f12274a;
            if (i != 0) {
                ihVar.b(i);
            }
            return ihVar;
        }

        public a(boolean z, boolean z2, int i) {
            super(z, z2, i);
        }
    }

    public ih(il ilVar, boolean z, boolean z2) {
        super(ilVar, z, z2);
    }

    @Override // com.xiaomi.push.hx, com.xiaomi.push.ib
    /* renamed from: a */
    public hz mo686a() {
        byte a2 = a();
        int mo683a = mo683a();
        if (mo683a <= c) {
            return new hz(a2, mo683a);
        }
        throw new ic(3, "Thrift list size " + mo683a + " out of range!");
    }

    @Override // com.xiaomi.push.hx, com.xiaomi.push.ib
    /* renamed from: a */
    public ia mo687a() {
        byte a2 = a();
        byte a3 = a();
        int mo683a = mo683a();
        if (mo683a <= b) {
            return new ia(a2, a3, mo683a);
        }
        throw new ic(3, "Thrift map size " + mo683a + " out of range!");
    }

    @Override // com.xiaomi.push.hx, com.xiaomi.push.ib
    /* renamed from: a */
    public Cif mo688a() {
        byte a2 = a();
        int mo683a = mo683a();
        if (mo683a <= d) {
            return new Cif(a2, mo683a);
        }
        throw new ic(3, "Thrift set size " + mo683a + " out of range!");
    }

    @Override // com.xiaomi.push.hx, com.xiaomi.push.ib
    /* renamed from: a */
    public String mo690a() {
        int mo683a = mo683a();
        if (mo683a > e) {
            throw new ic(3, "Thrift string size " + mo683a + " out of range!");
        }
        if (((ib) this).f12279a.b() < mo683a) {
            return a(mo683a);
        }
        try {
            String str = new String(((ib) this).f12279a.a(), ((ib) this).f12279a.a_(), mo683a, "UTF-8");
            ((ib) this).f12279a.a(mo683a);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new hv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.hx, com.xiaomi.push.ib
    /* renamed from: a */
    public ByteBuffer mo691a() {
        int mo683a = mo683a();
        if (mo683a > f) {
            throw new ic(3, "Thrift binary size " + mo683a + " out of range!");
        }
        c(mo683a);
        if (((ib) this).f12279a.b() >= mo683a) {
            ByteBuffer wrap = ByteBuffer.wrap(((ib) this).f12279a.a(), ((ib) this).f12279a.a_(), mo683a);
            ((ib) this).f12279a.a(mo683a);
            return wrap;
        }
        byte[] bArr = new byte[mo683a];
        ((ib) this).f12279a.b(bArr, 0, mo683a);
        return ByteBuffer.wrap(bArr);
    }
}
