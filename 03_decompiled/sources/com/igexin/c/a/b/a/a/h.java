package com.igexin.c.a.b.a.a;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private final BufferedInputStream f5963a;

    public h(InputStream inputStream) throws IOException {
        this.f5963a = new BufferedInputStream(inputStream);
    }

    private int a() throws IOException {
        return this.f5963a.read();
    }

    private int b(byte[] bArr) throws IOException {
        return this.f5963a.read(bArr);
    }

    private h(Socket socket) throws IOException {
        this.f5963a = new BufferedInputStream(socket.getInputStream());
    }

    private void b() throws IOException {
        this.f5963a.close();
    }

    public final int a(byte[] bArr) throws IOException {
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            i2 = this.f5963a.read(bArr, i, length - i);
            if (i2 <= 0) {
                throw new IOException("read = -1, end of stream !");
            }
            i += i2;
        }
        return i2;
    }

    private int a(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        int i4 = 0;
        while (i3 < i2) {
            i4 = this.f5963a.read(bArr, i + i3, i2 - i3);
            if (i4 <= 0) {
                break;
            }
            i3 += i4;
        }
        return i4;
    }
}
