package com.byazt.stf;

import com.byazt.juy.q;
import com.google.android.exoplayer2.C;

@com.byazt.od.st(st = {0, 1, 314, 104})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class m implements q {
    @Override // com.byazt.juy.q
    public long st(int i, int i2) {
        if (i == 1) {
            return 3000L;
        }
        if (i == 2) {
            return C.DEFAULT_SEEK_FORWARD_INCREMENT_MS;
        }
        if (i == 3) {
            return 30000L;
        }
        return i > 3 ? 300000L : 0L;
    }
}
