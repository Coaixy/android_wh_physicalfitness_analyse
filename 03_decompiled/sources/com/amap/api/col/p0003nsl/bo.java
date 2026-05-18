package com.amap.api.col.p0003nsl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class bo {

    /* renamed from: a, reason: collision with root package name */
    private static volatile bo f2493a;
    private static oe b;
    private Context c;

    private bo(Context context) {
        this.c = context;
        b = b(context);
    }

    public static bo a(Context context) {
        if (f2493a == null) {
            synchronized (bo.class) {
                try {
                    if (f2493a == null) {
                        f2493a = new bo(context);
                    }
                } finally {
                }
            }
        }
        return f2493a;
    }

    private static oe b(Context context) {
        try {
            return new oe(context, bn.a());
        } catch (Throwable th) {
            nv.c(th, "OfflineDB", "getDB");
            th.printStackTrace();
            return null;
        }
    }

    public final synchronized void c(String str) {
        if (b()) {
            b.a(bm.e(str), bm.class);
            b.a(bl.a(str), bl.class);
            b.a(bk.a(str), bk.class);
        }
    }

    public final synchronized String d(String str) {
        if (!b()) {
            return null;
        }
        List b2 = b.b(bm.f(str), bm.class);
        return b2.size() > 0 ? ((bm) b2.get(0)).d() : null;
    }

    private boolean b() {
        if (b == null) {
            b = b(this.c);
        }
        return b != null;
    }

    public final ArrayList<bj> a() {
        ArrayList<bj> arrayList = new ArrayList<>();
        if (!b()) {
            return arrayList;
        }
        Iterator it = b.b("", bj.class).iterator();
        while (it.hasNext()) {
            arrayList.add((bj) it.next());
        }
        return arrayList;
    }

    public final synchronized List<String> b(String str) {
        ArrayList arrayList = new ArrayList();
        if (!b()) {
            return arrayList;
        }
        arrayList.addAll(a((List<bl>) b.b(bl.a(str), bl.class)));
        return arrayList;
    }

    public final synchronized bj a(String str) {
        if (!b()) {
            return null;
        }
        List b2 = b.b(bm.e(str), bj.class);
        if (b2.size() <= 0) {
            return null;
        }
        return (bj) b2.get(0);
    }

    public final synchronized void b(bj bjVar) {
        if (b()) {
            b.a(bm.f(bjVar.h()), bm.class);
            b.a(bl.a(bjVar.e()), bl.class);
            b.a(bk.a(bjVar.e()), bk.class);
        }
    }

    public final synchronized void a(bj bjVar) {
        if (b()) {
            b.a(bjVar, bm.f(bjVar.h()));
            a(bjVar.e(), bjVar.a());
        }
    }

    private static void a(String str, String str2) {
        if (str2 == null || str2.length() <= 0) {
            return;
        }
        String a2 = bl.a(str);
        if (b.b(a2, bl.class).size() > 0) {
            b.a(a2, bl.class);
        }
        String[] split = str2.split(";");
        ArrayList arrayList = new ArrayList();
        for (String str3 : split) {
            arrayList.add(new bl(str, str3));
        }
        b.a((List) arrayList);
    }

    private static List<String> a(List<bl> list) {
        ArrayList arrayList = new ArrayList();
        if (list.size() > 0) {
            Iterator<bl> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().a());
            }
        }
        return arrayList;
    }

    public final void a(String str, int i, long j, long j2, long j3) {
        if (b()) {
            a(str, i, j, new long[]{j2, 0, 0, 0, 0}, new long[]{j3, 0, 0, 0, 0});
        }
    }

    private synchronized void a(String str, int i, long j, long[] jArr, long[] jArr2) {
        if (b()) {
            b.a(new bk(str, j, i, jArr[0], jArr2[0]), bk.a(str));
        }
    }
}
