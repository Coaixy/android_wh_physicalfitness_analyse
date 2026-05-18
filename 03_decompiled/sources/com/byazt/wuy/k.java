package com.byazt.wuy;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

@com.byazt.od.st(st = {0, 1, 56, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class k {
    public static int ix(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        st(inputStream);
        st(bArr);
        if (i2 < 0) {
            throw new IndexOutOfBoundsException(String.format("len (%s) cannot be negative", Integer.valueOf(i2)));
        }
        st(i, i + i2, bArr.length);
        int i3 = 0;
        while (i3 < i2) {
            int read = inputStream.read(bArr, i + i3, i2 - i3);
            if (read == -1) {
                break;
            }
            i3 += read;
        }
        return i3;
    }

    public static <T> T st(T t) {
        t.getClass();
        return t;
    }

    public static void st(InputStream inputStream, byte[] bArr) throws IOException {
        st(inputStream, bArr, 0, bArr.length);
    }

    public static void st(InputStream inputStream, byte[] bArr, int i, int i2) throws IOException {
        int ix = ix(inputStream, bArr, i, i2);
        if (ix == i2) {
            return;
        }
        throw new EOFException("reached end of stream after reading " + ix + " bytes; " + i2 + " bytes expected");
    }

    public static void st(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            StringBuilder sb = new StringBuilder();
            sb.append(i);
            sb.append(i2);
            sb.append(i3);
            throw new IndexOutOfBoundsException(sb.toString());
        }
    }
}
