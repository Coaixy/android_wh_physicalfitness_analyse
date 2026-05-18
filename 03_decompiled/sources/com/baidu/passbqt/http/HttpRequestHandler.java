package com.baidu.passbqt.http;

import android.os.Handler;
import android.os.Looper;
import com.baidu.passbqt.NoProguard;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class HttpRequestHandler extends Handler implements NoProguard {

    /* renamed from: a, reason: collision with root package name */
    protected static final int f3724a = 0;
    protected boolean b;

    public HttpRequestHandler(Looper looper) {
        this(looper, false);
    }

    public byte[] a(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.finish();
            gZIPOutputStream.flush();
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            gZIPOutputStream.close();
            throw th;
        }
    }

    public HttpRequestHandler(Looper looper, boolean z) {
        super(looper);
        this.b = z;
    }
}
