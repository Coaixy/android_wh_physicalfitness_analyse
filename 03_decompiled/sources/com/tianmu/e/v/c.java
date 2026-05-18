package com.tianmu.e.v;

import androidx.annotation.NonNull;
import com.tianmu.e.r.h;
import java.security.MessageDigest;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class c implements h {
    private static final c b = new c();

    private c() {
    }

    @NonNull
    public static c a() {
        return b;
    }

    public String toString() {
        return "EmptySignature";
    }

    @Override // com.tianmu.e.r.h
    public void a(@NonNull MessageDigest messageDigest) {
    }
}
