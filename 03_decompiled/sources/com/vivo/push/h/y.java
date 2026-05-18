package com.vivo.push.h;

import com.vivo.push.sdk.PushMessageCallback;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class y extends ab {
    public y(com.vivo.push.v vVar) {
        super(vVar);
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        int e = ((com.vivo.push.b.r) vVar).e();
        PushMessageCallback pushMessageCallback = ((ab) this).b;
        if (pushMessageCallback != null) {
            pushMessageCallback.onNotifyGuideDialogResult(e);
        }
    }
}
