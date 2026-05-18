package com.huawei.hms.hwid;

import java.util.HashSet;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ar {

    /* renamed from: a, reason: collision with root package name */
    private static final Set<Integer> f5616a;

    static {
        HashSet hashSet = new HashSet();
        f5616a = hashSet;
        hashSet.add(0);
    }

    public static int a(int i) {
        return f5616a.contains(Integer.valueOf(i)) ? 0 : 1;
    }
}
