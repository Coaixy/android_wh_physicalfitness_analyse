package com.umeng.analytics.pro;

import com.huawei.openalliance.ad.views.PPSLabelView;
import com.umeng.analytics.pro.cc;
import com.umeng.analytics.pro.cf;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public abstract class cf<T extends cf<?, ?>, F extends cc> implements bv<T, F> {
    private static final Map<Class<? extends dc>, dd> c;

    /* renamed from: a, reason: collision with root package name */
    protected Object f11244a;
    protected F b;

    public static class a extends de<cf> {
        private a() {
        }

        @Override // com.umeng.analytics.pro.dc
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cu cuVar, cf cfVar) throws cb {
            cfVar.b = null;
            cfVar.f11244a = null;
            cuVar.j();
            cp l = cuVar.l();
            Object a2 = cfVar.a(cuVar, l);
            cfVar.f11244a = a2;
            if (a2 != null) {
                cfVar.b = (F) cfVar.a(l.c);
            }
            cuVar.m();
            cuVar.l();
            cuVar.k();
        }

        @Override // com.umeng.analytics.pro.dc
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cu cuVar, cf cfVar) throws cb {
            if (cfVar.a() == null || cfVar.b() == null) {
                throw new cv("Cannot write a TUnion with no set value!");
            }
            cuVar.a(cfVar.d());
            cuVar.a(cfVar.c(cfVar.b));
            cfVar.a(cuVar);
            cuVar.c();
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

    public static class c extends df<cf> {
        private c() {
        }

        @Override // com.umeng.analytics.pro.dc
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void b(cu cuVar, cf cfVar) throws cb {
            cfVar.b = null;
            cfVar.f11244a = null;
            short v = cuVar.v();
            Object a2 = cfVar.a(cuVar, v);
            cfVar.f11244a = a2;
            if (a2 != null) {
                cfVar.b = (F) cfVar.a(v);
            }
        }

        @Override // com.umeng.analytics.pro.dc
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(cu cuVar, cf cfVar) throws cb {
            if (cfVar.a() == null || cfVar.b() == null) {
                throw new cv("Cannot write a TUnion with no set value!");
            }
            cuVar.a(cfVar.b.a());
            cfVar.b(cuVar);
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
        c = hashMap;
        hashMap.put(de.class, new b());
        hashMap.put(df.class, new d());
    }

    public cf() {
        this.b = null;
        this.f11244a = null;
    }

    private static Object a(Object obj) {
        return obj instanceof bv ? ((bv) obj).deepCopy() : obj instanceof ByteBuffer ? bw.d((ByteBuffer) obj) : obj instanceof List ? a((List) obj) : obj instanceof Set ? a((Set) obj) : obj instanceof Map ? a((Map<Object, Object>) obj) : obj;
    }

    public abstract F a(short s);

    public abstract Object a(cu cuVar, cp cpVar) throws cb;

    public abstract Object a(cu cuVar, short s) throws cb;

    public abstract void a(cu cuVar) throws cb;

    public Object b() {
        return this.f11244a;
    }

    public abstract void b(F f, Object obj) throws ClassCastException;

    public abstract void b(cu cuVar) throws cb;

    public abstract cp c(F f);

    public boolean c() {
        return this.b != null;
    }

    @Override // com.umeng.analytics.pro.bv
    public final void clear() {
        this.b = null;
        this.f11244a = null;
    }

    public abstract cz d();

    @Override // com.umeng.analytics.pro.bv
    public void read(cu cuVar) throws cb {
        c.get(cuVar.D()).b().b(cuVar, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(getClass().getSimpleName());
        sb.append(PPSLabelView.Code);
        if (a() != null) {
            Object b2 = b();
            sb.append(c(a()).f11257a);
            sb.append(":");
            if (b2 instanceof ByteBuffer) {
                bw.a((ByteBuffer) b2, sb);
            } else {
                sb.append(b2.toString());
            }
        }
        sb.append(">");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.bv
    public void write(cu cuVar) throws cb {
        c.get(cuVar.D()).b().a(cuVar, this);
    }

    public boolean b(F f) {
        return this.b == f;
    }

    public boolean b(int i) {
        return b((cf<T, F>) a((short) i));
    }

    public cf(F f, Object obj) {
        a((cf<T, F>) f, obj);
    }

    public cf(cf<T, F> cfVar) {
        if (cfVar.getClass().equals(getClass())) {
            this.b = cfVar.b;
            this.f11244a = a(cfVar.f11244a);
            return;
        }
        throw new ClassCastException();
    }

    private static Map a(Map<Object, Object> map) {
        HashMap hashMap = new HashMap();
        for (Map.Entry<Object, Object> entry : map.entrySet()) {
            hashMap.put(a(entry.getKey()), a(entry.getValue()));
        }
        return hashMap;
    }

    private static Set a(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(a(it.next()));
        }
        return hashSet;
    }

    private static List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public F a() {
        return this.b;
    }

    public Object a(F f) {
        if (f == this.b) {
            return b();
        }
        throw new IllegalArgumentException("Cannot get the value of field " + f + " because union's set field is " + this.b);
    }

    public Object a(int i) {
        return a((cf<T, F>) a((short) i));
    }

    public void a(F f, Object obj) {
        b(f, obj);
        this.b = f;
        this.f11244a = obj;
    }

    public void a(int i, Object obj) {
        a((cf<T, F>) a((short) i), obj);
    }
}
