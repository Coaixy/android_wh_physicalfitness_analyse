package com.byazt.gx;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.iv.vr;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 685, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public final class mi {
    public static volatile mi st;
    public com.byazt.yk.l ix = vr.st("ugeno_template_file");

    private mi() {
    }

    public static mi st() {
        if (st == null) {
            synchronized (mi.class) {
                try {
                    if (st == null) {
                        st = new mi();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public boolean ix(String str, String str2) {
        return st(str, str2) != null;
    }

    public void st(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            return;
        }
        this.ix.put("ugeno_".concat(String.valueOf(str)), str3);
        this.ix.put("ugeno__md5_".concat(String.valueOf(str)), str2);
    }

    public JSONObject st(String str, String str2) {
        String str3 = this.ix.get("ugeno_".concat(String.valueOf(str)), "");
        if (TextUtils.isEmpty(str3)) {
            return null;
        }
        String str4 = this.ix.get("ugeno__md5_".concat(String.valueOf(str)), "");
        if (!TextUtils.isEmpty(str4) && TextUtils.equals(str4, str2)) {
            try {
                return new JSONObject(str3);
            } catch (JSONException e) {
                ax.st(e);
            }
        }
        return null;
    }
}
