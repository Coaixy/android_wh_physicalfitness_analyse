package com.flyjingfish.android_aop_core.utils;

import android.os.Handler;
import android.os.Looper;
import com.flyjingfish.android_aop_annotation.utils.AndroidAOPDebugUtils;
import com.flyjingfish.android_aop_annotation.utils.HandlerUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
class AnnotationInit {
    static {
        final Handler handler = new Handler(Looper.getMainLooper());
        HandlerUtils.INSTANCE.setHandler(new HandlerUtils.Handler() { // from class: com.flyjingfish.android_aop_core.utils.OooO00o
            @Override // com.flyjingfish.android_aop_annotation.utils.HandlerUtils.Handler
            public final void post(Runnable runnable) {
                AnnotationInit.lambda$static$0(handler, runnable);
            }
        });
        AndroidAOPDebugUtils.INSTANCE.setApkDebug(DebugUtils.INSTANCE.isDebug());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(Handler handler, Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }
}
