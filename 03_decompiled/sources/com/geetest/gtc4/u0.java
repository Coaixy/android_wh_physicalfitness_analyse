package com.geetest.gtc4;

import java.util.Comparator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class u0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = (byte[]) obj2;
        int compare = Integer.compare(bArr.length, bArr2.length);
        if (compare == 0) {
            for (int i = 0; i < bArr.length && (compare = Byte.compare(bArr[i], bArr2[i])) == 0; i++) {
            }
        }
        return compare;
    }
}
