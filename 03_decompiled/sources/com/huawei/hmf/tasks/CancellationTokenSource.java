package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.a.c;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class CancellationTokenSource {
    public c impl = new c();

    public void cancel() {
        this.impl.a();
    }

    public CancellationToken getToken() {
        return this.impl;
    }
}
