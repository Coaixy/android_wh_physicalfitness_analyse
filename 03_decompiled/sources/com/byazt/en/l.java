package com.byazt.en;

import com.byazt.yo.k;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 572, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public static final TimeUnit st = TimeUnit.SECONDS;

    public static ExecutorService st() {
        k kVar = new k(1, 2, 30L, st, new LinkedBlockingQueue(), new st("default"));
        kVar.allowCoreThreadTimeOut(true);
        return kVar;
    }
}
