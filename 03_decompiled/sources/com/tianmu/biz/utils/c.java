package com.tianmu.biz.utils;

import com.baidu.mobads.sdk.api.IAdInterListener;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class c {
    public static int a() {
        return 0;
    }

    public static int b(int i) {
        return z.d() - (i * 2);
    }

    public static int a(int i) {
        return new Random().nextInt(z.d() - i);
    }

    public static int a(int i, int i2) {
        return (z.c() - i) - i2;
    }

    public static Map<String, Integer> a(int i, int i2, int i3, int i4) {
        HashMap hashMap = new HashMap();
        hashMap.put(IAdInterListener.AdReqParam.WIDTH, Integer.valueOf(i));
        hashMap.put("h", Integer.valueOf(i2));
        hashMap.put("l", Integer.valueOf(i3));
        hashMap.put("t", Integer.valueOf(i4));
        hashMap.put(com.kuaishou.weapon.p0.t.k, Integer.valueOf(i3 + i));
        hashMap.put("b", Integer.valueOf(i4 + i2));
        return hashMap;
    }

    public static Map<String, Integer> a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        HashMap hashMap = new HashMap();
        int i9 = (i2 - i6) - i8;
        int i10 = i4 + i2;
        hashMap.put(IAdInterListener.AdReqParam.WIDTH, Integer.valueOf((i - i5) - i7));
        hashMap.put("h", Integer.valueOf(i9));
        hashMap.put("l", Integer.valueOf(i5 + i3));
        hashMap.put("t", Integer.valueOf((i10 - i9) - i8));
        hashMap.put(com.kuaishou.weapon.p0.t.k, Integer.valueOf(i3 + i));
        hashMap.put("b", Integer.valueOf(i10 - i8));
        return hashMap;
    }
}
