package com.yfanads.android.adx.newplayer.videocache;

import java.io.ByteArrayInputStream;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class ByteArrayCache implements Cache {
    private volatile boolean completed;
    private volatile byte[] data;

    public ByteArrayCache() {
        this(new byte[0]);
    }

    @Override // com.yfanads.android.adx.newplayer.videocache.Cache
    public void append(byte[] bArr, int i) {
        Preconditions.checkNotNull(this.data);
        Preconditions.checkArgument(i >= 0 && i <= bArr.length);
        byte[] copyOf = Arrays.copyOf(this.data, this.data.length + i);
        System.arraycopy(bArr, 0, copyOf, this.data.length, i);
        this.data = copyOf;
    }

    @Override // com.yfanads.android.adx.newplayer.videocache.Cache
    public long available() {
        return this.data.length;
    }

    @Override // com.yfanads.android.adx.newplayer.videocache.Cache
    public void close() {
    }

    @Override // com.yfanads.android.adx.newplayer.videocache.Cache
    public void complete() {
        this.completed = true;
    }

    @Override // com.yfanads.android.adx.newplayer.videocache.Cache
    public boolean isCompleted() {
        return this.completed;
    }

    @Override // com.yfanads.android.adx.newplayer.videocache.Cache
    public int read(byte[] bArr, long j, int i) {
        if (j >= this.data.length) {
            return -1;
        }
        if (j <= 2147483647L) {
            return new ByteArrayInputStream(this.data).read(bArr, (int) j, i);
        }
        throw new IllegalArgumentException("Too long offset for memory cache " + j);
    }

    public ByteArrayCache(byte[] bArr) {
        this.data = (byte[]) Preconditions.checkNotNull(bArr);
    }
}
