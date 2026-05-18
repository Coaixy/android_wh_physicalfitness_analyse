package com.kwad.components.ad.splashscreen.b;

import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.sdk.core.config.e;
import com.kwad.sdk.core.config.item.d;
import com.kwad.sdk.core.config.item.l;
import com.kwad.sdk.core.config.item.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    public static l GJ = new l("splashTimeOutMilliSecond", 5000);
    public static s GK = new s("splashTimerTips", "");
    public static s GL = new s("splashBtnText", "点击跳转详情页或第三方应用");
    public static d GM = new d("splashCropNewSwitch", true);
    public static d GN = new d("splashAdLoadProcessChange", false);
    public static l GO = new l("splashMaterialDownloadTimeMs", 500);

    @InvokeBy(invokerClass = e.class, methodId = "initConfigList")
    public static void init() {
    }
}
