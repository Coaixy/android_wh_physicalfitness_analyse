package com.byazt.hrl;

import android.text.TextUtils;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 1528, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st extends eb {
    public static ThreadLocal<byte[]> ix = new ThreadLocal<>();

    public st(re reVar) {
        super(reVar);
    }

    public static byte[] st() {
        byte[] bArr = ix.get();
        if (bArr != null) {
            return bArr;
        }
        byte[] bArr2 = new byte[4];
        ix.set(bArr2);
        return bArr2;
    }

    public short a_() throws IOException {
        byte[] st = st();
        st(st, 0, 2);
        return (short) (((st[0] & 255) << 8) | (st[1] & 255));
    }

    public int b_() throws IOException {
        byte[] st = st();
        st(st, 0, 4);
        return ((st[3] & 255) << 24) | (st[0] & 255) | ((st[1] & 255) << 8) | ((st[2] & 255) << 16);
    }

    public int ix() throws IOException {
        byte[] st = st();
        st(st, 0, 4);
        return ((st[0] & 255) << 24) | (st[3] & 255) | ((st[2] & 255) << 8) | ((st[1] & 255) << 16);
    }

    public boolean st(String str) throws IOException {
        if (TextUtils.isEmpty(str) || str.length() != 4) {
            return false;
        }
        int b_ = b_();
        for (int i = 0; i < 4; i++) {
            if (((b_ >> (i * 8)) & 255) != str.charAt(i)) {
                return false;
            }
        }
        return true;
    }
}
