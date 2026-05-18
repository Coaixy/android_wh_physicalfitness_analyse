package com.opos.exoplayer.core.drm;

import android.annotation.TargetApi;
import android.os.Looper;
import com.opos.exoplayer.core.drm.c;

@TargetApi(16)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface b<T extends c> {
    a<T> a(Looper looper, DrmInitData drmInitData);

    void a(a<T> aVar);

    boolean a(DrmInitData drmInitData);
}
