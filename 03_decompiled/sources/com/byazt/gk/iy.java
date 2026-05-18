package com.byazt.gk;

import android.os.Build;
import android.text.TextUtils;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1488, TbsListener.ErrorCode.RENAME_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class iy extends l {
    public iy() {
        super(true, false);
    }

    private boolean ix() {
        String str = Build.DISPLAY;
        return (!TextUtils.isEmpty(str) && str.contains("Flyme")) || "flyme".equals(Build.USER);
    }

    @Override // com.byazt.gk.l
    public boolean st(JSONObject jSONObject) throws JSONException {
        StringBuilder sb = new StringBuilder(16);
        if (st()) {
            sb.append("MIUI-");
        } else if (ix()) {
            sb.append("FLYME-");
        } else {
            String st = com.byazt.xv.st.st();
            if (com.byazt.xv.st.st(st)) {
                sb.append("EMUI-");
            }
            if (!TextUtils.isEmpty(st)) {
                sb.append(st);
                sb.append("-");
            }
        }
        sb.append(Build.VERSION.INCREMENTAL);
        jSONObject.put("rom", sb.toString());
        return true;
    }

    private boolean st() {
        try {
            return Class.forName("miui.os.Build").getName().length() > 0;
        } catch (Exception unused) {
            return false;
        }
    }
}
