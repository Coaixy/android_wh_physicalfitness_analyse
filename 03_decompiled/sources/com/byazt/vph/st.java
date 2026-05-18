package com.byazt.vph;

import android.text.TextUtils;
import com.byazt.lq.ix;
import com.byazt.wg.k;
import java.util.List;
import java.util.Map;

@com.byazt.od.st(st = {0, 1, 2264, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static void st(Map<String, Object> map, String str) {
        ix ixVar;
        List<com.byazt.nu.st> list;
        if (map == null || TextUtils.isEmpty(str)) {
            return;
        }
        com.byazt.wg.st context = k.st(1).getContext(str);
        if (!(context instanceof ix) || (list = (ixVar = (ix) context).lg) == null || list.isEmpty()) {
            return;
        }
        map.put("node_line", com.byazt.nu.ix.st(list));
        map.put("node_line_detail", com.byazt.nu.ix.ix(list));
        map.put("unexpected_type", Integer.valueOf(ixVar.m));
        if (!TextUtils.isEmpty(ixVar.st())) {
            map.put("ad_show_id", ixVar.st());
        }
        if (TextUtils.isEmpty(ixVar.st)) {
            return;
        }
        map.put("ad_load_id", ixVar.st);
    }
}
