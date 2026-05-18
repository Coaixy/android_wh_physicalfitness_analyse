package com.tianmu.biz.utils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class o {
    public static boolean a() {
        return a("cn.admobiletop.adsuyi.adapter.admobile.ADSuyiIniter");
    }

    public static boolean b() {
        return a("cn.admobiletop.adsuyi.adapter.tianmu.ADSuyiIniter");
    }

    public static boolean c() {
        return a("com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram");
    }

    public static boolean a(String str) {
        try {
            Class.forName(str);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
