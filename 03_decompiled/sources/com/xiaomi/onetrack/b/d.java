package com.xiaomi.onetrack.b;

import com.xiaomi.onetrack.b.a;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f11921a;
    public final /* synthetic */ a.b b;

    public d(a.b bVar, String str) {
        this.b = bVar;
        this.f11921a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConcurrentHashMap concurrentHashMap;
        a.b((List<String>) Arrays.asList(this.f11921a));
        concurrentHashMap = a.A;
        concurrentHashMap.put(this.f11921a, Boolean.FALSE);
    }
}
