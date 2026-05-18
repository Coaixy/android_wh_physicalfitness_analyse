package com.baidu.mobads.sdk.internal;

import android.app.Activity;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import java.util.HashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
class dd implements ViewTreeObserver.OnWindowFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ RelativeLayout f3600a;
    final /* synthetic */ cz b;

    public dd(cz czVar, RelativeLayout relativeLayout) {
        this.b = czVar;
        this.f3600a = relativeLayout;
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public void onWindowFocusChanged(boolean z) {
        if (z) {
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put("novel_activity", (Activity) this.b.i);
            hashMap.put("banner_container", this.f3600a);
            hashMap.put("entry", Integer.valueOf(this.b.G));
            hashMap.put("channelId", Integer.valueOf(this.b.H));
            hashMap.put("novel_id", this.b.I);
            hashMap.put("isnight", Boolean.valueOf(this.b.x()));
            this.b.a(cz.x, hashMap);
        }
    }
}
