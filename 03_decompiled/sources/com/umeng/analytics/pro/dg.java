package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class dg extends di {

    /* renamed from: a, reason: collision with root package name */
    protected InputStream f11269a;
    protected OutputStream b;

    public dg() {
        this.f11269a = null;
        this.b = null;
    }

    @Override // com.umeng.analytics.pro.di
    public boolean a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.di
    public void b() throws dj {
    }

    @Override // com.umeng.analytics.pro.di
    public void c() {
        InputStream inputStream = this.f11269a;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
            this.f11269a = null;
        }
        OutputStream outputStream = this.b;
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            this.b = null;
        }
    }

    @Override // com.umeng.analytics.pro.di
    public void d() throws dj {
        OutputStream outputStream = this.b;
        if (outputStream == null) {
            throw new dj(1, "Cannot flush null outputStream");
        }
        try {
            outputStream.flush();
        } catch (IOException e) {
            throw new dj(0, e);
        }
    }

    @Override // com.umeng.analytics.pro.di
    public int a(byte[] bArr, int i, int i2) throws dj {
        InputStream inputStream = this.f11269a;
        if (inputStream == null) {
            throw new dj(1, "Cannot read from null inputStream");
        }
        try {
            int read = inputStream.read(bArr, i, i2);
            if (read >= 0) {
                return read;
            }
            throw new dj(4);
        } catch (IOException e) {
            throw new dj(0, e);
        }
    }

    @Override // com.umeng.analytics.pro.di
    public void b(byte[] bArr, int i, int i2) throws dj {
        OutputStream outputStream = this.b;
        if (outputStream == null) {
            throw new dj(1, "Cannot write to null outputStream");
        }
        try {
            outputStream.write(bArr, i, i2);
        } catch (IOException e) {
            throw new dj(0, e);
        }
    }

    public dg(InputStream inputStream) {
        this.b = null;
        this.f11269a = inputStream;
    }

    public dg(OutputStream outputStream) {
        this.f11269a = null;
        this.b = outputStream;
    }

    public dg(InputStream inputStream, OutputStream outputStream) {
        this.f11269a = inputStream;
        this.b = outputStream;
    }
}
