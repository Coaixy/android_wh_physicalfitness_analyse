package com.opos.exoplayer.core.drm;

import android.annotation.TargetApi;
import android.media.MediaCrypto;

@TargetApi(16)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d implements c {

    /* renamed from: a, reason: collision with root package name */
    private final MediaCrypto f7713a;
    private final boolean b;

    public MediaCrypto a() {
        return this.f7713a;
    }

    public boolean a(String str) {
        return !this.b && this.f7713a.requiresSecureDecoderComponent(str);
    }
}
