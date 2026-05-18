package com.opos.mobad.g.a.a;

import com.byazt.nnn.st;
import com.opos.mobad.ad.b;
import com.opos.mobad.ad.i;
import com.opos.mobad.c.a.d;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class t<T extends com.opos.mobad.ad.b, P extends com.opos.mobad.ad.i> extends i<T> implements q<T, P> {

    /* renamed from: a, reason: collision with root package name */
    final HashMap<Integer, List<P>> f8273a;
    final u d;

    public t(String str, int i, com.opos.mobad.g.a.c.a aVar, List<d.a> list, d.a aVar2, long j, int i2, com.opos.mobad.g.a.b.a<T> aVar3, b.a aVar4) {
        super(str, i, aVar, list, aVar2, j, i2, aVar3, aVar4);
        this.f8273a = new HashMap<>();
        this.d = new u(list);
    }

    private HashMap<Integer, List<P>> a(Map<Integer, List<P>> map, List<String> list) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        HashMap hashMap = new HashMap(map);
        st.C0236st c0236st = (HashMap<Integer, List<P>>) new HashMap();
        for (Map.Entry entry : hashMap.entrySet()) {
            Integer num = (Integer) entry.getKey();
            if (b(num.intValue(), list)) {
                c0236st.put(num, entry.getValue());
            }
        }
        return c0236st;
    }

    @Override // com.opos.mobad.g.a.a.i
    public d.a b(List<String> list) {
        HashMap<Integer, List<P>> a2 = a(this.f8273a, list);
        if (a2 == null || a2.size() <= 0) {
            return null;
        }
        return this.d.a(a2);
    }

    @Override // com.opos.mobad.g.a.a.i
    public boolean f(int i) {
        return this.f8273a.containsKey(Integer.valueOf(i));
    }

    @Override // com.opos.mobad.g.a.a.q
    public List<P> g() {
        return this.f8273a.remove(Integer.valueOf(i()));
    }
}
