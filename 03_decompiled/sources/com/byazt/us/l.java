package com.byazt.us;

import android.content.Context;
import android.os.Looper;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface l {
    lg createTTLiveVideoPlayer(Context context, boolean z, long j, JSONObject jSONObject, Looper looper);

    lg createTTVideoPlayer(Context context, String str);

    st createVideoCacheDir();

    sl createVideoPreload();

    boolean isTTVideoOk();

    void openDebugLog(boolean z);

    void preloadTTVideo(Context context, String str, int i, String[] strArr, long[] jArr, boolean z);
}
