package com.byazt.ys;

import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.hihonor.adsdk.base.g.j.e.a;
import com.tencent.smtt.sdk.TbsListener;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 999, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public static volatile dm l;
    public volatile String st = "";
    public volatile ExecutorService ix = com.byazt.orw.eb.st(a.hnadsv, 2, new RejectedExecutionHandler() { // from class: com.byazt.ys.dm.1
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        }
    });

    @com.byazt.od.st(st = {0, 1, 999, 109})
    public class st implements Callable<String> {
        private st() {
        }

        @Override // java.util.concurrent.Callable
        public String call() throws Exception {
            long currentTimeMillis = System.currentTimeMillis();
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(com.byazt.cm.ix.getContext());
                if (advertisingIdInfo != null) {
                    String id = advertisingIdInfo.getId();
                    com.byazt.orw.ix.st("gaid-", "getAdvertisingId: ".concat(String.valueOf(id)));
                    dm.ix(id);
                }
            } catch (Throwable unused) {
            }
            try {
                AdvertisingIdClient.Info advertisingIdInfo2 = AdvertisingIdClient.getAdvertisingIdInfo(com.byazt.cm.ix.getContext());
                if (advertisingIdInfo2 != null) {
                    dm.this.st = advertisingIdInfo2.getId();
                    advertisingIdInfo2.isLimitAdTrackingEnabled();
                }
            } catch (Throwable unused2) {
            }
            com.byazt.orw.ix.st("AdvertisingIdHelper", "mGAId:" + dm.this.st + " , get gaid consume time :" + (System.currentTimeMillis() - currentTimeMillis));
            return dm.this.st;
        }
    }

    private dm() {
    }

    public String ix() {
        try {
            this.st = qj.st("tt_device_info", com.byazt.cm.ix.getContext()).ix(a.hnadsv, "");
            com.byazt.orw.ix.st(a.hnadsv, "--==-- getGAIdTimeOut-mGAId = " + this.st);
            if (TextUtils.isEmpty(this.st)) {
                synchronized (this) {
                    try {
                        if (this.ix != null) {
                            FutureTask futureTask = new FutureTask(new st());
                            this.ix.execute(futureTask);
                            this.st = (String) futureTask.get(1L, TimeUnit.MICROSECONDS);
                            if (!TextUtils.isEmpty(this.st)) {
                                this.ix.shutdown();
                                this.ix = null;
                            }
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return this.st;
    }

    public synchronized void l() {
        try {
            this.st = qj.st("tt_device_info", com.byazt.cm.ix.getContext()).ix(a.hnadsv, "");
            com.byazt.orw.ix.st(a.hnadsv, "--==-- initGAIdByAsyc-mGAId = " + this.st);
            if (TextUtils.isEmpty(this.st) && this.ix != null) {
                this.ix.execute(new FutureTask(new st()));
            }
        } catch (Throwable unused) {
        }
    }

    public static dm st() {
        if (l == null) {
            synchronized (dm.class) {
                try {
                    if (l == null) {
                        l = new dm();
                    }
                } finally {
                }
            }
        }
        return l;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        qj.st("tt_device_info", com.byazt.cm.ix.getContext()).st(a.hnadsv, str);
    }
}
