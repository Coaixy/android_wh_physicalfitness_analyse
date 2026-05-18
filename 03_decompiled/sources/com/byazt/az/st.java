package com.byazt.az;

import android.text.TextUtils;
import com.alibaba.idst.nui.FileUtil;
import com.amap.api.col.p0003nsl.nt;
import com.byazt.hd.ax;
import com.byazt.ku.mi;
import com.byazt.ys.qj;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.framework.common.BundleUtil;
import com.kuaishou.weapon.p0.t;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1370, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class st {
    public final qj ix;
    public final Map<String, String> st = new HashMap();

    public st(String str) {
        this.ix = qj.st(str, com.byazt.cm.ix.getContext());
        l();
    }

    private void l(int i, String str, double d) {
        if (TextUtils.isEmpty(str) || i != 3) {
            return;
        }
        this.ix.st(str, d + BundleUtil.UNDERLINE_TAG + System.currentTimeMillis());
        st(str);
    }

    public void ix() {
        Map<String, ?> ix = this.ix.ix();
        if (ix != null) {
            for (Map.Entry<String, ?> entry : ix.entrySet()) {
                if (entry != null) {
                    st(String.valueOf(entry.getKey()), String.valueOf(entry.getValue()));
                }
            }
        }
    }

    public abstract boolean ix(String str, JSONObject jSONObject, Map<String, Object> map);

    public abstract Map<String, String> st();

    public abstract JSONObject st(com.byazt.np.l lVar);

    public void st(int i, String str, int i2, double d) {
        if (i2 == 1) {
            st(i, str, d);
        } else if (i2 == 3) {
            ix(i, str, d);
        } else if (i2 == 2) {
            l(i, str, d);
        }
    }

    public abstract void st(String str, int i, String str2);

    public abstract void st(String str, String str2);

    public double st(int i, String str, int i2) {
        if (i2 == 1) {
            return BigDecimal.valueOf(Double.parseDouble(st(i, str))).setScale(2, RoundingMode.HALF_UP).doubleValue();
        }
        if (i2 == 3) {
            return BigDecimal.valueOf(Double.parseDouble(ix(i, str))).setScale(2, RoundingMode.HALF_UP).doubleValue();
        }
        if (i2 == 2) {
            return BigDecimal.valueOf(Double.parseDouble(l(i, str))).setScale(2, RoundingMode.HALF_UP).doubleValue();
        }
        return 0.0d;
    }

    private void ix(int i, String str, double d) {
        if (TextUtils.isEmpty(str) || i != 3) {
            return;
        }
        this.ix.st(str, d + BundleUtil.UNDERLINE_TAG + System.currentTimeMillis());
        st(str);
    }

    private String l(int i, String str) {
        if (!TextUtils.isEmpty(str) && i == 3) {
            String ix = this.ix.ix(str);
            if (!TextUtils.isEmpty(ix) && !"0".equals(ix)) {
                String[] split = ix.split(BundleUtil.UNDERLINE_TAG);
                String str2 = split[0];
                String str3 = split[1];
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    if (str3.matches("[0-9]+")) {
                        try {
                            if (com.byazt.cm.ix.ix().st(System.currentTimeMillis() - Long.parseLong(str3))) {
                                return str2;
                            }
                            this.ix.re(str);
                        } catch (NumberFormatException unused) {
                            this.ix.re(str);
                            mi.st("自定义上报 saveTime format exception valueTimestamp " + ix);
                        }
                    } else {
                        this.ix.re(str);
                        mi.st("自定义上报 saveTime is not number valueTimestamp " + ix);
                    }
                }
            }
        }
        return "0";
    }

    public void st(double d, double d2, String str, String str2) {
        if (this.ix == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        st(str, "_last_post_cpm_", str2, d);
        st(str, "_last_bidding_cpm_", str2, d2);
    }

    private String ix(int i, String str) {
        if (!TextUtils.isEmpty(str) && i == 3) {
            String ix = this.ix.ix(str);
            if (!TextUtils.isEmpty(ix) && !"0".equals(ix)) {
                String[] split = ix.split(BundleUtil.UNDERLINE_TAG);
                String str2 = split[0];
                String str3 = split[1];
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    if (com.byazt.cm.ix.ix().st(System.currentTimeMillis() - Long.parseLong(str3))) {
                        return str2;
                    }
                    this.ix.re(str);
                }
            }
        }
        return "0";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0140 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0145 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public double[] st(int r18, double r19, double r21, java.lang.String r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.az.st.st(int, double, double, java.lang.String, java.lang.String):double[]");
    }

    public String ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        StringBuilder sb = new StringBuilder();
        for (char c : charArray) {
            sb.append(this.st.get(String.valueOf(c)));
        }
        return sb.toString();
    }

    public void l() {
        this.st.put("0", "a");
        this.st.put("1", "b");
        this.st.put("2", "c");
        this.st.put("3", t.t);
        this.st.put("4", nt.h);
        this.st.put("5", nt.i);
        this.st.put("6", "g");
        this.st.put("7", "h");
        this.st.put("8", "i");
        this.st.put("9", nt.j);
        this.st.put(FileUtil.FILE_EXTENSION_SEPARATOR, "k");
    }

    public void st(String str, String str2, String str3, double d) {
        String str4 = str + str2;
        this.ix.st(str4, str3 + BundleUtil.UNDERLINE_TAG + d);
    }

    private synchronized void st(int i, String str, double d) {
        String str2 = "label_size_" + str;
        int ix = this.ix.ix(str2, 0) + 1;
        String st = st(str, ix);
        String st2 = st(str, d);
        st(st, i, st2);
        this.ix.st(st, st2);
        this.ix.st(str2, ix);
    }

    private String st(int i, String str) {
        if (!TextUtils.isEmpty(str) && i == 3) {
            double[] dArr = new double[2];
            Iterator<Map.Entry<String, String>> it = st().entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, String> next = it.next();
                if (next != null) {
                    String value = next.getValue();
                    if (!TextUtils.isEmpty(value) && value.contains(str)) {
                        String[] split = value.split(BundleUtil.UNDERLINE_TAG);
                        String str2 = split[0];
                        String str3 = split[1];
                        String str4 = split[2];
                        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str4)) {
                            if (com.byazt.cm.ix.ix().st(System.currentTimeMillis() - Long.parseLong(str4))) {
                                dArr[0] = dArr[0] + 1.0d;
                                dArr[1] = dArr[1] + Double.parseDouble(str3);
                            } else {
                                it.remove();
                                this.ix.re(next.getKey());
                                String str5 = "label_size_" + str;
                                qj qjVar = this.ix;
                                qjVar.st(str5, qjVar.l(str5) - 1);
                            }
                        }
                    }
                }
            }
            return st(dArr);
        }
        return "0";
    }

    public void st(String str) {
        for (int l = this.ix.l("label_size_" + str); l > 0; l--) {
            try {
                String st = st(str, l);
                this.ix.re(st);
                st().remove(st);
            } catch (Throwable th) {
                com.byazt.orw.ix.k("CalculateLabelValueImpl", "clearFromSpByRit,ignore:" + th.toString());
            }
        }
    }

    private String st(String str, int i) {
        return "cpm_key_" + str + BundleUtil.UNDERLINE_TAG + i;
    }

    private String st(String str, double d) {
        return str + BundleUtil.UNDERLINE_TAG + d + BundleUtil.UNDERLINE_TAG + System.currentTimeMillis();
    }

    public String st(double[] dArr) {
        double d = dArr[0];
        if (d != 0.0d) {
            return new BigDecimal(dArr[1] / d).setScale(2, RoundingMode.HALF_UP).toString();
        }
        return "-1.0";
    }

    public static String st(int i) {
        switch (i) {
            case 1:
                return "banner";
            case 2:
                return "interstitial";
            case 3:
            case 4:
                return "splash";
            case 5:
                return "native";
            case 6:
            default:
                return null;
            case 7:
                return MediationConstant.RIT_TYPE_REWARD_VIDEO;
            case 8:
                return "fullscreenVideo";
            case 9:
                return MediationConstant.RIT_TYPE_DRAW;
            case 10:
                return MediationConstant.RIT_TYPE_INTERSTITIAL_FULL;
        }
    }

    public void st(String str, JSONObject jSONObject, Map<String, Object> map) {
        if (!com.byazt.cm.ix.ix().an() || TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (ix(str, jSONObject2, map == null ? new HashMap<>() : map)) {
            try {
                jSONObject.putOpt("label", jSONObject2);
                if (map == null || map.get("cost_time") == null) {
                    return;
                }
                jSONObject.put("uvalueExcTime", map.get("cost_time"));
            } catch (JSONException e) {
                ax.st(e);
            }
        }
    }
}
