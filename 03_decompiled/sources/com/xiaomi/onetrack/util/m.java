package com.xiaomi.onetrack.util;

import android.util.Log;
import com.google.common.base.Ascii;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public static final int f11988a = -1;
    private static final String b = ijiami_1011.s.s.s.d(new byte[]{86, 13, 3, Ascii.ETB, 68, 4, 2, 14}, "9cfc6e");
    private static final int c = 4096;

    public static long a(InputStream inputStream, OutputStream outputStream) {
        return a(inputStream, outputStream, 4096);
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                Log.e(b, ijiami_1011.s.s.s.d(new byte[]{90, 9, 10, 17, 80, 53, 0, 3, 87, 92, 78, 70, 92}, "9eeb5f"), e);
            }
        }
    }

    public static long a(InputStream inputStream, OutputStream outputStream, int i) {
        byte[] bArr = new byte[i];
        long j = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 == read) {
                return j;
            }
            outputStream.write(bArr, 0, read);
            j += read;
        }
    }

    public static byte[] b(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            while (hexString.length() < 2) {
                hexString = ijiami_1011.s.s.s.d(new byte[]{9}, "998067") + hexString;
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                Log.e(b, ijiami_1011.s.s.s.d(new byte[]{90, 14, 92, Ascii.ETB, 86, 104, Ascii.DC4, 12, 87, 68, 91, Ascii.US, Ascii.EM, 7}, "9b3d39"), e);
            }
        }
    }

    public static void a(InputStream inputStream) {
        a((Closeable) inputStream);
    }

    public static void a(OutputStream outputStream) {
        a((Closeable) outputStream);
    }

    public static void a(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                Log.e(b, ijiami_1011.s.s.s.d(new byte[]{80, 90, 94, 70, 85, Ascii.ETB, 4}, "361507"), e);
            }
        }
    }
}
