package com.opos.cmn.func.dl.base;

import com.opos.cmn.an.j.a;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static volatile com.opos.cmn.an.j.a f7442a;

    public static ThreadPoolExecutor a() {
        if (f7442a == null) {
            synchronized (b.class) {
                try {
                    if (f7442a == null) {
                        f7442a = new a.C0843a().b(1).a(1).a("single_tp_thread").c(0).a(new LinkedBlockingQueue()).a();
                    }
                } finally {
                }
            }
        }
        return f7442a;
    }
}
