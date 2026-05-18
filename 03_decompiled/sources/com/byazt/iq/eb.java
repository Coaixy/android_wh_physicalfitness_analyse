package com.byazt.iq;

import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface eb extends q, ReadableByteChannel {
    byte dm() throws IOException;

    void dm(long j) throws IOException;

    String e() throws IOException;

    String eb(long j) throws IOException;

    boolean eb() throws IOException;

    byte[] iy() throws IOException;

    @Deprecated
    l l();

    re l(long j) throws IOException;

    short lg() throws IOException;

    int m() throws IOException;

    byte[] mi(long j) throws IOException;

    InputStream re();

    int sl() throws IOException;

    long st(byte b) throws IOException;

    String st(Charset charset) throws IOException;

    void st(long j) throws IOException;

    void st(byte[] bArr) throws IOException;

    boolean st(long j, re reVar) throws IOException;

    long t() throws IOException;

    short v() throws IOException;
}
