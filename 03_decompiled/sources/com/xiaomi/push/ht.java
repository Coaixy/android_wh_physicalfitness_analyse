package com.xiaomi.push;

import java.io.ByteArrayOutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ht extends ByteArrayOutputStream {
    public ht() {
    }

    public int a() {
        return ((ByteArrayOutputStream) this).count;
    }

    public ht(int i) {
        super(i);
    }

    /* renamed from: a, reason: collision with other method in class */
    public byte[] m681a() {
        return ((ByteArrayOutputStream) this).buf;
    }
}
