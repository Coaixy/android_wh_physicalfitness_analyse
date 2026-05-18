package com.byazt.cm;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.byazt.de.eb;
import com.byazt.kz.k;
import com.byazt.mjm.ax;
import com.byazt.mjm.re;
import com.byazt.ys.c;
import com.byazt.ys.jf;
import com.byazt.ys.qj;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_IGNORE_BACKGROUND_RENDERSTALL, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static final st tp = new st();
    public String ab;
    public Object by;
    public JSONObject c;
    public String dm;
    public boolean dw;
    public String gi;
    public ax gu;
    public String[] ix;
    public long j;
    public String k;
    public String l;
    public boolean lg;
    public String m;
    public boolean mp;
    public List<String> p;
    public re q;
    public boolean qj;
    public String sl;
    public String t;
    public final Map<String, Float> uh;
    public com.byazt.gs.l ut;
    public Map<String, String> v;
    public com.byazt.eqa.st wy;
    public boolean x;
    public PluginValueSet y;
    public final Map<String, Integer> yq;
    public boolean z;
    public int[] zw;
    public int st = 0;
    public boolean eb = true;
    public boolean re = false;
    public boolean mi = false;
    public Set<String> ax = new HashSet();
    public Map<String, Map<String, String>> ek = new HashMap();
    public Map<String, Map<String, String>> e = new HashMap();
    public boolean iy = false;
    public final Map<String, Object> f = new jf();
    public long g = -1;
    public Map<String, Object> jf = new ConcurrentHashMap();
    public Map<String, Object> i = new ConcurrentHashMap();
    public int vr = -1;

    private st() {
        HashMap hashMap = new HashMap();
        this.yq = hashMap;
        this.uh = new ConcurrentHashMap();
        if (ix.ix().tp()) {
            hashMap.put(MediationConstant.KEY_USE_POLICY_AD_GAP, 1);
            hashMap.put(MediationConstant.KEY_USE_POLICY_AD_LOAD, 1);
            hashMap.put(MediationConstant.KEY_USE_POLICY_SECTION_ID, 1);
            hashMap.put(MediationConstant.KEY_USE_POLICY_PAGE_ID, 1);
            hashMap.put("custom", 1);
        }
    }

    public static st v() {
        return tp;
    }

    public boolean ab() {
        return this.qj;
    }

    public boolean ax() {
        return this.mi;
    }

    public List<String> c() {
        return this.p;
    }

    public String dm() {
        if (("com.union_test.toutiao".equals(ix.getContext().getPackageName()) && "5001121".equals(this.l)) || ("com.bytedance.mediation_demo".equals(ix.getContext().getPackageName()) && "5001121".equals(this.l))) {
            try {
                return qj.st("tt_mediation_ppe_info", ix.getContext()).ix("tt_ppe_content");
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public boolean dw() {
        return this.x;
    }

    public Map<String, String> e() {
        return this.v;
    }

    public long eb() {
        return this.j;
    }

    public String ek() {
        return this.m;
    }

    public String f() {
        return this.k;
    }

    public re g() {
        return this.q;
    }

    public JSONObject gi() {
        return this.c;
    }

    public void i() {
        this.gu = ax.st(v().ix());
    }

    public com.byazt.gs.l ix() {
        if (this.ut == null) {
            k st = k.st();
            eb.st(st);
            this.ut = com.byazt.gs.l.st(st.ix());
        }
        return this.ut;
    }

    public String iy() {
        return this.dm;
    }

    public ax jf() {
        if (this.gu == null) {
            this.gu = ax.st(v().ix());
        }
        return this.gu;
    }

    public Map<String, Integer> k() {
        return this.yq;
    }

    public long l() {
        long j = this.g;
        if (j != -1) {
            return j;
        }
        long ix = com.byazt.kn.st.st().ix();
        this.g = ix;
        return ix;
    }

    public boolean lg() {
        return "com.bytedance.mediation_demo_csj".equals(ix.getContext().getPackageName()) && m();
    }

    public boolean m() {
        String path = com.byazt.nt.ix.l(ix.getContext()).getPath();
        if (this.vr < 0) {
            if (new File(path + "/e2e.text").exists()) {
                this.vr = 1;
            } else {
                this.vr = 0;
            }
        }
        return this.vr > 0;
    }

    public boolean mi() {
        return this.lg;
    }

    public Map<String, Object> mp() {
        this.f.put(MediationConstant.KEY_GM_USB, com.byazt.az.eb.eb());
        return this.f;
    }

    public Map<String, Object> p() {
        return this.jf;
    }

    public String q() {
        if (!TextUtils.isEmpty(this.t)) {
            return this.t;
        }
        String st = qj.st((String) null, ix.getContext()).st();
        this.t = st;
        if (!TextUtils.isEmpty(st)) {
            return this.t;
        }
        String valueOf = String.valueOf(System.currentTimeMillis());
        qj.st((String) null, ix.getContext()).st(valueOf);
        this.t = valueOf;
        return valueOf;
    }

    public boolean qj() {
        return this.dw;
    }

    public String re() {
        return this.ab;
    }

    public String sl() {
        return this.l;
    }

    public void st(boolean z) {
        this.iy = z;
    }

    public boolean t() {
        return this.mp;
    }

    public Object ut() {
        return this.by;
    }

    public com.byazt.eqa.st vr() {
        return this.wy;
    }

    public boolean wy() {
        return this.z;
    }

    public Map<String, Object> x() {
        return this.i;
    }

    public PluginValueSet y() {
        PluginValueSet pluginValueSet = this.y;
        return pluginValueSet != null ? pluginValueSet : com.byazt.n.st.st().ix();
    }

    public String z() {
        return this.gi;
    }

    private static void lg(String str) {
        c.st(str, "appid不能为空");
    }

    public void eb(String str) {
        this.m = str;
    }

    public void k(boolean z) {
        this.mi = z;
    }

    public void mi(String str) {
        this.sl = str;
    }

    public void re(boolean z) {
        this.re = z;
    }

    public boolean st() {
        return this.iy;
    }

    public void eb(boolean z) {
        this.eb = z;
    }

    public void k(String str) {
        this.dm = str;
    }

    public void l(String str) {
        lg(str);
        this.l = str;
    }

    public void lg(boolean z) {
        this.qj = z;
    }

    public void mi(boolean z) {
        this.x = z;
    }

    public void re(String str) {
        if (TextUtils.isEmpty(str)) {
            str = st(ix.getContext());
        }
        this.k = str;
    }

    public void st(String str, float f) {
        this.uh.put(str, Float.valueOf(f));
    }

    public void dm(boolean z) {
        this.dw = z;
    }

    public float st(String str) {
        return this.uh.get(str).floatValue();
    }

    public void dm(String str) {
        this.gi = str;
    }

    public void l(boolean z) {
        this.mp = z;
    }

    public void st(long j) {
        com.byazt.kn.st.st().st(j);
    }

    public void ix(long j) {
        this.j = j;
    }

    public void l(Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        this.i.putAll(map);
    }

    public void st(Map<String, String> map) {
        this.v = map;
    }

    public void ix(String str) {
        this.ab = str;
    }

    public void st(int... iArr) {
        this.zw = iArr;
    }

    public static String st(Context context) {
        CharSequence charSequence;
        PackageManager packageManager = context.getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(context.getApplicationInfo().packageName, 0);
            if (applicationInfo == null) {
                charSequence = "";
            } else {
                charSequence = packageManager.getApplicationLabel(applicationInfo);
            }
            return (String) charSequence;
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
            return "";
        }
    }

    public void ix(boolean z) {
        this.lg = z;
    }

    public void m(boolean z) {
        this.z = z;
    }

    public void ix(Map<String, Object> map) {
        if (map == null || map.size() == 0) {
            return;
        }
        this.jf.putAll(map);
    }

    public void st(int i) {
        this.st = i;
    }

    public void st(String[] strArr) {
        this.ix = strArr;
    }

    public void st(re reVar, boolean z) {
        boolean equals;
        if (!z) {
            re reVar2 = this.q;
            if (reVar2 == null && reVar == null) {
                equals = true;
            } else {
                equals = (reVar2 == null || reVar == null) ? false : reVar2.equals(reVar);
            }
            this.q = reVar;
            if (equals) {
                return;
            }
            com.byazt.og.ix.st(ix.ix()).st().st(3);
            return;
        }
        this.q = reVar;
    }

    public void st(List<String> list) {
        this.p = list;
    }

    public void st(JSONObject jSONObject) {
        this.c = jSONObject;
    }

    public void st(PluginValueSet pluginValueSet) {
        this.y = pluginValueSet;
    }

    public void st(com.byazt.eqa.st stVar) {
        this.wy = stVar;
    }

    public void st(Object obj) {
        this.by = obj;
    }
}
