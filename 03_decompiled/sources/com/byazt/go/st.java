package com.byazt.go;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.ul.eb;
import com.byazt.ul.mi;
import com.byazt.ul.re;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1421, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static final ConcurrentHashMap<String, ix> st = new ConcurrentHashMap<>();
    public static volatile List<com.byazt.ul.l> ix = new ArrayList();
    public static ConcurrentHashMap<String, eb> l = new ConcurrentHashMap<>();

    public static mi ix(String str) {
        ConcurrentHashMap<String, ix> concurrentHashMap = st;
        ix ixVar = concurrentHashMap.get(str);
        if (ixVar != null) {
            return ixVar;
        }
        ix ixVar2 = new ix();
        concurrentHashMap.put(str, ixVar2);
        return ixVar2;
    }

    public static eb k(String str) {
        eb ebVar = l.get(str);
        if (ebVar == null && (ebVar = ix(str).ix()) != null) {
            l.put(str, ebVar);
        }
        return ebVar;
    }

    public static void l(String str) {
        ix(str).st();
    }

    public static mi st(com.byazt.ul.st stVar) {
        if (stVar == null || TextUtils.isEmpty(stVar.eb()) || stVar.getContext() == null) {
            ax.k("csj_log_error", "config or adLogFrom or context is null");
            return null;
        }
        ConcurrentHashMap<String, ix> concurrentHashMap = st;
        ix ixVar = concurrentHashMap.get(stVar.eb());
        if (ixVar == null) {
            ixVar = new ix(stVar);
        } else {
            ixVar.ix(stVar);
        }
        concurrentHashMap.put(stVar.eb(), ixVar);
        return ixVar;
    }

    public static void st(re reVar, String str) {
        ix(str).st(reVar);
    }

    public static void st(boolean z, String str) {
        ix(str).ix(z);
    }

    public static List<com.byazt.ul.l> st() {
        return ix;
    }

    public static void st(com.byazt.ul.l lVar) {
        if (lVar != null) {
            ix.add(lVar);
        }
    }

    public static boolean st(String str) {
        ix ixVar = st.get(str);
        return ixVar == null || ixVar.ix() == null || ixVar.l() == null || ixVar.k() == null;
    }

    public static void st(String str, boolean z) {
        st(false, str);
        ix(str).st(z);
    }

    public static void st(String str, String str2) {
        ix(str).st(str2);
    }

    public static void st(String str, String str2, List<String> list, boolean z, Map<String, String> map, JSONObject jSONObject) {
        ix(str).st(str2, list, z, map, jSONObject);
    }

    public static void st(com.byazt.ul.ix ixVar, String str) {
        ix(str).st(ixVar);
    }
}
