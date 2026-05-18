package com.byazt.nj;

import android.util.SparseArray;
import com.byazt.hd.ax;
import com.byazt.hd.p;
import com.byazt.hv.jf;
import com.byazt.kz.k;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 974, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements Function<SparseArray<Object>, Object> {
    public static Function<SparseArray<Object>, Object> st;

    @com.byazt.od.st(st = {0, 1, 974, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static class st {
        public static final l st = new l();
    }

    private static void ix() {
        if (st == null) {
            return;
        }
        p.st().st(true);
        p.st().st(new p.st() { // from class: com.byazt.nj.l.1
            @Override // com.byazt.hd.p.st
            public void st(int i, Map<String, Object> map) {
                if (map != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        for (String str : map.keySet()) {
                            jSONObject.put(str, map.get(str));
                        }
                        l.st(1, jSONObject);
                    } catch (Exception e) {
                        ax.st(e);
                    }
                }
            }
        });
    }

    public static l st() {
        return st.st;
    }

    private l() {
    }

    public static void st(Function<SparseArray<Object>, Object> function) {
        st = function;
        ix();
    }

    public static void st(com.byazt.st.st stVar) {
        if (st != null) {
            k st2 = k.st();
            st2.st(10001).st(Void.class);
            st2.st(20001, stVar.mi());
            st.apply(st2.ix());
        }
    }

    public static void st(int i, JSONObject jSONObject) {
        if (st != null) {
            k st2 = k.st();
            st2.st(10005).st(Void.class);
            st2.st(20004, Integer.valueOf(i));
            st2.st(20005, jSONObject);
            st.apply(st2.ix());
        }
    }

    private void st(Map<String, String> map) {
        com.byazt.yk.l lVar = jf.ix().l;
        if (map == null || lVar == null) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            lVar.put(key + "_qa_modify_setting", entry.getValue());
        }
    }

    @Override // java.util.function.Function
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        if (ix.intValue(-99999987) != 10003) {
            return null;
        }
        st((Map<String, String>) ix.objectValue(20003, Map.class));
        return null;
    }
}
