package com.tianmu.e.r;

import androidx.annotation.Nullable;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class e extends IOException {
    public e(int i) {
        this("Http request failed", i);
    }

    public e(String str, int i) {
        this(str, i, null);
    }

    public e(String str, int i, @Nullable Throwable th) {
        super(str + ", status code: " + i, th);
    }
}
