package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IOAdEventListener;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class cv implements IOAdEventListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ cu f3591a;

    public cv(cu cuVar) {
        this.f3591a = cuVar;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEventListener
    public void run(IOAdEvent iOAdEvent) {
        if (iOAdEvent != null) {
            this.f3591a.c((Map<String, Object>) iOAdEvent.getData());
        }
    }
}
