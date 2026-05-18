package com.jd.ad.sdk.bl.video.listener;

import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface OnVideoRenderListener {
    void onVideoRenderFailed(int i, String str);

    void onVideoRenderSuccess(View view);

    void updateMaterialMetaPreload(boolean z);

    void videoPlayerError(int i, int i2, int i3, int i4, String str);

    void videoPlayerStatusChanged(int i, int i2);
}
