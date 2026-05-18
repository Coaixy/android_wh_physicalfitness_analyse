package com.kwad.sdk.core.b.a;

import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.sdk.contentalliance.coupon.model.ActivityInfo;
import com.kwad.sdk.core.config.item.InstallActivateReminderConfigItem;
import com.kwad.sdk.core.config.item.i;
import com.kwad.sdk.core.config.item.k;
import com.kwad.sdk.core.response.model.SdkConfigData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class fc {
    @InvokeBy(invokerClass = hh.class, methodId = "registerHolder")
    public static void LM() {
        hh.LN().put(com.kwad.sdk.core.response.model.a.class, new kf());
        hh.LN().put(SdkConfigData.CouponActiveConfig.class, new dg());
        hh.LN().put(k.a.class, new go());
        hh.LN().put(i.a.class, new gg());
        hh.LN().put(ActivityInfo.class, new f());
        hh.LN().put(SdkConfigData.TemplateConfigMap.class, new na());
        hh.LN().put(InstallActivateReminderConfigItem.InstallActivateReminderConfig.class, new gp());
    }
}
