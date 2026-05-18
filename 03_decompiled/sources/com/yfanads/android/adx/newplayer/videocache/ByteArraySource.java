package com.yfanads.android.adx.newplayer.videocache;

import java.io.ByteArrayInputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class ByteArraySource implements Source {
    private ByteArrayInputStream arrayInputStream;
    private final byte[] data;

    public ByteArraySource(byte[] bArr) {
        this.data = bArr;
    }

    @Override // com.yfanads.android.adx.newplayer.videocache.Source
    public void close() {
    }

    @Override // com.yfanads.android.adx.newplayer.videocache.Source
    public long length() {
        return this.data.length;
    }

    @Override // com.yfanads.android.adx.newplayer.videocache.Source
    public void open(long j) {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.data);
        this.arrayInputStream = byteArrayInputStream;
        byteArrayInputStream.skip(j);
    }

    @Override // com.yfanads.android.adx.newplayer.videocache.Source
    public int read(byte[] bArr) {
        return this.arrayInputStream.read(bArr, 0, bArr.length);
    }
}
