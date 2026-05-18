package com.heytap.msp.mobad.api.params;

import android.content.Context;
import com.heytap.msp.mobad.api.listener.INativeAdvanceMediaListener;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public abstract class a implements INativeAdvanceData {

    /* renamed from: a, reason: collision with root package name */
    protected int f4886a = 0;
    protected int b = 0;

    @Override // com.heytap.msp.mobad.api.params.INativeAdvanceData
    public void bindMediaView(Context context, MediaView mediaView, INativeAdvanceMediaListener iNativeAdvanceMediaListener) {
        int i = this.f4886a;
        int i2 = this.b;
        if (i * i2 > 0) {
            mediaView.setWidthHeightRate(i, i2);
        }
    }
}
