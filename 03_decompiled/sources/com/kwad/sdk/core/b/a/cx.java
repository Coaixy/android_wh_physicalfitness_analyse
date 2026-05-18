package com.kwad.sdk.core.b.a;

import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.ad.feed.monitor.FeedErrorInfo;
import com.kwad.components.ad.feed.monitor.FeedPageInfo;
import com.kwad.components.ad.feed.monitor.FeedWebViewInfo;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class cx {
    @InvokeBy(invokerClass = hh.class, methodId = "registerHolder")
    public static void LM() {
        hh.LN().put(FeedPageInfo.a.class, new ik());
        hh.LN().put(FeedErrorInfo.class, new eu());
        hh.LN().put(FeedPageInfo.class, new ex());
        hh.LN().put(FeedWebViewInfo.class, new ez());
    }
}
