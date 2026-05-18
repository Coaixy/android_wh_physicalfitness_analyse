package com.tianmu.d.a.s;

import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g extends e {
    private final long b;

    public g(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("Max size must be positive number!");
        }
        this.b = j;
    }

    @Override // com.tianmu.d.a.s.e
    public boolean a(File file, long j, int i) {
        return j <= this.b;
    }
}
