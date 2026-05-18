package com.kwad.sdk.service;

import com.ksad.annotation.invoker.ForInvoker;
import com.kwad.components.ad.feed.FeedDownloadActivityProxy;
import com.kwad.components.ad.fullscreen.KsFullScreenLandScapeVideoActivityProxy;
import com.kwad.components.ad.fullscreen.KsFullScreenVideoActivityProxy;
import com.kwad.components.ad.reward.KSRewardLandScapeVideoActivityProxy;
import com.kwad.components.ad.reward.KSRewardVideoActivityProxy;
import com.kwad.components.core.internal.api.KSAdVideoPlayConfigImpl;
import com.kwad.components.core.internal.api.VideoPlayConfigImpl;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.AdWebViewVideoActivityProxy;
import com.kwad.components.core.page.g;
import com.kwad.framework.filedownloader.services.FileDownloadServiceProxy;
import com.kwad.sdk.internal.api.SceneImpl;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private static final Map<Class<?>, Class<?>> bmW = new HashMap(128);
    private static final Map<Class<?>, Class<?>> bmX = new HashMap();
    private static boolean bmY = false;
    private static boolean bmZ = false;

    private static synchronized void TP() {
        synchronized (c.class) {
            if (bmY) {
                return;
            }
            TQ();
            bmY = true;
        }
    }

    @ForInvoker(methodId = "initComponentProxyForInvoker")
    private static void TQ() {
        FeedDownloadActivityProxy.register();
        KsFullScreenLandScapeVideoActivityProxy.register();
        KsFullScreenVideoActivityProxy.register();
        KSRewardLandScapeVideoActivityProxy.register();
        KSRewardVideoActivityProxy.register();
        com.kwad.components.core.page.a.register();
        AdWebViewActivityProxy.register();
        AdWebViewVideoActivityProxy.register();
        g.register();
        com.kwad.components.core.s.a.a.register();
        FileDownloadServiceProxy.register();
        com.kwad.sdk.collector.b.a.register();
        a.register();
    }

    private static synchronized void TR() {
        synchronized (c.class) {
            if (bmZ) {
                return;
            }
            TS();
            bmZ = true;
        }
    }

    @ForInvoker(methodId = "initModeImplForInvoker")
    private static void TS() {
        com.kwad.components.ad.reward.retryReward.a.register();
        KSAdVideoPlayConfigImpl.register();
        com.kwad.components.core.internal.api.d.register();
        VideoPlayConfigImpl.register();
        com.kwad.components.core.q.b.register();
        SceneImpl.register();
    }

    public static void a(Class cls, Class cls2) {
        bmX.put(cls, cls2);
    }

    public static Class<?> g(Class<?> cls) {
        TP();
        return bmW.get(cls);
    }

    public static Class<?> h(Class<?> cls) {
        TR();
        return bmX.get(cls);
    }

    public static void init() {
        TP();
        TR();
    }

    public static void putComponentProxy(Class<?> cls, Class<?> cls2) {
        bmW.put(cls, cls2);
    }
}
