package com.xiaomi.push;

import android.util.Pair;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class dz {

    /* renamed from: a, reason: collision with root package name */
    private static Vector<Pair<String, Long>> f12164a = new Vector<>();

    /* renamed from: a, reason: collision with other field name */
    private static ConcurrentHashMap<String, Long> f388a = new ConcurrentHashMap<>();

    public static String a() {
        StringBuilder sb = new StringBuilder();
        synchronized (f12164a) {
            for (int i = 0; i < f12164a.size(); i++) {
                try {
                    Pair<String, Long> elementAt = f12164a.elementAt(i);
                    sb.append((String) elementAt.first);
                    sb.append(":");
                    sb.append(elementAt.second);
                    if (i < f12164a.size() - 1) {
                        sb.append(";");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            f12164a.clear();
        }
        return sb.toString();
    }
}
