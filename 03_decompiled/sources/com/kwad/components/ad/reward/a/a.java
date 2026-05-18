package com.kwad.components.ad.reward.a;

import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.core.config.item.d;
import com.kwad.sdk.core.config.item.h;
import com.kwad.sdk.core.config.item.l;
import com.kwad.sdk.core.config.item.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static l tR = new l("rewardSkipType", 0);
    public static l tS = new l("rewardActiveAppTaskMinSecond", 15);
    public static l tT = new l("rewardContentDetainType", 0);
    public static d tU = new d("forceGetAudioFocus", false);
    public static s tV = new s("rewardSkipTips", "");
    public static s tW = new s("fullscreenSkipTips", "");
    public static l tX = new l("ecRewardAdOrderSwitch", 0);
    public static l tY = new l("ecRewardAdFanSwitch", 0);
    public static l tZ = new l("ecRewardAdKwaishopStyle", 0);
    public static l ua = new l("xdtCouponShowDuration", 3000);
    public static l ub = new l("jinniuCloseDialogStyle", 1);
    public static h uc = new h("interactionTimeInRewardedVideo", 0.0f);
    public static d ud = new d("autoJumpInRewardedVideo", false);
    public static l ue = new l("advanceJumpDirectDeliveryMaxCount", 0);
    public static d uf = new d("advanceJumpDirectDeliverySwitch", false);
    public static l ug = new l("shortVideoFollowRewardPlayStyle", 0);
    public static d uh = new d("enableRewardLayoutOptimise", false);
    public static d ui = new d("enableFullscreenLayoutOptimise", false);

    @InvokeBy(invokerClass = e.class, methodId = "initConfigList")
    public static void init() {
    }
}
