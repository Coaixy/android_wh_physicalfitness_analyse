package com.opos.exoplayer.core.drm;

import android.annotation.TargetApi;
import com.opos.exoplayer.core.drm.c;

@TargetApi(16)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface a<T extends c> {

    /* renamed from: com.opos.exoplayer.core.drm.a$a, reason: collision with other inner class name */
    public static class C0890a extends com.opos.exoplayer.core.i.b {
        @Override // com.opos.exoplayer.core.i.b
        public String a() {
            return "DrmSessionException";
        }
    }

    int a();

    C0890a b();

    T c();
}
