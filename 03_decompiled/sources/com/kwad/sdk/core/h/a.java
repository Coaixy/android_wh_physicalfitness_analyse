package com.kwad.sdk.core.h;

import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.a.h;
import com.kwad.sdk.utils.ai;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.bt;
import com.kwad.sdk.utils.i;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private static C0791a aXW;
    private static boolean aXX;
    private static final AtomicBoolean mHasInit = new AtomicBoolean(false);
    private static boolean aXY = true;

    @KsJson
    /* renamed from: com.kwad.sdk.core.h.a$a, reason: collision with other inner class name */
    public static class C0791a extends com.kwad.sdk.core.response.a.a {
        public List<String> aXZ;
        public int aYa;
        public List<String> aYb;
        public List<String> aYc;
    }

    public static void Ol() {
        i.execute(new bi() { // from class: com.kwad.sdk.core.h.a.1
            @Override // com.kwad.sdk.utils.bi
            public final void doTask() {
                if (a.mHasInit.getAndSet(true)) {
                    return;
                }
                try {
                    C0791a unused = a.aXW = new C0791a();
                    boolean unused2 = a.aXX = ((h) ServiceProvider.get(h.class)).Ge();
                    String Gf = ((h) ServiceProvider.get(h.class)).Gf();
                    if (a.aXX && !TextUtils.isEmpty(Gf)) {
                        a.aXW.parseJson(new JSONObject(Gf));
                        a.Om();
                        return;
                    }
                    boolean unused3 = a.aXY = a.aXX;
                } catch (Throwable unused4) {
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Om() {
        aXY = true;
        if (aXW == null) {
            return;
        }
        ey(On());
        ai.l("ksadsdk_tk_switch", "tk_config", aXY);
    }

    private static int On() {
        int i = !aXW.aYb.isEmpty() ? 1 : 0;
        C0791a c0791a = aXW;
        int i2 = c0791a.aYa != 0 ? 2 : 0;
        return ((i ^ i2) ^ (!c0791a.aXZ.isEmpty() ? 4 : 0)) ^ (aXW.aYc.isEmpty() ? 0 : 8);
    }

    public static boolean Oo() {
        return mHasInit.get() ? aXY : ai.m("ksadsdk_tk_switch", "tk_config", true);
    }

    private static void ey(int i) {
        for (int i2 = 0; i2 < Integer.toBinaryString(i).length(); i2++) {
            if (((1 << i2) & i) != 0) {
                aXY = false;
                ez(i2);
                if (aXY) {
                    return;
                }
            }
        }
    }

    private static void ez(int i) {
        if (i == 0) {
            if (aXW.aYb.contains(bt.WE())) {
                return;
            }
            aXY = true;
        } else if (i == 1) {
            if (aXW.aYa < bt.WO()) {
                aXY = true;
            }
        } else if (i == 2) {
            if (aXW.aXZ.contains(BuildConfig.VERSION_NAME)) {
                return;
            }
            aXY = true;
        } else if (i == 3 && !aXW.aYc.contains(bt.WD())) {
            aXY = true;
        }
    }
}
