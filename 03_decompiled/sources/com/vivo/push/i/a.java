package com.vivo.push.i;

import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static String[] f11666a = {"com.vivo.pushservice", "com.vivo.pushdemo.test", "com.vivo.sdk.test"};
    private ArrayList<String> b;

    /* renamed from: com.vivo.push.i.a$a, reason: collision with other inner class name */
    public static class C1161a {

        /* renamed from: a, reason: collision with root package name */
        private static a f11667a = new a(0);
    }

    private a() {
        this.b = null;
        this.b = new ArrayList<>();
    }

    public static a a() {
        return C1161a.f11667a;
    }

    public final boolean b() {
        ArrayList<String> arrayList = this.b;
        return (arrayList == null || arrayList.size() == 0) ? false : true;
    }

    public /* synthetic */ a(byte b) {
        this();
    }
}
