package com.opos.videocache.a;

import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class f extends d {

    /* renamed from: a, reason: collision with root package name */
    private final int f9759a;

    public f(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.f9759a = i;
    }

    @Override // com.opos.videocache.a.d
    public boolean a(File file, long j, int i) {
        return i <= this.f9759a;
    }
}
