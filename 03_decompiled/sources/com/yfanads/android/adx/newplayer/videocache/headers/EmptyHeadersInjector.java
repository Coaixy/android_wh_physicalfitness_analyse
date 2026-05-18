package com.yfanads.android.adx.newplayer.videocache.headers;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class EmptyHeadersInjector implements HeaderInjector {
    @Override // com.yfanads.android.adx.newplayer.videocache.headers.HeaderInjector
    public Map<String, String> addHeaders(String str) {
        return new HashMap();
    }
}
