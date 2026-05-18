package com.jd.ad.sdk.nativead;

import android.view.View;
import androidx.annotation.Nullable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface JADNativeInteractionListener {
    void onClick(View view);

    void onClose(@Nullable View view);

    void onExposure();
}
