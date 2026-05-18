package com.hihonor.adsdk.base.dialog.installnotify;

import androidx.annotation.Keep;
import com.hihonor.adsdk.base.init.ActivateStyle;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public interface AdInstallNotify {
    void installNotifyClick(ActivateStyle activateStyle, int i);

    void installNotifyDismiss(ActivateStyle activateStyle, long j, int i, int i2);

    void installNotifyShow(ActivateStyle activateStyle);
}
