package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IOAdEventListener;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class da implements IOAdEventListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ cz f3597a;

    public da(cz czVar) {
        this.f3597a = czVar;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEventListener
    public void run(IOAdEvent iOAdEvent) {
        if (iOAdEvent != null) {
            this.f3597a.c((Map<String, Object>) iOAdEvent.getData());
        }
    }
}
