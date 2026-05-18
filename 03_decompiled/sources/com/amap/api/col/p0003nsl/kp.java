package com.amap.api.col.p0003nsl;

import com.amap.api.col.p0003nsl.kn;
import com.amap.api.services.core.LatLonPoint;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
final class kp extends ko {

    /* renamed from: a, reason: collision with root package name */
    private double f2832a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        LatLonPoint f2833a;
        double b;

        public a(double d, double d2, double d3) {
            this.f2833a = null;
            this.b = 0.0d;
            this.f2833a = new LatLonPoint(d, d2);
            this.b = d3;
        }

        public final boolean a(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                LatLonPoint latLonPoint = this.f2833a;
                a aVar = (a) obj;
                if (latLonPoint == aVar.f2833a) {
                    return true;
                }
                if (latLonPoint != null && jo.a(latLonPoint, r3) <= aVar.b) {
                    return true;
                }
            }
            return false;
        }
    }

    public kp(String... strArr) {
        super(strArr);
        this.f2832a = 0.0d;
    }

    @Override // com.amap.api.col.p0003nsl.ko
    public final boolean a(LinkedHashMap<kn.b, Object> linkedHashMap, kn.b bVar) {
        String str;
        if (linkedHashMap != null && bVar != null) {
            if (bVar.b == null) {
                return super.a(linkedHashMap, bVar);
            }
            for (kn.b bVar2 : linkedHashMap.keySet()) {
                if (bVar2 != null && (str = bVar2.f2829a) != null && str.equals(bVar.f2829a)) {
                    Object obj = bVar2.b;
                    if ((obj instanceof a) && ((a) obj).a(bVar.b)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.amap.api.col.p0003nsl.ko
    public final Object b(LinkedHashMap<kn.b, Object> linkedHashMap, kn.b bVar) {
        String str;
        if (linkedHashMap != null && bVar != null) {
            if (bVar.b == null) {
                return super.b(linkedHashMap, bVar);
            }
            for (kn.b bVar2 : linkedHashMap.keySet()) {
                if (bVar2 != null && (str = bVar2.f2829a) != null && str.equals(bVar.f2829a)) {
                    Object obj = bVar2.b;
                    if ((obj instanceof a) && ((a) obj).a(bVar.b)) {
                        return linkedHashMap.get(bVar2);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.amap.api.col.p0003nsl.ko
    public final Object c(LinkedHashMap<kn.b, Object> linkedHashMap, kn.b bVar) {
        kn.b bVar2;
        String str;
        if (linkedHashMap != null && bVar != null) {
            if (bVar.b == null) {
                return super.c(linkedHashMap, bVar);
            }
            Iterator<kn.b> it = linkedHashMap.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    bVar2 = null;
                    break;
                }
                bVar2 = it.next();
                if (bVar2 != null && (str = bVar2.f2829a) != null && str.equals(bVar.f2829a)) {
                    Object obj = bVar2.b;
                    if ((obj instanceof a) && ((a) obj).a(bVar.b)) {
                        break;
                    }
                }
            }
            if (bVar2 != null) {
                return linkedHashMap.remove(bVar2);
            }
        }
        return null;
    }

    public final double a() {
        return this.f2832a;
    }

    @Override // com.amap.api.col.p0003nsl.ko
    public final void a(kn.a aVar) {
        super.a(aVar);
        if (aVar != null) {
            this.f2832a = aVar.d();
        }
    }
}
