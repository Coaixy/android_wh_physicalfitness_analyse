package com.kwad.sdk.core.videocache;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class p implements m {
    protected volatile String aZE;
    protected volatile int length = Integer.MIN_VALUE;
    protected String url;

    public abstract String OV();

    public String getUrl() {
        return this.url;
    }

    public String toString() {
        return "UrlSource{url='" + this.url + "', length=" + this.length + ", mime='" + this.aZE + "'}";
    }
}
