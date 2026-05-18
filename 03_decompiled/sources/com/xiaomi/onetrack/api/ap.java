package com.xiaomi.onetrack.api;

import com.xiaomi.onetrack.OneTrack;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ap implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ao f11885a;

    public ap(ao aoVar) {
        this.f11885a = aoVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (OneTrack.isRestrictGetNetworkInfo()) {
            c.a().f();
        }
    }
}
