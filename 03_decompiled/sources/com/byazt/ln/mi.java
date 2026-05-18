package com.byazt.ln;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.iv.uh;
import com.byazt.tn.ek;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.HashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 402, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi implements k {
    public l st;

    public mi(l lVar) {
        this.st = lVar;
    }

    @Override // com.byazt.ln.k
    public boolean ix(com.byazt.uo.st stVar) {
        return false;
    }

    @Override // com.byazt.ln.k
    public boolean st(final com.byazt.uo.st stVar) {
        if (!this.st.l()) {
            return false;
        }
        long k = this.st.k();
        final com.byazt.pll.ix st = ek.st();
        if (st == null || !st(1440L, this.st.mi())) {
            return false;
        }
        com.byazt.hd.lg.st().postDelayed(new Runnable() { // from class: com.byazt.ln.mi.1
            @Override // java.lang.Runnable
            public void run() {
                HashMap hashMap = new HashMap();
                hashMap.put("app_name", stVar.st());
                hashMap.put("app_icon_url", stVar.ix());
                hashMap.put(a.v, Integer.valueOf(stVar.k()));
                hashMap.put("package_name", stVar.l());
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("value", stVar.dm());
                    jSONObject.putOpt("log_extra", stVar.eb());
                    jSONObject.putOpt("tag", stVar.mi());
                    jSONObject.putOpt("download_url", stVar.m());
                    jSONObject.putOpt("save_path", stVar.lg());
                } catch (Exception unused) {
                }
                boolean st2 = uh.st(stVar.l());
                hashMap.put("event_token", com.byazt.hd.st.ix(jSONObject.toString()));
                st.st(st2 ? 102 : 101, hashMap);
            }
        }, k * 1000);
        return true;
    }

    public boolean st(long j, int i) {
        try {
            Long l = -1L;
            try {
                l = Long.valueOf(j * 60000);
            } catch (Exception e) {
                ax.ix("notification", "error", e.getMessage());
                i = -1;
            }
            if (l.longValue() >= 0 && i >= 0 && l.longValue() != 0 && i != 0) {
                String st = st();
                StringBuilder sb = new StringBuilder();
                long currentTimeMillis = System.currentTimeMillis();
                boolean z = true;
                if (TextUtils.isEmpty(st)) {
                    sb.append(currentTimeMillis);
                    st(sb.toString());
                    return true;
                }
                String[] split = st.split(BundleUtil.UNDERLINE_TAG);
                int length = split.length;
                if (length < i) {
                    Long.parseLong(split[length - 1]);
                    for (String str : split) {
                        sb.append(str);
                        sb.append(BundleUtil.UNDERLINE_TAG);
                    }
                    sb.append(currentTimeMillis);
                    st(sb.toString());
                    return true;
                }
                int i2 = length - i;
                if (currentTimeMillis - Long.parseLong(split[i2]) <= l.longValue()) {
                    z = false;
                }
                for (int i3 = i2; i3 < length; i3++) {
                    String str2 = split[i3];
                    if (i3 != i2 && !TextUtils.isEmpty(str2)) {
                        sb.append(str2);
                        sb.append(BundleUtil.UNDERLINE_TAG);
                    }
                }
                sb.append(currentTimeMillis);
                st(sb.toString());
                return z;
            }
            return false;
        } catch (Exception e2) {
            ax.st(e2);
            return false;
        }
    }

    public static String st() {
        return com.byazt.hv.ix.st().get("notification_b", "");
    }

    public static void st(String str) {
        com.byazt.hv.ix.st().put("notification_b", str);
    }
}
