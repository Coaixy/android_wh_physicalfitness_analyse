package com.tianmu.biz.utils;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: com.tianmu.biz.utils.a$a, reason: collision with other inner class name */
    public static class C1045a {

        /* renamed from: a, reason: collision with root package name */
        private final int[] f10378a;

        public C1045a(int i) {
            this.f10378a = new int[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.f10378a[i2] = i2;
            }
        }

        public int a(int i) {
            int[] iArr = this.f10378a;
            int i2 = iArr[i];
            if (i2 != i) {
                iArr[i] = a(i2);
            }
            return this.f10378a[i];
        }

        public void a(int i, int i2) {
            int a2 = a(i);
            int a3 = a(i2);
            if (a2 != a3) {
                this.f10378a[a3] = a2;
            }
        }
    }

    public static List<com.tianmu.c.h.d.a> a(List<com.tianmu.c.h.d.a> list) {
        JSONObject jSONObject;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (com.tianmu.c.h.d.a aVar : list) {
            if (aVar.g()) {
                arrayList2.add(aVar);
            } else {
                arrayList.add(aVar);
            }
            if (aVar.f()) {
                arrayList3.add(aVar);
            }
        }
        HashMap hashMap = new HashMap();
        for (int i = 0; i < arrayList2.size(); i++) {
            try {
                jSONObject = new JSONObject(((com.tianmu.c.h.d.a) arrayList2.get(i)).h());
            } catch (Exception e) {
                e.printStackTrace();
                jSONObject = null;
            }
            for (Map.Entry<String, String> entry : a(jSONObject).entrySet()) {
                String str = entry.getKey() + ContainerUtils.KEY_VALUE_DELIMITER + entry.getValue();
                if (!hashMap.containsKey(str)) {
                    hashMap.put(str, new HashSet());
                }
                ((Set) hashMap.get(str)).add(Integer.valueOf(i));
            }
        }
        C1045a c1045a = new C1045a(arrayList2.size());
        Iterator it = hashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Set set = (Set) it.next();
            if (set.size() >= 2) {
                Integer[] numArr = (Integer[]) set.toArray(new Integer[0]);
                int intValue = numArr[0].intValue();
                for (int i2 = 1; i2 < numArr.length; i2++) {
                    c1045a.a(intValue, numArr[i2].intValue());
                }
            }
        }
        HashMap hashMap2 = new HashMap();
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            int a2 = c1045a.a(i3);
            if (!hashMap2.containsKey(Integer.valueOf(a2))) {
                hashMap2.put(Integer.valueOf(a2), new ArrayList());
            }
            ((List) hashMap2.get(Integer.valueOf(a2))).add(arrayList2.get(i3));
        }
        ArrayList arrayList4 = new ArrayList();
        for (List list2 : hashMap2.values()) {
            for (int i4 = 0; i4 < list2.size() - 1; i4++) {
                int i5 = 0;
                while (i5 < (list2.size() - 1) - i4) {
                    com.tianmu.c.h.d.a aVar2 = (com.tianmu.c.h.d.a) list2.get(i5);
                    int i6 = i5 + 1;
                    com.tianmu.c.h.d.a aVar3 = (com.tianmu.c.h.d.a) list2.get(i6);
                    if (aVar2.c() < aVar3.c() || (aVar2.c() == aVar3.c() && aVar2.b().compareTo(aVar3.b()) > 0)) {
                        list2.set(i5, aVar3);
                        list2.set(i6, aVar2);
                    }
                    i5 = i6;
                }
            }
            if (!list2.isEmpty()) {
                arrayList4.add(list2.get(0));
            }
        }
        for (int i7 = 0; i7 < arrayList.size() - 1; i7++) {
            int i8 = 0;
            while (i8 < (arrayList.size() - 1) - i7) {
                com.tianmu.c.h.d.a aVar4 = (com.tianmu.c.h.d.a) arrayList.get(i8);
                int i9 = i8 + 1;
                com.tianmu.c.h.d.a aVar5 = (com.tianmu.c.h.d.a) arrayList.get(i9);
                if (aVar4.c() < aVar5.c()) {
                    arrayList.set(i8, aVar5);
                    arrayList.set(i9, aVar4);
                }
                i8 = i9;
            }
        }
        for (int i10 = 0; i10 < arrayList4.size() - 1; i10++) {
            int i11 = 0;
            while (i11 < (arrayList4.size() - 1) - i10) {
                com.tianmu.c.h.d.a aVar6 = (com.tianmu.c.h.d.a) arrayList4.get(i11);
                int i12 = i11 + 1;
                com.tianmu.c.h.d.a aVar7 = (com.tianmu.c.h.d.a) arrayList4.get(i12);
                if (aVar6.c() < aVar7.c()) {
                    arrayList4.set(i11, aVar7);
                    arrayList4.set(i12, aVar6);
                }
                i11 = i12;
            }
        }
        int min = Math.min(5, arrayList4.size());
        ArrayList arrayList5 = new ArrayList();
        for (int i13 = 0; i13 < min; i13++) {
            arrayList5.add(arrayList4.get(i13));
        }
        if (arrayList.size() > 0) {
            arrayList5.add(arrayList.get(0));
        }
        if (arrayList3.size() > 0) {
            if (arrayList5.size() > 0) {
                for (int i14 = 0; i14 < arrayList5.size(); i14++) {
                    if (arrayList5.get(i14) != null && ((com.tianmu.c.h.d.a) arrayList5.get(i14)).f()) {
                        break;
                    }
                }
            }
            for (int i15 = 0; i15 < arrayList3.size() - 1; i15++) {
                int i16 = 0;
                while (i16 < (arrayList3.size() - 1) - i15) {
                    com.tianmu.c.h.d.a aVar8 = (com.tianmu.c.h.d.a) arrayList3.get(i16);
                    int i17 = i16 + 1;
                    com.tianmu.c.h.d.a aVar9 = (com.tianmu.c.h.d.a) arrayList3.get(i17);
                    if (aVar8.c() < aVar9.c()) {
                        arrayList3.set(i16, aVar9);
                        arrayList3.set(i17, aVar8);
                    }
                    i16 = i17;
                }
            }
            arrayList5.add(arrayList3.get(0));
        }
        return arrayList5;
    }

    public static Map<String, String> a(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object opt = jSONObject.opt(next);
                hashMap.put(next, opt != null ? opt.toString() : null);
            }
        }
        return hashMap;
    }
}
