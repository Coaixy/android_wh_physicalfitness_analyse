package com.hihonor.adsdk.common.f;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d extends Handler {
    public l hnadsa;

    public d(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public void dispatchMessage(@NonNull Message message) {
        try {
            super.dispatchMessage(message);
        } catch (Exception e) {
            l lVar = this.hnadsa;
            if (lVar != null) {
                lVar.hnadsa(e, (message == null || message.getCallback() == null) ? "" : message.getCallback().toString());
            }
        }
    }
}
