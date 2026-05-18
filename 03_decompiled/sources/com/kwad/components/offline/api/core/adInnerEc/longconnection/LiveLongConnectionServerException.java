package com.kwad.components.offline.api.core.adInnerEc.longconnection;

import androidx.annotation.Keep;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class LiveLongConnectionServerException extends ServerException {
    private static final long serialVersionUID = -4435167903777863038L;
    public final long mMaxDelayMs;
    public final long mMinDelayMs;

    public LiveLongConnectionServerException(int i, int i2, String str, long j, long j2) {
        super(i, i2, str);
        this.mMinDelayMs = j;
        this.mMaxDelayMs = j2;
    }
}
