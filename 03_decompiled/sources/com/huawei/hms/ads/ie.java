package com.huawei.hms.ads;

import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ie extends ip {
    public ie(ej ejVar, mg mgVar) {
        super(ejVar, mgVar);
    }

    @Override // com.huawei.hms.ads.ip
    public void V() {
        long longValue = ((Long) com.huawei.openalliance.ad.utils.be.Code(new Callable<Long>() { // from class: com.huawei.hms.ads.ie.1
            @Override // java.util.concurrent.Callable
            /* renamed from: Code, reason: merged with bridge method [inline-methods] */
            public Long call() {
                return Long.valueOf(ie.this.Code.c());
            }
        }, 300L)).longValue();
        int intValue = ((Integer) com.huawei.openalliance.ad.utils.be.Code(new Callable<Integer>() { // from class: com.huawei.hms.ads.ie.2
            @Override // java.util.concurrent.Callable
            /* renamed from: Code, reason: merged with bridge method [inline-methods] */
            public Integer call() {
                return Integer.valueOf(ie.this.Code.b());
            }
        }, 2000)).intValue();
        V(longValue);
        Code(intValue);
    }
}
