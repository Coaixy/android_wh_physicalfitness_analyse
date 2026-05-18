package com.miui.zeus.mimo.sdk;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a4 {
    public static volatile a4 b;

    /* renamed from: a, reason: collision with root package name */
    public Map<String, m3> f6545a = new ConcurrentHashMap();

    public static a4 a() {
        if (b == null) {
            synchronized (a4.class) {
                b = new a4();
            }
        }
        return b;
    }
}
