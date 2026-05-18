package com.byazt.fcy;

import com.byazt.np.m;
import com.byazt.ys.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 211, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class mi {
    public static boolean ix(int i) {
        return i == 0;
    }

    public static boolean l(int i) {
        return i == -100;
    }

    public static boolean st(int i) {
        return i >= -299 && i < -100;
    }

    public static List<m> ix(List<m> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (m mVar : list) {
            if (mVar != null && mVar.q() == 0) {
                arrayList.add(mVar);
            }
        }
        return arrayList;
    }

    public static List<m> l(List<m> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (m mVar : list) {
            if (mVar != null && (mVar.q() == 1 || mVar.q() == 3)) {
                arrayList.add(mVar);
            }
        }
        return arrayList;
    }

    public static boolean st(int i, List<Integer> list) {
        if (z.st(list) || i >= list.size() || list.get(i).intValue() <= 0) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (list.get(i2).intValue() > 0) {
                return false;
            }
        }
        return true;
    }

    public static int st(com.byazt.np.ix ixVar, m mVar) {
        if (ixVar == null || mVar == null) {
            return -999;
        }
        if (ixVar.t() && mVar.ut()) {
            return mVar.c();
        }
        return mVar.x();
    }

    public static int st(com.byazt.np.ix ixVar, com.byazt.esl.l lVar) {
        if (ixVar == null || lVar == null) {
            return -999;
        }
        if (ixVar.t() && lVar.nb()) {
            return lVar.qk();
        }
        return lVar.eg();
    }

    public static Map<Integer, List<m>> st(List<m> list, boolean z) {
        int x;
        HashMap hashMap = new HashMap();
        if (z.st(list)) {
            return hashMap;
        }
        for (int i = 0; i < list.size(); i++) {
            m mVar = list.get(i);
            if (mVar != null) {
                if (z && mVar.ut()) {
                    x = mVar.c();
                } else {
                    x = mVar.x();
                }
                List list2 = (List) hashMap.get(Integer.valueOf(x));
                if (list2 == null) {
                    list2 = new ArrayList();
                }
                list2.add(mVar);
                hashMap.put(Integer.valueOf(x), list2);
            }
        }
        return hashMap;
    }

    public static List<m> st(List<m> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (m mVar : list) {
            if (mVar != null && mVar.q() == 100) {
                arrayList.add(mVar);
            }
        }
        return arrayList;
    }
}
