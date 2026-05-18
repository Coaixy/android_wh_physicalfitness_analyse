package com.opos.mobad.g.a;

import com.opos.mobad.c.a.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class h {
    private static int a(int i, float f) {
        com.opos.cmn.an.f.a.b("PriceCalculateTool", "getChannelPrice:" + i + "*" + f);
        return (int) (i * f);
    }

    public static int a(int i, com.opos.mobad.ad.b bVar, d.a aVar) {
        if (bVar == null) {
            com.opos.cmn.an.f.a.b("PriceCalculateTool", "ad is null");
            return -103;
        }
        if (i != d.a.f8034a && i != 1001) {
            if (aVar != null) {
                return a(bVar.f(), aVar);
            }
            com.opos.cmn.an.f.a.b("PriceCalculateTool", "entity is null");
            return -104;
        }
        com.opos.cmn.an.f.a.b("PriceCalculateTool", "channel union return price:" + bVar.f());
        return bVar.f();
    }

    public static int a(int i, com.opos.mobad.ad.d.h hVar, d.a aVar) {
        if (hVar == null) {
            com.opos.cmn.an.f.a.b("PriceCalculateTool", "ad is null");
            return -103;
        }
        if (i != d.a.f8034a && i != 1001) {
            if (aVar != null) {
                return a(hVar.f(), aVar);
            }
            com.opos.cmn.an.f.a.b("PriceCalculateTool", "entity is null");
            return -104;
        }
        com.opos.cmn.an.f.a.b("PriceCalculateTool", "channel union return price:" + hVar.f());
        return hVar.f();
    }

    private static int a(int i, d.a aVar) {
        int i2 = aVar.m;
        if (i2 == d.a.f8034a || i2 == 1001) {
            return i;
        }
        if (i > 0) {
            return a(i, aVar.a());
        }
        int i3 = aVar.s;
        if (i3 > 0) {
            return a(i3, aVar.a());
        }
        com.opos.cmn.an.f.a.b("PriceCalculateTool", "entity.ecpm:" + aVar.s);
        return -105;
    }

    public static int a(com.opos.mobad.ad.b bVar, d.a aVar) {
        if (bVar == null) {
            com.opos.cmn.an.f.a.b("PriceCalculateTool", "ad is null");
            return -103;
        }
        if (aVar != null) {
            return a(bVar.f(), aVar);
        }
        com.opos.cmn.an.f.a.b("PriceCalculateTool", "entity is null");
        return -104;
    }

    public static int a(com.opos.mobad.ad.d.p pVar, d.a aVar) {
        if (pVar == null || aVar == null) {
            return 0;
        }
        return a(pVar.f(), aVar);
    }
}
