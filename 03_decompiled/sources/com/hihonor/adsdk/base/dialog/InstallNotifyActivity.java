package com.hihonor.adsdk.base.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.Nullable;
import com.hihonor.adsdk.base.dialog.InstallNotifyActivity;
import com.hihonor.adsdk.base.init.ActivateStyle;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class InstallNotifyActivity extends com.hihonor.adsdk.base.widget.base.a {
    private static final String hnadse = "InstallNotifyActivity";

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsa(View view) {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "onAdsCreate start show", new Object[0]);
        if (isDestroyed()) {
            com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "activity is Destroyed", new Object[0]);
        } else {
            a.hnadsc().hnadsa(view, new PopupWindow.OnDismissListener() { // from class: gw
                @Override // android.widget.PopupWindow.OnDismissListener
                public final void onDismiss() {
                    InstallNotifyActivity.this.hnadsc();
                }
            }, String.valueOf(this));
        }
    }

    private native ActivateStyle hnadsb();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hnadsc() {
        com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "window onDismiss", new Object[0]);
        if (isDestroyed()) {
            return;
        }
        com.hihonor.adsdk.common.b.b.hnadsc(hnadse, "finish current activity", new Object[0]);
        finish();
    }

    private native void hnadsd();

    @Override // com.hihonor.adsdk.base.widget.base.a
    public native void hnadsb(@Nullable Bundle bundle);
}
