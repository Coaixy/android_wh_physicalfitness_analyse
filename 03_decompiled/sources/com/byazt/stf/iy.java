package com.byazt.stf;

import android.text.TextUtils;
import com.byazt.juy.q;
import com.tencent.smtt.sdk.TbsListener;

@com.byazt.od.st(st = {0, 1, 314, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class iy implements q {
    public final long[] st;

    public iy(String str) {
        this.st = st(str);
    }

    @Override // com.byazt.juy.q
    public long st(int i, int i2) {
        long[] jArr = this.st;
        if (jArr == null || jArr.length <= 0) {
            return 0L;
        }
        int i3 = i - 1;
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 > jArr.length - 1) {
            i3 = jArr.length - 1;
        }
        return jArr[i3];
    }

    private long[] st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String[] split = str.split(",");
            if (split.length == 0) {
                return null;
            }
            long[] jArr = new long[split.length];
            for (int i = 0; i < split.length; i++) {
                jArr[i] = Long.parseLong(split[i]);
            }
            return jArr;
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            return null;
        }
    }
}
