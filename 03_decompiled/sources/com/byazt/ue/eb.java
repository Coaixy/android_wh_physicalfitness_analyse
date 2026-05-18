package com.byazt.ue;

import android.text.TextUtils;
import com.byazt.hv.f;
import com.byazt.iv.v;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@com.byazt.od.st(st = {0, 1, 1589, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public static final List<String> st = new ArrayList(Arrays.asList("1", "3", "2"));

    public static String st(String str) {
        str.hashCode();
        switch (str) {
            case "46000":
            case "46002":
            case "46004":
            case "46007":
            case "46008":
                return "1";
            case "46001":
            case "46006":
            case "46009":
                return "2";
            case "46003":
            case "46005":
            case "46011":
                return "3";
            default:
                return "0";
        }
    }

    public static String st() {
        String k = v.k();
        String eb = v.eb();
        String ax = f.ax();
        String e = f.e();
        if (!f.sl()) {
            return "5";
        }
        if (!TextUtils.isEmpty(k) && !TextUtils.isEmpty(eb)) {
            if (!TextUtils.isEmpty(ax) && !TextUtils.isEmpty(e)) {
                String st2 = st(k + eb);
                String st3 = st(ax + e);
                List<String> list = st;
                if (list.contains(st2) && list.contains(st3) && !st3.equals(st2)) {
                    return "6";
                }
                return list.contains(st2) ? st2 : list.contains(st3) ? st3 : "0";
            }
            return st(k + eb);
        }
        if (!TextUtils.isEmpty(ax) && !TextUtils.isEmpty(e)) {
            return st(ax + e);
        }
        return "4";
    }
}
