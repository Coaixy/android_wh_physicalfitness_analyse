package com.xiaomi.push;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ii extends il {

    /* renamed from: a, reason: collision with root package name */
    protected InputStream f12284a;

    /* renamed from: a, reason: collision with other field name */
    protected OutputStream f876a;

    public ii() {
        this.f12284a = null;
        this.f876a = null;
    }

    @Override // com.xiaomi.push.il
    public int a(byte[] bArr, int i, int i2) {
        InputStream inputStream = this.f12284a;
        if (inputStream == null) {
            throw new im(1, "Cannot read from null inputStream");
        }
        try {
            int read = inputStream.read(bArr, i, i2);
            if (read >= 0) {
                return read;
            }
            throw new im(4);
        } catch (IOException e) {
            throw new im(0, e);
        }
    }

    public ii(OutputStream outputStream) {
        this.f12284a = null;
        this.f876a = outputStream;
    }

    @Override // com.xiaomi.push.il
    /* renamed from: a, reason: collision with other method in class */
    public void mo703a(byte[] bArr, int i, int i2) {
        OutputStream outputStream = this.f876a;
        if (outputStream == null) {
            throw new im(1, "Cannot write to null outputStream");
        }
        try {
            outputStream.write(bArr, i, i2);
        } catch (IOException e) {
            throw new im(0, e);
        }
    }
}
