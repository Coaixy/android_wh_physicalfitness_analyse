package com.byazt.md;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.byazt.aji.v;
import com.byazt.cr.p;
import com.byazt.dn.re;
import com.byazt.lr.l;
import com.byazt.qe.dm;
import com.byazt.tmb.zw;
import com.huawei.openalliance.ad.constant.br;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, AMapException.CODE_AMAP_CLIENT_OVER_PASSAREA_MAX_AREA_EXCEPTION, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static final HashSet<String> st = new HashSet<>(Arrays.asList("interactiveFinish", "nextVideoCancel", "haptic", "closeWidget", br.b.C, "openNewAdPage"));

    public static void st(v vVar, ix ixVar, zw zwVar, Context context, String str, re.st stVar, dm dmVar, l lVar) {
        Map<String, String> l;
        int i = 0;
        if (stVar == null) {
        }
        l = stVar.l();
        str.hashCode();
        switch (str) {
            case "nextVideoCancel":
                if (ixVar != null) {
                    ixVar.st();
                    break;
                }
                break;
            case "openNewAdPage":
                if (l != null) {
                    String str2 = l.get("second_page_type");
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            i = Integer.parseInt(str2);
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
                if (dmVar != null) {
                    dmVar.st(i);
                    break;
                }
                break;
            case "haptic":
                if (l != null) {
                    String str3 = l.get("params");
                    if (!TextUtils.isEmpty(str3)) {
                        try {
                            com.byazt.ij.l.st(new JSONObject(str3), context, zwVar);
                            break;
                        } catch (JSONException unused2) {
                            return;
                        }
                    }
                }
                break;
            case "closeWidget":
                if (dmVar != null) {
                    dmVar.eb();
                    break;
                }
                break;
            case "interactiveFinish":
                if (l != null) {
                    try {
                        i = p.st(zwVar, Integer.parseInt(l.get("reduce_duration")));
                    } catch (NumberFormatException unused3) {
                    }
                }
                if (vVar != null) {
                    vVar.ix(i);
                    break;
                }
                break;
            case "dismiss":
                if (lVar != null) {
                    lVar.ix(8);
                    break;
                }
                break;
        }
    }
}
