package com.byazt.iq;

import java.io.IOException;
import java.nio.channels.WritableByteChannel;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface k extends f, WritableByteChannel {
    k dm(int i) throws IOException;

    @Override // com.byazt.iq.f, java.io.Flushable
    void flush() throws IOException;

    k ix(re reVar) throws IOException;

    k ix(String str) throws IOException;

    k jf() throws IOException;

    k l(byte[] bArr) throws IOException;

    k l(byte[] bArr, int i, int i2) throws IOException;

    l l();

    k lg(int i) throws IOException;

    k mi(int i) throws IOException;

    k sl(long j) throws IOException;

    k v(long j) throws IOException;
}
