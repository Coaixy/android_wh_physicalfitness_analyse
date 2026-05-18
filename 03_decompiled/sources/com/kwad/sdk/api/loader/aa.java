package com.kwad.sdk.api.loader;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.sdk.api.core.IKsAdSDK;
import com.kwad.sdk.api.loader.s;
import com.umeng.analytics.pro.bm;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class aa {
    private static final AtomicBoolean aIb = new AtomicBoolean();

    /* JADX INFO: Access modifiers changed from: private */
    public static String HH() {
        String cT = com.kwad.sdk.api.c.cT("https://open.e.kuaishou.com/rest/e/v3/open/sdk2");
        return !TextUtils.isEmpty(cT) ? cT : "https://open.e.kuaishou.com/rest/e/v3/open/sdk2";
    }

    public static void a(final Context context, final IKsAdSDK iKsAdSDK) {
        if (com.kwad.sdk.api.c.Hr()) {
            return;
        }
        AtomicBoolean atomicBoolean = aIb;
        if (atomicBoolean.get() || context == null || iKsAdSDK == null) {
            return;
        }
        atomicBoolean.set(true);
        com.kwad.sdk.api.a.a.a(new com.kwad.sdk.api.a.b() { // from class: com.kwad.sdk.api.loader.aa.1
            @Override // com.kwad.sdk.api.a.b
            public final void doTask() {
                try {
                    if (Math.abs(System.currentTimeMillis() - b.r(context, "lastUpdateTime")) < b.r(context, bm.aY) * 1000) {
                        return;
                    }
                    s.HG().a(new ab() { // from class: com.kwad.sdk.api.loader.aa.1.1
                        @Override // com.kwad.sdk.api.loader.ab
                        public final String HI() {
                            return aa.HH();
                        }

                        @Override // com.kwad.sdk.api.loader.ab
                        public final IKsAdSDK HJ() {
                            return iKsAdSDK;
                        }

                        @Override // com.kwad.sdk.api.loader.ab
                        public final Context getContext() {
                            return context;
                        }
                    }, new s.c<Boolean>() { // from class: com.kwad.sdk.api.loader.aa.1.2
                        private static void c(Boolean bool) {
                        }

                        @Override // com.kwad.sdk.api.loader.s.c
                        public final /* synthetic */ void m(Boolean bool) {
                            c(bool);
                        }
                    });
                } catch (Throwable unused) {
                }
            }
        });
    }

    public static void bu(Context context) {
        i.s(context, "");
    }
}
