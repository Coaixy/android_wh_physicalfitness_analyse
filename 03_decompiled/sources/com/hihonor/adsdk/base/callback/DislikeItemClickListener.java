package com.hihonor.adsdk.base.callback;

import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.base.bean.DislikeInfo;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface DislikeItemClickListener {
    void onCancel();

    void onFeedItemClick(int i, @Nullable DislikeInfo dislikeInfo, @Nullable View view);

    void onShow();
}
