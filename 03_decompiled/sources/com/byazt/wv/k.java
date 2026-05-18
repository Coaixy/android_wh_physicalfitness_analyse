package com.byazt.wv;

import android.os.Bundle;
import com.byazt.hd.ax;
import com.byazt.hv.ek;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

@com.byazt.od.st(st = {0, 1, 683, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k extends ek.st {
    public final com.byazt.ro.ix st;

    public k(com.byazt.ro.ix ixVar) {
        this.st = ixVar;
    }

    @Override // com.byazt.hv.ek
    public Bundle st(int i) {
        com.byazt.ro.ix ixVar = this.st;
        final Bundle bundle = new Bundle();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        if (ixVar != null) {
            ixVar.st(i, new com.byazt.ju.st() { // from class: com.byazt.wv.k.1
                @Override // com.byazt.ju.st
                public void st(Bundle bundle2) {
                    bundle.putAll(bundle2);
                    countDownLatch.countDown();
                }
            });
        }
        try {
            countDownLatch.await(10L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            ax.st(e);
        }
        return bundle;
    }
}
