package com.obs.services.internal.utils;

import com.obs.services.internal.IHeaders;
import com.obs.services.internal.V2Headers;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class V2Authentication extends AbstractAuthentication {
    private static V2Authentication instance = new V2Authentication();

    private V2Authentication() {
    }

    public static AbstractAuthentication getInstance() {
        return instance;
    }

    @Override // com.obs.services.internal.utils.AbstractAuthentication
    public String getAuthPrefix() {
        return "AWS";
    }

    @Override // com.obs.services.internal.utils.AbstractAuthentication
    public IHeaders getIHeaders() {
        return V2Headers.getInstance();
    }
}
