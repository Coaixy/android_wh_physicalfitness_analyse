package com.byazt.iv;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class iy {
    public static boolean ix() {
        JSONObject w = com.byazt.hv.jf.ix().w();
        return w != null && st() && w.optInt("force_drop", 0) == 1;
    }

    public static boolean st() {
        long currentTimeMillis = System.currentTimeMillis();
        JSONObject w = com.byazt.hv.jf.ix().w();
        if (w == null) {
            return false;
        }
        return currentTimeMillis >= w.optLong("start", 1707480000000L) && currentTimeMillis <= w.optLong(TtmlNode.END, 1707498000000L);
    }
}
