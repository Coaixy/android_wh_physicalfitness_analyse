package com.opos.mobad.g.a.a;

import com.opos.mobad.c.a.d;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    private HashMap<Integer, d.a> f8269a = new HashMap<>();

    public j(List<d.a> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (d.a aVar : list) {
            this.f8269a.put(Integer.valueOf(aVar.m), aVar);
        }
    }

    private <T extends com.opos.mobad.ad.b> int a(int i, T t) {
        if (i == d.a.f8034a) {
            return t.e();
        }
        int e = t.e();
        if (e > 0) {
            return e;
        }
        com.opos.cmn.an.f.a.b("BiddingDispatchController", "bidding channel:" + i + "real fail, use default");
        d.a aVar = this.f8269a.get(Integer.valueOf(i));
        return aVar != null ? aVar.s : e;
    }

    public <T extends com.opos.mobad.ad.b> d.a a(Map<Integer, T> map) {
        T value;
        int i = 0;
        int i2 = -1;
        for (Map.Entry<Integer, T> entry : map.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null && value.d()) {
                int a2 = a(entry.getKey().intValue(), (int) value);
                if (a2 <= 0 && entry.getKey().intValue() != d.a.f8034a) {
                    com.opos.cmn.an.f.a.b("BiddingDispatchController", "biding with fail result" + entry.getKey());
                    return null;
                }
                if (i > a2) {
                    com.opos.cmn.an.f.a.b("BiddingDispatchController", "biding fail by compare:" + entry.getKey());
                } else if (i != a2) {
                    i2 = entry.getKey().intValue();
                    i = a2;
                } else if (entry.getKey().intValue() == d.a.f8034a) {
                    i2 = entry.getKey().intValue();
                }
            }
        }
        com.opos.cmn.an.f.a.b("BiddingDispatchController", "biding result:" + i2);
        if (i2 == -1) {
            return null;
        }
        a(i2, map);
        return this.f8269a.get(Integer.valueOf(i2));
    }

    private <T extends com.opos.mobad.ad.b> void a(int i, Map<Integer, T> map) {
        T value;
        int i2;
        for (Map.Entry<Integer, T> entry : map.entrySet()) {
            if (entry != null && (value = entry.getValue()) != null) {
                if (i == entry.getKey().intValue()) {
                    com.opos.cmn.an.f.a.b("BiddingDispatchController", "notify win " + entry.getKey());
                    value.b(0);
                } else {
                    int c = value.c();
                    if (c != 0) {
                        i2 = 2;
                        if (c != 1) {
                            if (c == 2) {
                                i2 = 1;
                            } else if (c != 6) {
                                i2 = 4;
                            }
                        }
                    } else {
                        i2 = 3;
                    }
                    com.opos.cmn.an.f.a.b("BiddingDispatchController", "notify loss " + entry.getKey() + ":" + i2);
                    value.a(i2, null, 0);
                }
            }
        }
    }
}
