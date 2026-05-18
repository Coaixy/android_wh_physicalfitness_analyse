package com.amap.api.maps.model;

import com.amap.api.col.p0003nsl.dh;
import com.autonavi.amap.mapcore.DPoint;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
final class a {

    /* renamed from: a, reason: collision with root package name */
    private final dh f3219a;
    private final int b;
    private List<WeightedLatLng> c;
    private List<a> d;

    public a(dh dhVar) {
        this(dhVar, 0);
    }

    public final void a(WeightedLatLng weightedLatLng) {
        DPoint point = weightedLatLng.getPoint();
        if (this.f3219a.a(point.x, point.y)) {
            a(point.x, point.y, weightedLatLng);
        }
    }

    private a(double d, double d2, double d3, double d4, int i) {
        this(new dh(d, d2, d3, d4), i);
    }

    private a(dh dhVar, int i) {
        this.d = null;
        this.f3219a = dhVar;
        this.b = i;
    }

    private void a(double d, double d2, WeightedLatLng weightedLatLng) {
        List<a> list = this.d;
        if (list != null) {
            dh dhVar = this.f3219a;
            if (d2 < dhVar.f) {
                if (d < dhVar.e) {
                    list.get(0).a(d, d2, weightedLatLng);
                    return;
                } else {
                    list.get(1).a(d, d2, weightedLatLng);
                    return;
                }
            }
            if (d < dhVar.e) {
                list.get(2).a(d, d2, weightedLatLng);
                return;
            } else {
                list.get(3).a(d, d2, weightedLatLng);
                return;
            }
        }
        if (this.c == null) {
            this.c = new ArrayList();
        }
        this.c.add(weightedLatLng);
        if (this.c.size() <= 50 || this.b >= 40) {
            return;
        }
        a();
    }

    private void a() {
        ArrayList arrayList = new ArrayList(4);
        this.d = arrayList;
        dh dhVar = this.f3219a;
        arrayList.add(new a(dhVar.f2536a, dhVar.e, dhVar.b, dhVar.f, this.b + 1));
        List<a> list = this.d;
        dh dhVar2 = this.f3219a;
        list.add(new a(dhVar2.e, dhVar2.c, dhVar2.b, dhVar2.f, this.b + 1));
        List<a> list2 = this.d;
        dh dhVar3 = this.f3219a;
        list2.add(new a(dhVar3.f2536a, dhVar3.e, dhVar3.f, dhVar3.d, this.b + 1));
        List<a> list3 = this.d;
        dh dhVar4 = this.f3219a;
        list3.add(new a(dhVar4.e, dhVar4.c, dhVar4.f, dhVar4.d, this.b + 1));
        List<WeightedLatLng> list4 = this.c;
        this.c = null;
        for (WeightedLatLng weightedLatLng : list4) {
            a(weightedLatLng.getPoint().x, weightedLatLng.getPoint().y, weightedLatLng);
        }
    }

    public final Collection<WeightedLatLng> a(dh dhVar) {
        ArrayList arrayList = new ArrayList();
        a(dhVar, arrayList);
        return arrayList;
    }

    private void a(dh dhVar, Collection<WeightedLatLng> collection) {
        if (this.f3219a.a(dhVar)) {
            List<a> list = this.d;
            if (list != null) {
                Iterator<a> it = list.iterator();
                while (it.hasNext()) {
                    it.next().a(dhVar, collection);
                }
            } else if (this.c != null) {
                if (dhVar.b(this.f3219a)) {
                    collection.addAll(this.c);
                    return;
                }
                for (WeightedLatLng weightedLatLng : this.c) {
                    if (dhVar.a(weightedLatLng.getPoint())) {
                        collection.add(weightedLatLng);
                    }
                }
            }
        }
    }
}
