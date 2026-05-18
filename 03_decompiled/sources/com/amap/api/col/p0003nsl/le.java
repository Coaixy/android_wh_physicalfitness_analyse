package com.amap.api.col.p0003nsl;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
abstract class le<T, V> extends jg<T, V> {
    public le(Context context, T t) {
        super(context, t);
    }

    public final T f() {
        return ((jf) this).b;
    }

    @Override // com.amap.api.col.p0003nsl.pa
    public String getURL() {
        return jn.a() + "/weather/weatherInfo?";
    }
}
