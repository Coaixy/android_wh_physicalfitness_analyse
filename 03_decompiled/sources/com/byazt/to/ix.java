package com.byazt.to;

import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebResourceResponse;
import com.byazt.hd.ax;
import com.byazt.id.lg;
import com.byazt.oq.st;
import com.byazt.qh.m;
import com.igexin.push.g.s;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 669, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static Object st = new Object();

    public static boolean eb() {
        return eb.ix().k();
    }

    public static void ix() {
        try {
            dm.k();
            File mi = eb.mi();
            if (mi == null || !mi.exists()) {
                return;
            }
            if (mi.getParentFile() != null) {
                com.byazt.hd.mi.l(mi.getParentFile());
            } else {
                com.byazt.hd.mi.l(mi);
            }
        } catch (Throwable unused) {
        }
    }

    public static com.byazt.oq.st k() {
        return eb.ix().eb();
    }

    public static String l() {
        return re.l();
    }

    @Deprecated
    private static String re() {
        com.byazt.oq.st k = k();
        if (k == null) {
            return null;
        }
        return k.k();
    }

    private static File eb(String str) {
        List<Pair<String, String>> ix;
        st.ix eb = k().eb();
        if (eb == null || (ix = eb.ix()) == null || ix.size() <= 0) {
            return null;
        }
        for (Pair<String, String> pair : ix) {
            Object obj = pair.second;
            if (obj != null && ((String) obj).equals(str)) {
                return new File(eb.mi(), (String) pair.first);
            }
        }
        return null;
    }

    private static File k(String str) {
        if (!eb()) {
            return null;
        }
        for (st.C0243st c0243st : k().getResources()) {
            if (c0243st.st() != null && c0243st.st().equals(str)) {
                File file = new File(eb.mi(), com.byazt.hd.re.ix(c0243st.st()));
                String st2 = com.byazt.hd.re.st(file);
                if (c0243st.ix() == null || !c0243st.ix().equals(st2)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    private static boolean l(String str) {
        com.byazt.oq.st k;
        List<st.C0243st> resources;
        if (!eb() || (k = k()) == null || (resources = k.getResources()) == null) {
            return false;
        }
        for (st.C0243st c0243st : resources) {
            if (c0243st != null && TextUtils.equals(str, c0243st.st())) {
                return true;
            }
        }
        return false;
    }

    public static void st() {
        eb.ix();
    }

    public static void st(com.byazt.oq.k kVar) {
        mi.st().st(kVar, kVar.re);
    }

    public static Set<com.byazt.oq.ix> st(String str, boolean z) {
        final Set<com.byazt.oq.ix> ix = mi.st().ix(str);
        if (ix != null && ix.size() > 0) {
            if (z) {
                com.byazt.qh.eb.st(new lg("updateTmplTime") { // from class: com.byazt.to.ix.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ix.ix((Set<com.byazt.oq.ix>) ix);
                    }
                }, 5);
            } else {
                ix(ix);
            }
        }
        return ix;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(Set<com.byazt.oq.ix> set) {
        try {
            for (com.byazt.oq.ix ixVar : set) {
                ixVar.st(Long.valueOf(System.currentTimeMillis()));
                re.st().st(ixVar, true);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean l(JSONObject jSONObject) {
        Object opt;
        if (jSONObject == null) {
            return false;
        }
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("creatives");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                    if (optJSONObject == null || (opt = optJSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(opt.toString())) {
                        return false;
                    }
                }
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static com.byazt.oq.ix st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.byazt.oq.ix st2 = mi.st().st(str);
        if (st2 != null) {
            st2.st(Long.valueOf(System.currentTimeMillis()));
            st(st2);
        }
        return st2;
    }

    public static String ix(String str) {
        com.byazt.oq.st stVar;
        com.byazt.oq.st k = k();
        if (k == null) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            Map<String, com.byazt.oq.st> st2 = k.st();
            if (st2 == null || st2.size() <= 0 || (stVar = st2.get(str)) == null) {
                return null;
            }
            return stVar.k();
        }
        return re();
    }

    private static void st(final com.byazt.oq.ix ixVar) {
        com.byazt.qh.eb.st(new lg("updateTmplTime") { // from class: com.byazt.to.ix.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (ix.st) {
                    re.st().st(ixVar, true);
                }
            }
        }, 10);
    }

    public static st st(String str, m.st stVar, String str2, String str3) {
        File file;
        st stVar2 = new st();
        if (TextUtils.isEmpty(str3)) {
            file = null;
        } else {
            file = ix(str3, str);
            if (file != null) {
                stVar2.st(1);
            }
        }
        if (file == null && (file = eb(str)) != null) {
            stVar2.st(3);
        }
        if (file == null && (file = k(str)) != null) {
            stVar2.st(2);
        }
        if (!TextUtils.isEmpty(str3)) {
            if (!st(str, str3)) {
                stVar2.st(4);
            }
        } else if (!l(str)) {
            stVar2.st(6);
        }
        stVar2.getType();
        if (file != null) {
            try {
                stVar2.st(new WebResourceResponse(stVar.getType(), s.b, new FileInputStream(file)));
            } catch (Throwable th) {
                ax.l("TTDynamic", "get html WebResourceResponse error", th);
            }
        }
        return stVar2;
    }

    private static File ix(String str, String str2) {
        com.byazt.oq.st stVar;
        com.byazt.oq.st k = k();
        if (k == null || !eb()) {
            return null;
        }
        Map<String, com.byazt.oq.st> st2 = k.st();
        if (st2.size() == 0 || (stVar = st2.get(str)) == null) {
            return null;
        }
        for (st.C0243st c0243st : stVar.getResources()) {
            if (c0243st.st() != null && c0243st.st().equals(str2)) {
                File file = new File(eb.mi(), com.byazt.hd.re.ix(c0243st.st()));
                String st3 = com.byazt.hd.re.st(file);
                if (c0243st.ix() == null || !c0243st.ix().equals(st3)) {
                    return null;
                }
                return file;
            }
        }
        return null;
    }

    public static boolean ix(JSONObject jSONObject) {
        Object opt;
        return (jSONObject == null || (opt = jSONObject.opt("xTemplate")) == null || TextUtils.isEmpty(opt.toString())) ? false : true;
    }

    private static boolean st(String str, String str2) {
        com.byazt.oq.st k;
        com.byazt.oq.st stVar;
        if (!eb() || (k = k()) == null) {
            return false;
        }
        Map<String, com.byazt.oq.st> st2 = k.st();
        if (st2.size() == 0 || (stVar = st2.get(str2)) == null) {
            return false;
        }
        for (st.C0243st c0243st : stVar.getResources()) {
            if (c0243st != null && TextUtils.equals(str, c0243st.st())) {
                return true;
            }
        }
        return false;
    }

    public static boolean st(JSONObject jSONObject) {
        Object opt;
        return (jSONObject == null || (opt = jSONObject.opt("template_Plugin")) == null || TextUtils.isEmpty(opt.toString())) ? false : true;
    }
}
