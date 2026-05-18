package com.igexin.c.a.b.a.a;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    final BufferedOutputStream f5964a;

    public i(OutputStream outputStream) throws IOException {
        this.f5964a = new BufferedOutputStream(outputStream);
    }

    private void a() throws IOException {
        this.f5964a.close();
    }

    private i(Socket socket) throws IOException {
        this.f5964a = new BufferedOutputStream(socket.getOutputStream());
    }

    private void a(byte[] bArr) throws IOException {
        this.f5964a.write(bArr, 0, bArr.length);
        this.f5964a.flush();
    }

    private void a(byte[] bArr, int i, int i2) throws IOException {
        this.f5964a.write(bArr, i, i2);
        this.f5964a.flush();
    }
}
