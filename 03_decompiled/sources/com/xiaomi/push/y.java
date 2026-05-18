package com.xiaomi.push;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    private static int f12433a;

    /* renamed from: a, reason: collision with other field name */
    public static final String f1080a;

    /* renamed from: a, reason: collision with other field name */
    public static boolean f1081a;

    static {
        int i;
        String str = ab.f12032a ? "ONEBOX" : "@SHIP.TO.2A2FE0D7@";
        f1080a = str;
        f1081a = false;
        f12433a = 1;
        if (str.equalsIgnoreCase("SANDBOX")) {
            i = 2;
        } else {
            if (!str.equalsIgnoreCase("ONEBOX")) {
                f12433a = 1;
                return;
            }
            i = 3;
        }
        f12433a = i;
    }

    public static int a() {
        return f12433a;
    }

    public static boolean b() {
        return f12433a == 3;
    }

    public static void a(int i) {
        f12433a = i;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m850a() {
        return f12433a == 2;
    }
}
