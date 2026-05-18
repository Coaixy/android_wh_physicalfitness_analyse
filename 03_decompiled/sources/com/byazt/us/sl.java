package com.byazt.us;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface sl {

    public interface st {
        void cancel(ek ekVar, int i);

        void onVideoPreloadFail(ek ekVar, int i, String str);

        void onVideoPreloadSuccess(ek ekVar, int i);
    }

    void execVideoPreload(Context context, ek ekVar, st stVar);
}
