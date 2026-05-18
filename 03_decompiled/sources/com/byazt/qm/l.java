package com.byazt.qm;

import com.bytedance.component.sdk.annotation.RestrictTo;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public enum l {
    JSON(".json"),
    ZIP(".zip");

    public final String l;

    l(String str) {
        this.l = str;
    }

    public String st() {
        return ".temp" + this.l;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.l;
    }
}
