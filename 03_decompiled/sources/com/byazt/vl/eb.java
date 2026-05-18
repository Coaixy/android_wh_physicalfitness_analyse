package com.byazt.vl;

import android.text.TextUtils;
import com.byazt.hv.jf;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 445, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static boolean st(String str, double d) {
        JSONObject jn = jf.ix().jn();
        if (jn != null && !TextUtils.isEmpty(str)) {
            try {
                double optDouble = jn.optDouble(str, d);
                if (optDouble >= 1.0d || optDouble < 0.0d || com.byazt.zc.l.st.contains(str)) {
                    return true;
                }
                return com.byazt.uz.ix.st((float) optDouble, false);
            } catch (Throwable th) {
                com.byazt.hd.ax.l("sample throwable:" + th.getMessage());
            }
        }
        return true;
    }
}
