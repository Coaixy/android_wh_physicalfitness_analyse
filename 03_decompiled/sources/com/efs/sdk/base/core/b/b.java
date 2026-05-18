package com.efs.sdk.base.core.b;

import androidx.annotation.Nullable;
import com.efs.sdk.base.core.util.Log;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<Byte, e> f4053a = new ConcurrentHashMap<>();

    @Nullable
    public final e a(byte b) {
        if (!this.f4053a.containsKey(Byte.valueOf(b))) {
            if (b == 1) {
                this.f4053a.putIfAbsent(Byte.valueOf(b), new g());
            } else if (b != 2) {
                Log.w("efs.cache", "Cache module not support protocol ".concat(String.valueOf((int) b)));
            } else {
                this.f4053a.putIfAbsent(Byte.valueOf(b), new d());
            }
        }
        return this.f4053a.get(Byte.valueOf(b));
    }
}
