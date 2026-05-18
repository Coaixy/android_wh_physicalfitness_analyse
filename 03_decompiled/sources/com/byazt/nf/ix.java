package com.byazt.nf;

import com.byakv.z.TTEncryptUtils;
import com.byazt.hd.ax;

@com.byazt.od.st(st = {0, 1, 788, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static byte[] st(byte[] bArr, int i) {
        if (bArr != null && i > 0) {
            try {
                if (bArr.length == i) {
                    return TTEncryptUtils.st(bArr, i);
                }
            } catch (Throwable th) {
                ax.st(th);
            }
        }
        return null;
    }
}
