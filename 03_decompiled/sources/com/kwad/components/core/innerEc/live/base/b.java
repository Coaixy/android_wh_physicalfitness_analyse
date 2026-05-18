package com.kwad.components.core.innerEc.live.base;

import com.ksad.json.annotation.KsJson;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class b extends com.kwad.sdk.core.response.a.a {
    public int SV;
    public long SW;
    public String authorId;
    public String content;
    public String kwaiUserId;
    public String liveStreamId;

    public static b ru() {
        return new b();
    }

    public final b F(long j) {
        this.SW = 1L;
        return this;
    }

    public final b aA(String str) {
        this.authorId = str;
        return this;
    }

    public final b aB(String str) {
        this.liveStreamId = str;
        return this;
    }

    public final b aC(String str) {
        this.kwaiUserId = str;
        return this;
    }

    public final b aD(String str) {
        this.content = str;
        return this;
    }

    public final b aL(int i) {
        this.SV = i;
        return this;
    }
}
