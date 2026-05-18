package com.byazt.bgu;

import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.byazt.hd.ax;
import com.byazt.yyx.sl;
import com.huawei.openalliance.ad.constant.ai;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_FAIL, 57})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class lg {

    @com.byazt.od.st(st = {0, 1, TbsListener.ErrorCode.TPATCH_FAIL, ai.s})
    public static class st {
        public static lg st = new lg();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SharedPreferences l() {
        return com.byazt.zx.k.st(sl.getContext(), "sp_ad_download_event", 0);
    }

    @NonNull
    public ConcurrentHashMap<Long, com.byazt.js.ix> ix() {
        ConcurrentHashMap<Long, com.byazt.js.ix> concurrentHashMap = new ConcurrentHashMap<>();
        Map<String, ?> all = l().getAll();
        if (all == null) {
            return concurrentHashMap;
        }
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (entry.getValue() != null) {
                try {
                    Long valueOf = Long.valueOf(entry.getKey());
                    long longValue = valueOf.longValue();
                    com.byazt.js.ix ix = com.byazt.js.ix.ix(new JSONObject(String.valueOf(entry.getValue())));
                    if (longValue > 0 && ix != null) {
                        concurrentHashMap.put(valueOf, ix);
                    }
                } catch (Exception e) {
                    ax.st(e);
                }
            }
        }
        return concurrentHashMap;
    }

    private lg() {
    }

    public static lg st() {
        return st.st;
    }

    public void st(com.byazt.js.ix ixVar) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ixVar);
        st((Collection<com.byazt.js.ix>) arrayList);
    }

    public synchronized void st(final Collection<com.byazt.js.ix> collection) {
        if (collection != null) {
            if (!collection.isEmpty()) {
                com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.bgu.lg.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SharedPreferences.Editor edit = lg.this.l().edit();
                        for (com.byazt.js.ix ixVar : collection) {
                            if (ixVar != null && ixVar.ix() != 0) {
                                edit.putString(String.valueOf(ixVar.ix()), ixVar.tf().toString());
                            }
                        }
                        edit.apply();
                    }
                }, true);
            }
        }
    }

    public void st(final List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        com.byazt.mk.eb.st().st(new Runnable() { // from class: com.byazt.bgu.lg.2
            @Override // java.lang.Runnable
            public void run() {
                SharedPreferences.Editor edit = lg.this.l().edit();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    edit.remove((String) it.next());
                }
                edit.apply();
            }
        }, true);
    }
}
