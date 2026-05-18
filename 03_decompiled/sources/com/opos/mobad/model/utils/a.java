package com.opos.mobad.model.utils;

import android.os.SystemClock;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private Map<String, Long> f8546a = new ConcurrentHashMap();
    private Map<String, Integer> b = new ConcurrentHashMap();

    public void a(String str) {
        this.f8546a.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
    }

    public boolean b(String str) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Long l = this.f8546a.get(str);
        long longValue = l != null ? l.longValue() : 0L;
        Integer num = this.b.get(str);
        return elapsedRealtime >= longValue + ((long) (num != null ? num.intValue() : 0));
    }

    public void a(String str, int i) {
        this.b.put(str, Integer.valueOf(i));
    }
}
