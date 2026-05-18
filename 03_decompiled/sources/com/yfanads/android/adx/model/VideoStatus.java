package com.yfanads.android.adx.model;

import androidx.annotation.Keep;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Keep
@Retention(RetentionPolicy.SOURCE)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public @interface VideoStatus {
    public static final int COMPLETE = 3;
    public static final int DEFAULT = -1;
    public static final int PAUSE = 2;
    public static final int PLAYING = 1;
    public static final int READY = 0;
}
