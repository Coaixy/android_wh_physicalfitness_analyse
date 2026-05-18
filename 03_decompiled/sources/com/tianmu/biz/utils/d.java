package com.tianmu.biz.utils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class d {
    public static boolean a(com.tianmu.c.b.b.a aVar) {
        return (b(aVar) || aVar.getListener() == null) ? false : true;
    }

    public static boolean b(com.tianmu.c.b.b.a aVar) {
        return aVar == null || aVar.isReleased();
    }
}
