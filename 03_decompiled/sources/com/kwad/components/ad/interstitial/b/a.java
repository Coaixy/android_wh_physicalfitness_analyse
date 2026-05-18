package com.kwad.components.ad.interstitial.b;

import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.core.config.item.d;
import com.kwad.sdk.core.config.item.l;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static l lS = new l("interstitialAdSkipCloseType", 0);
    public static l lT = new l("interstitialAdSkipCloseArea", 0);
    public static l lU = new l("interstitialAdFullClick", 1);
    public static l lV = new l("interstitialAdBackPressSwitch", 0);
    public static l lW = new l("interstitialPlayableTime", 999);
    public static l lX = new l("interstitialAdClickShutDown", 0);
    public static d lY = new d("interstitialAutoStartSwitch", false);
    public static l lZ = new l("ecInterstitialAdOrderSwitch", 0);
    public static l ma = new l("interstitialCycleAggregateMaxCount", 3);

    @InvokeBy(invokerClass = e.class, methodId = "initConfigList")
    public static void init() {
    }
}
