package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.bs;
import com.umeng.analytics.pro.bv;
import com.umeng.analytics.pro.cb;
import com.umeng.analytics.pro.cc;
import com.umeng.analytics.pro.ch;
import com.umeng.analytics.pro.ci;
import com.umeng.analytics.pro.co;
import com.umeng.analytics.pro.cp;
import com.umeng.analytics.pro.cu;
import com.umeng.analytics.pro.cx;
import com.umeng.analytics.pro.cz;
import com.umeng.analytics.pro.da;
import com.umeng.analytics.pro.dc;
import com.umeng.analytics.pro.dd;
import com.umeng.analytics.pro.de;
import com.umeng.analytics.pro.df;
import com.umeng.analytics.pro.dg;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class e implements bv<e, EnumC1151e>, Serializable, Cloneable {
    public static final Map<EnumC1151e, ch> d;
    private static final long e = 7501688097813630241L;
    private static final cz f = new cz("ImprintValue");
    private static final cp g = new cp("value", (byte) 11, 1);
    private static final cp h = new cp("ts", (byte) 10, 2);
    private static final cp i = new cp("guid", (byte) 11, 3);
    private static final Map<Class<? extends dc>, dd> j;
    private static final int k = 0;

    /* renamed from: a, reason: collision with root package name */
    public String f11427a;
    public long b;
    public String c;
    private byte l;
    private EnumC1151e[] m;

    public static class a extends de<e> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.dc
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cu cuVar, e eVar) throws cb {
            cuVar.j();
            while (true) {
                cp l = cuVar.l();
                byte b = l.b;
                if (b == 0) {
                    cuVar.k();
                    eVar.k();
                    return;
                }
                short s = l.c;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            cx.a(cuVar, b);
                        } else if (b == 11) {
                            eVar.c = cuVar.z();
                            eVar.c(true);
                        } else {
                            cx.a(cuVar, b);
                        }
                    } else if (b == 10) {
                        eVar.b = cuVar.x();
                        eVar.b(true);
                    } else {
                        cx.a(cuVar, b);
                    }
                } else if (b == 11) {
                    eVar.f11427a = cuVar.z();
                    eVar.a(true);
                } else {
                    cx.a(cuVar, b);
                }
                cuVar.m();
            }
        }

        @Override // com.umeng.analytics.pro.dc
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cu cuVar, e eVar) throws cb {
            eVar.k();
            cuVar.a(e.f);
            if (eVar.f11427a != null && eVar.d()) {
                cuVar.a(e.g);
                cuVar.a(eVar.f11427a);
                cuVar.c();
            }
            if (eVar.g()) {
                cuVar.a(e.h);
                cuVar.a(eVar.b);
                cuVar.c();
            }
            if (eVar.c != null && eVar.j()) {
                cuVar.a(e.i);
                cuVar.a(eVar.c);
                cuVar.c();
            }
            cuVar.d();
            cuVar.b();
        }
    }

    public static class b implements dd {
        private b() {
        }

        @Override // com.umeng.analytics.pro.dd
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b() {
            return new a();
        }
    }

    public static class c extends df<e> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.dc
        public void a(cu cuVar, e eVar) throws cb {
            da daVar = (da) cuVar;
            BitSet bitSet = new BitSet();
            if (eVar.d()) {
                bitSet.set(0);
            }
            if (eVar.g()) {
                bitSet.set(1);
            }
            if (eVar.j()) {
                bitSet.set(2);
            }
            daVar.a(bitSet, 3);
            if (eVar.d()) {
                daVar.a(eVar.f11427a);
            }
            if (eVar.g()) {
                daVar.a(eVar.b);
            }
            if (eVar.j()) {
                daVar.a(eVar.c);
            }
        }

        @Override // com.umeng.analytics.pro.dc
        public void b(cu cuVar, e eVar) throws cb {
            da daVar = (da) cuVar;
            BitSet b = daVar.b(3);
            if (b.get(0)) {
                eVar.f11427a = daVar.z();
                eVar.a(true);
            }
            if (b.get(1)) {
                eVar.b = daVar.x();
                eVar.b(true);
            }
            if (b.get(2)) {
                eVar.c = daVar.z();
                eVar.c(true);
            }
        }
    }

    public static class d implements dd {
        private d() {
        }

        @Override // com.umeng.analytics.pro.dd
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b() {
            return new c();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        j = hashMap;
        hashMap.put(de.class, new b());
        hashMap.put(df.class, new d());
        EnumMap enumMap = new EnumMap(EnumC1151e.class);
        enumMap.put((EnumMap) EnumC1151e.VALUE, (EnumC1151e) new ch("value", (byte) 2, new ci((byte) 11)));
        enumMap.put((EnumMap) EnumC1151e.TS, (EnumC1151e) new ch("ts", (byte) 2, new ci((byte) 10)));
        enumMap.put((EnumMap) EnumC1151e.GUID, (EnumC1151e) new ch("guid", (byte) 2, new ci((byte) 11)));
        Map<EnumC1151e, ch> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        d = unmodifiableMap;
        ch.a(e.class, unmodifiableMap);
    }

    public e() {
        this.l = (byte) 0;
        this.m = new EnumC1151e[]{EnumC1151e.VALUE, EnumC1151e.TS, EnumC1151e.GUID};
    }

    @Override // com.umeng.analytics.pro.bv
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public e deepCopy() {
        return new e(this);
    }

    public String b() {
        return this.f11427a;
    }

    public void c() {
        this.f11427a = null;
    }

    @Override // com.umeng.analytics.pro.bv
    public void clear() {
        this.f11427a = null;
        b(false);
        this.b = 0L;
        this.c = null;
    }

    public boolean d() {
        return this.f11427a != null;
    }

    public long e() {
        return this.b;
    }

    public void f() {
        this.l = bs.b(this.l, 0);
    }

    public boolean g() {
        return bs.a(this.l, 0);
    }

    public String h() {
        return this.c;
    }

    public void i() {
        this.c = null;
    }

    public boolean j() {
        return this.c != null;
    }

    public void k() throws cb {
    }

    @Override // com.umeng.analytics.pro.bv
    public void read(cu cuVar) throws cb {
        j.get(cuVar.D()).b().b(cuVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ImprintValue(");
        if (d()) {
            sb.append("value:");
            String str = this.f11427a;
            if (str == null) {
                sb.append(com.igexin.push.core.b.m);
            } else {
                sb.append(str);
            }
            sb.append(", ");
        }
        sb.append("ts:");
        sb.append(this.b);
        sb.append(", ");
        sb.append("guid:");
        String str2 = this.c;
        if (str2 == null) {
            sb.append(com.igexin.push.core.b.m);
        } else {
            sb.append(str2);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.bv
    public void write(cu cuVar) throws cb {
        j.get(cuVar.D()).b().a(cuVar, this);
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.e$e, reason: collision with other inner class name */
    public enum EnumC1151e implements cc {
        VALUE(1, "value"),
        TS(2, "ts"),
        GUID(3, "guid");

        private static final Map<String, EnumC1151e> d = new HashMap();
        private final short e;
        private final String f;

        static {
            Iterator it = EnumSet.allOf(EnumC1151e.class).iterator();
            while (it.hasNext()) {
                EnumC1151e enumC1151e = (EnumC1151e) it.next();
                d.put(enumC1151e.b(), enumC1151e);
            }
        }

        EnumC1151e(short s, String str) {
            this.e = s;
            this.f = str;
        }

        public static EnumC1151e a(int i) {
            if (i == 1) {
                return VALUE;
            }
            if (i == 2) {
                return TS;
            }
            if (i != 3) {
                return null;
            }
            return GUID;
        }

        public static EnumC1151e b(int i) {
            EnumC1151e a2 = a(i);
            if (a2 != null) {
                return a2;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.cc
        public String b() {
            return this.f;
        }

        public static EnumC1151e a(String str) {
            return d.get(str);
        }

        @Override // com.umeng.analytics.pro.cc
        public short a() {
            return this.e;
        }
    }

    public e a(String str) {
        this.f11427a = str;
        return this;
    }

    public void b(boolean z) {
        this.l = bs.a(this.l, 0, z);
    }

    public void c(boolean z) {
        if (z) {
            return;
        }
        this.c = null;
    }

    public void a(boolean z) {
        if (z) {
            return;
        }
        this.f11427a = null;
    }

    public e b(String str) {
        this.c = str;
        return this;
    }

    public e(long j2, String str) {
        this();
        this.b = j2;
        b(true);
        this.c = str;
    }

    public e a(long j2) {
        this.b = j2;
        b(true);
        return this;
    }

    @Override // com.umeng.analytics.pro.bv
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EnumC1151e fieldForId(int i2) {
        return EnumC1151e.a(i2);
    }

    private void a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new co(new dg(objectOutputStream)));
        } catch (cb e2) {
            throw new IOException(e2.getMessage());
        }
    }

    public e(e eVar) {
        this.l = (byte) 0;
        this.m = new EnumC1151e[]{EnumC1151e.VALUE, EnumC1151e.TS, EnumC1151e.GUID};
        this.l = eVar.l;
        if (eVar.d()) {
            this.f11427a = eVar.f11427a;
        }
        this.b = eVar.b;
        if (eVar.j()) {
            this.c = eVar.c;
        }
    }

    private void a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.l = (byte) 0;
            read(new co(new dg(objectInputStream)));
        } catch (cb e2) {
            throw new IOException(e2.getMessage());
        }
    }
}
