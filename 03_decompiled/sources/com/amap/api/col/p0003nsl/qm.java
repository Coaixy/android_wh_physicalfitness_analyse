package com.amap.api.col.p0003nsl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class qm {
    private rq b;

    /* renamed from: a, reason: collision with root package name */
    private List<rr> f3117a = new ArrayList();
    private ArrayList<rr> c = new ArrayList<>();

    private boolean b(rq rqVar, List<rr> list, boolean z, long j, long j2) {
        if (!z || !a(rqVar, j, j2) || list == null || list.size() <= 0) {
            return false;
        }
        if (this.b == null) {
            return true;
        }
        boolean a2 = a(rqVar);
        return !a2 ? true ^ a(list, this.f3117a) : a2;
    }

    public final List<rr> a(rq rqVar, List<rr> list, boolean z, long j, long j2) {
        if (!b(rqVar, list, z, j, j2)) {
            return null;
        }
        b(this.c, list);
        this.f3117a.clear();
        this.f3117a.addAll(list);
        this.b = rqVar;
        return this.c;
    }

    private void b(List<rr> list, List<rr> list2) {
        list.clear();
        if (list2 != null) {
            List<rr> b = b(a(list2));
            int size = b.size();
            if (size > 40) {
                size = 40;
            }
            for (int i = 0; i < size; i++) {
                list.add(b.get(i));
            }
        }
    }

    private static boolean a(rq rqVar, long j, long j2) {
        return j > 0 && j2 - j < ((long) ((rqVar.g > 10.0f ? 1 : (rqVar.g == 10.0f ? 0 : -1)) >= 0 ? 2000 : 3500));
    }

    private boolean a(rq rqVar) {
        float f = rqVar.g;
        float f2 = 10.0f;
        if (f > 10.0f) {
            f2 = 200.0f;
        } else if (f > 2.0f) {
            f2 = 50.0f;
        }
        return rqVar.a(this.b) > ((double) f2);
    }

    private static boolean a(List<rr> list, List<rr> list2) {
        if (list != null && list2 != null) {
            int size = list.size();
            int size2 = list2.size();
            int i = size + size2;
            if (size <= size2) {
                list2 = list;
                list = list2;
            }
            HashMap hashMap = new HashMap(list.size());
            Iterator<rr> it = list.iterator();
            while (it.hasNext()) {
                hashMap.put(Long.valueOf(it.next().f3129a), 1);
            }
            Iterator<rr> it2 = list2.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                if (((Integer) hashMap.get(Long.valueOf(it2.next().f3129a))) != null) {
                    i2++;
                }
            }
            if (i2 * 2.0d >= i * 0.5d) {
                return true;
            }
        }
        return false;
    }

    private List<rr> b(List<rr> list) {
        Collections.sort(list, new Comparator<rr>() { // from class: com.amap.api.col.3nsl.qm.1
            private static int a(rr rrVar, rr rrVar2) {
                return rrVar2.c - rrVar.c;
            }

            @Override // java.util.Comparator
            public final /* synthetic */ int compare(rr rrVar, rr rrVar2) {
                return a(rrVar, rrVar2);
            }
        });
        return list;
    }

    private static List<rr> a(List<rr> list) {
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            rr rrVar = list.get(i);
            hashMap.put(Integer.valueOf(rrVar.c), rrVar);
        }
        arrayList.addAll(hashMap.values());
        return arrayList;
    }
}
