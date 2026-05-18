package com.byazt.dt;

@com.byazt.od.st(st = {0, 1, 1320, 14})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class re {
    public static boolean eb(String str) {
        return !str.equals("PROPFIND");
    }

    public static boolean ix(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }

    public static boolean k(String str) {
        return str.equals("PROPFIND");
    }

    public static boolean l(String str) {
        return ix(str) || str.equals("OPTIONS") || str.equals("DELETE") || str.equals("PROPFIND") || str.equals("MKCOL") || str.equals("LOCK");
    }

    public static boolean st(String str) {
        return str.equals("POST") || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE") || str.equals("MOVE");
    }
}
