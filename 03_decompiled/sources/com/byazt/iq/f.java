package com.byazt.iq;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface f extends Closeable, Flushable {
    void a_(l lVar, long j) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    void flush() throws IOException;

    g st();
}
