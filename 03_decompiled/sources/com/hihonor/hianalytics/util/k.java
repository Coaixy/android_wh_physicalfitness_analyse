package com.hihonor.hianalytics.util;

import com.baidu.mobads.sdk.internal.bt;
import com.hihonor.hianalytics.hnha.j2;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.net.HttpURLConnection;
import java.util.zip.Deflater;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class k {
    public static void a(long j) {
        try {
            Thread.sleep(j);
        } catch (Throwable th) {
            j2.g(bt.f3552a, "sleepQuiet fail=" + SystemUtils.getDesensitizedException(th));
        }
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                j2.g(bt.f3552a, "closeQuiet fail=" + SystemUtils.getDesensitizedException(th));
            }
        }
    }

    public static void a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return;
        }
        try {
            a(httpURLConnection.getInputStream());
        } catch (Throwable th) {
            j2.g(bt.f3552a, "disconnectQuiet firstFailE=" + SystemUtils.getDesensitizedException(th));
        }
        try {
            httpURLConnection.disconnect();
        } catch (Throwable th2) {
            j2.g(bt.f3552a, "disconnectQuiet secondFailE=" + SystemUtils.getDesensitizedException(th2));
        }
    }

    public static byte[] a(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Deflater deflater = new Deflater();
        try {
            deflater.setInput(bArr);
            deflater.finish();
            byte[] bArr2 = new byte[1024];
            while (!deflater.finished()) {
                byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            deflater.end();
            a(byteArrayOutputStream);
            return byteArray;
        } catch (Throwable th) {
            deflater.end();
            a(byteArrayOutputStream);
            throw th;
        }
    }
}
