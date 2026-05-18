package com.opos.exoplayer.core.c.a;

import com.opos.exoplayer.core.i.p;
import com.opos.exoplayer.core.o;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
final class d extends b {
    private long b;

    public d() {
        super(null);
        this.b = -9223372036854775807L;
    }

    private static int b(p pVar) {
        return pVar.g();
    }

    private static Boolean c(p pVar) {
        return Boolean.valueOf(pVar.g() == 1);
    }

    private static Double d(p pVar) {
        return Double.valueOf(Double.longBitsToDouble(pVar.q()));
    }

    private static String e(p pVar) {
        int h = pVar.h();
        int d = pVar.d();
        pVar.d(h);
        return new String(pVar.f7840a, d, h);
    }

    private static ArrayList<Object> f(p pVar) {
        int u = pVar.u();
        ArrayList<Object> arrayList = new ArrayList<>(u);
        for (int i = 0; i < u; i++) {
            arrayList.add(a(pVar, b(pVar)));
        }
        return arrayList;
    }

    private static HashMap<String, Object> g(p pVar) {
        HashMap<String, Object> hashMap = new HashMap<>();
        while (true) {
            String e = e(pVar);
            int b = b(pVar);
            if (b == 9) {
                return hashMap;
            }
            hashMap.put(e, a(pVar, b));
        }
    }

    private static HashMap<String, Object> h(p pVar) {
        int u = pVar.u();
        HashMap<String, Object> hashMap = new HashMap<>(u);
        for (int i = 0; i < u; i++) {
            hashMap.put(e(pVar), a(pVar, b(pVar)));
        }
        return hashMap;
    }

    private static Date i(p pVar) {
        Date date = new Date((long) d(pVar).doubleValue());
        pVar.d(2);
        return date;
    }

    public long a() {
        return this.b;
    }

    private static Object a(p pVar, int i) {
        if (i == 8) {
            return h(pVar);
        }
        if (i == 10) {
            return f(pVar);
        }
        if (i == 11) {
            return i(pVar);
        }
        if (i == 0) {
            return d(pVar);
        }
        if (i == 1) {
            return c(pVar);
        }
        if (i == 2) {
            return e(pVar);
        }
        if (i != 3) {
            return null;
        }
        return g(pVar);
    }

    @Override // com.opos.exoplayer.core.c.a.b
    public void b(p pVar, long j) {
        if (b(pVar) != 2) {
            throw new o();
        }
        if ("onMetaData".equals(e(pVar)) && b(pVar) == 8) {
            HashMap<String, Object> h = h(pVar);
            if (h.containsKey("duration")) {
                double doubleValue = ((Double) h.get("duration")).doubleValue();
                if (doubleValue > 0.0d) {
                    this.b = (long) (doubleValue * 1000000.0d);
                }
            }
        }
    }

    @Override // com.opos.exoplayer.core.c.a.b
    public boolean a(p pVar) {
        return true;
    }
}
