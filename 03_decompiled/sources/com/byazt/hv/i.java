package com.byazt.hv;

import android.util.SparseArray;
import java.util.HashMap;

@com.byazt.od.st(st = {0, 1, 26, 171})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class i {
    public static final SparseArray<HashMap> st = new SparseArray<>();

    public static <T> T ix(String str, Class<T> cls) {
        HashMap hashMap;
        if (cls == null || str == null || (hashMap = st.get(cls.hashCode())) == null) {
            return null;
        }
        return (T) hashMap.remove(str);
    }

    public static <T> void st(String str, T t, Class cls) {
        if (t == null) {
            return;
        }
        int hashCode = cls.hashCode();
        SparseArray<HashMap> sparseArray = st;
        HashMap hashMap = sparseArray.get(hashCode);
        if (hashMap == null) {
            hashMap = new HashMap();
            sparseArray.put(hashCode, hashMap);
        }
        hashMap.put(str, t);
    }

    public static <T> void st(String str) {
        int size = st.size();
        for (int i = 0; i < size; i++) {
            SparseArray<HashMap> sparseArray = st;
            HashMap hashMap = sparseArray.get(sparseArray.keyAt(i));
            if (hashMap != null) {
                hashMap.remove(str);
            }
        }
    }

    public static <T> T st(String str, Class<T> cls) {
        HashMap hashMap;
        if (cls == null || str == null || (hashMap = st.get(cls.hashCode())) == null) {
            return null;
        }
        return (T) hashMap.get(str);
    }
}
