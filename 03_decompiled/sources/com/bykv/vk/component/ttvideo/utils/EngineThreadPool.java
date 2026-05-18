package com.bykv.vk.component.ttvideo.utils;

import com.byazt.id.m;
import com.byazt.yo.k;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class EngineThreadPool {

    /* renamed from: a, reason: collision with root package name */
    private static ThreadPoolExecutor f3838a;

    public static ExecutorService a() {
        if (f3838a == null) {
            synchronized (EngineThreadPool.class) {
                try {
                    if (f3838a == null) {
                        k kVar = new k(5, 5, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new m("EngineThreadPool"));
                        f3838a = kVar;
                        kVar.allowCoreThreadTimeOut(true);
                    }
                } finally {
                }
            }
        }
        return f3838a;
    }

    public static void setExcutorInstance(ThreadPoolExecutor threadPoolExecutor) {
        synchronized (EngineThreadPool.class) {
            f3838a = threadPoolExecutor;
        }
    }
}
