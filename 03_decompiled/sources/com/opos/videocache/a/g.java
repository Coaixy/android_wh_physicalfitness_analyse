package com.opos.videocache.a;

import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g extends d {

    /* renamed from: a, reason: collision with root package name */
    private final long f9760a;

    public g(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("Max size must be positive number!");
        }
        this.f9760a = j;
    }

    @Override // com.opos.videocache.a.d
    public boolean a(File file, long j, int i) {
        return j <= this.f9760a;
    }
}
