package com.zx.a.I8b7;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class c2 implements Closeable {

    public class a extends c2 {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e1 f12619a;
        public final /* synthetic */ long b;
        public final /* synthetic */ InputStream c;

        public a(e1 e1Var, long j, InputStream inputStream) {
            this.f12619a = e1Var;
            this.b = j;
            this.c = inputStream;
        }
    }

    public static c2 a(e1 e1Var, long j, InputStream inputStream) {
        if (inputStream != null) {
            return new a(e1Var, j, inputStream);
        }
        throw new NullPointerException("byte stream is null");
    }

    public final String b() throws IOException {
        return new String(a(), StandardCharsets.UTF_8);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2.a(((a) this).c);
    }

    public final byte[] a() throws IOException {
        a aVar = (a) this;
        long j = aVar.b;
        if (j <= 2147483647L) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            InputStream inputStream = aVar.c;
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Throwable th) {
                    m2.a(inputStream);
                    throw th;
                }
            }
            m2.a(inputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (j == -1 || j == byteArray.length) {
                return byteArray;
            }
            throw new IOException("Content-Length (" + j + ") and stream length (" + byteArray.length + ") disagree");
        }
        throw new IOException("Cannot buffer entire body for content length: " + j);
    }
}
