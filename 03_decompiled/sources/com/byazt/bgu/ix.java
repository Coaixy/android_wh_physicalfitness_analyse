package com.byazt.bgu;

import android.util.Pair;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_FAIL, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix {
    public final List<Pair<String, String>> dm = new ArrayList();
    public String eb;
    public long ix;
    public String k;
    public String l;
    public String lg;
    public String mi;
    public String re;
    public long st;

    public static long st(long j, long j2) {
        return j > 0 ? j : j2;
    }

    public long st() {
        return st(this.st, this.ix);
    }
}
