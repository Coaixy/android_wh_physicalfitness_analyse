package com.tencent.smtt.sdk;

import android.os.HandlerThread;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
class o extends HandlerThread {

    /* renamed from: a, reason: collision with root package name */
    private static o f10210a;

    public o(String str) {
        super(str);
    }

    public static synchronized o a() {
        o oVar;
        synchronized (o.class) {
            try {
                if (f10210a == null) {
                    o oVar2 = new o("TbsHandlerThread");
                    f10210a = oVar2;
                    oVar2.start();
                }
                oVar = f10210a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oVar;
    }
}
