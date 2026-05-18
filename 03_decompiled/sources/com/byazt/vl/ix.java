package com.byazt.vl;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.hv.jf;
import com.byazt.ul.st;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.hihonor.adsdk.base.g.j.e.c;
import com.hihonor.adsdk.base.mediation.adn.AdnConfig;
import com.huawei.openalliance.ad.constant.br;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 445, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static List<com.byazt.st.st> dm;
    public static final Set<String> mi;
    public static final String st = UUID.randomUUID().toString();
    public static AtomicInteger ix = new AtomicInteger(0);
    public static String eb = "_create";
    public static final AtomicBoolean l = new AtomicBoolean(false);
    public static final AtomicBoolean k = new AtomicBoolean(false);
    public static final AtomicBoolean re = new AtomicBoolean(false);

    static {
        HashSet hashSet = new HashSet();
        mi = hashSet;
        hashSet.add("click_start");
        hashSet.add("download_start");
        hashSet.add("download_finish");
        hashSet.add("install_finish");
        hashSet.add("click");
        hashSet.add(br.b.V);
        dm = new CopyOnWriteArrayList();
    }

    private static void ix(Context context, boolean z) {
        if (context == null) {
            return;
        }
        int jz = jf.ix().jz();
        if (jz <= 0 || jz == Integer.MAX_VALUE) {
            jz = 100;
        }
        int ut = jf.ix().ut();
        if (ut > jz) {
            ut = 5;
            jz = 10;
        }
        com.byazt.go.st.st(new st.C0288st().l(com.byazt.cu.st.st(ut, jz)).st(com.byazt.cu.st.st(1, jz)).ix(com.byazt.cu.st.st(1, jz)).ix(z).st(AdnConfig.a.hnadsb).st(jf.ix().by()).st(context).st(new lg()).st(dm.st).st(jf.ix().uh()).st());
    }

    public static void k() {
        try {
            com.byazt.go.st.st(AdnConfig.a.hnadsb, false);
        } catch (Exception e) {
            com.byazt.hd.ax.k(eb, e.getMessage());
        }
    }

    public static com.byazt.re.st l() {
        return t.st;
    }

    public static void st(Context context, boolean z) {
        if (l.compareAndSet(false, true)) {
            ix(context, z);
            com.byazt.hd.lg.st().postDelayed(new Runnable() { // from class: com.byazt.vl.ix.1
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.go.st.l(AdnConfig.a.hnadsb);
                    ix.k.set(true);
                }
            }, com.byazt.hv.dm.iy().mi() ? SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US : 30000L);
        }
    }

    public static void st() {
        com.byazt.go.st.st(false, AdnConfig.a.hnadsb);
    }

    public static void st(com.byazt.st.st stVar, String str, int i) {
        if (jf.ix().pr()) {
            return;
        }
        if (com.byazt.go.st.st(AdnConfig.a.hnadsb)) {
            dm.add(stVar);
            com.byazt.nj.l.st(stVar);
            st(jf.getContext(), com.byazt.zq.ix.l());
        } else {
            st(stVar);
            com.byazt.nj.l.st(stVar);
        }
    }

    private static void st(com.byazt.ul.ix ixVar) {
        if (re.compareAndSet(false, true) && !dm.isEmpty()) {
            int size = dm.size();
            for (int i = 0; i < size; i++) {
                com.byazt.go.st.st(dm.get(i), AdnConfig.a.hnadsb);
            }
            dm.clear();
        }
        com.byazt.go.st.st(ixVar, AdnConfig.a.hnadsb);
    }

    public static void ix() {
        com.byazt.go.st.st(dm.st, AdnConfig.a.hnadsb);
    }

    private static void st(String str, com.byazt.st.st stVar) {
        if (jf.ix().z()) {
            try {
                stVar.l(com.byazt.bw.st.ix(str));
            } catch (Exception e) {
                com.byazt.hd.ax.l(e.getMessage());
            }
        }
    }

    public static void st(com.byazt.zc.st stVar, String str) {
        if (!jf.ix().pr() || mi.contains(str)) {
            com.byazt.st.st stVar2 = new com.byazt.st.st(stVar.k(), stVar);
            stVar2.ix(stVar.re() ? (byte) 1 : (byte) 2);
            stVar2.st((byte) 0);
            st(stVar.l(), stVar2);
            if (com.byazt.go.st.st(AdnConfig.a.hnadsb)) {
                dm.add(stVar2);
                com.byazt.nj.l.st(stVar2);
                st(jf.getContext(), com.byazt.zq.ix.l());
            } else {
                st(stVar2);
                com.byazt.nj.l.st(stVar2);
            }
        }
    }

    public static void st(String str, List<String> list, boolean z, Map<String, String> map, JSONObject jSONObject) {
        if (list == null || list.size() == 0) {
            return;
        }
        list.size();
        if (com.byazt.go.st.st(AdnConfig.a.hnadsb)) {
            st(jf.getContext(), com.byazt.zq.ix.l());
        }
        com.byazt.go.st.st(AdnConfig.a.hnadsb, str, st(list, com.byazt.iv.v.l(false)), z, map, jSONObject);
    }

    public static List<String> st(List<String> list, String str) {
        if (list != null && list.size() != 0 && !TextUtils.isEmpty(str)) {
            ArrayList arrayList = new ArrayList(list);
            list = new ArrayList<>();
            for (int i = 0; i < arrayList.size(); i++) {
                String str2 = (String) arrayList.get(i);
                if (!TextUtils.isEmpty(str2)) {
                    if (str2.contains("{OAID}") || str2.contains(c.hnadsk)) {
                        str2 = str2.replace("{OAID}", str).replace(c.hnadsk, str);
                    }
                    list.add(str2);
                }
            }
        }
        return list;
    }

    public static void st(String str) {
        if (com.byazt.go.st.st(AdnConfig.a.hnadsb)) {
            st(jf.getContext(), com.byazt.zq.ix.l());
        }
        com.byazt.go.st.st(AdnConfig.a.hnadsb, str);
    }
}
