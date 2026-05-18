package com.kwad.sdk.core.b.a;

import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.ad.splashscreen.SplashPreloadManager;
import com.kwad.components.ad.splashscreen.local.SplashSkipViewModel;
import com.kwad.components.ad.splashscreen.monitor.SplashMonitorInfo;
import com.kwad.components.ad.splashscreen.monitor.SplashWebMonitorInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class dc {
    @InvokeBy(invokerClass = hh.class, methodId = "registerHolder")
    public static void LM() {
        hh.LN().put(SplashWebMonitorInfo.class, new mj());
        hh.LN().put(SplashPreloadManager.PreLoadItem.class, new kh());
        hh.LN().put(com.kwad.components.ad.splashscreen.local.a.class, new mb());
        hh.LN().put(SplashSkipViewModel.class, new mg());
        hh.LN().put(SplashMonitorInfo.class, new mc());
    }
}
