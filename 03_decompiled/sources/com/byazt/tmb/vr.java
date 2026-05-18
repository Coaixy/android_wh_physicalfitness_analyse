package com.byazt.tmb;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import com.byazt.iv.mi;
import com.byazt.lx.lg;
import com.byazt.pw.BaseConstants;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.openalliance.ad.constant.ba;
import com.tianmu.http.constant.HttpConstant;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, 188})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class vr {
    public static final Set<String> dm;
    public static final Set<String> eb;
    public static final Set<String> lg;
    public static boolean m;
    public static final Set<String> mi;
    public static final Set<String> re;
    public static volatile boolean sl;
    public static final Set<String> st;
    public static final Map<String, String> v;
    public int ix;
    public static final Set<String> l = new HashSet();
    public static final Set<String> k = new CopyOnWriteArraySet();

    static {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        eb = copyOnWriteArraySet;
        re = new CopyOnWriteArraySet();
        mi = new CopyOnWriteArraySet();
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        dm = copyOnWriteArraySet2;
        lg = new CopyOnWriteArraySet();
        m = false;
        v = new HashMap();
        st = new CopyOnWriteArraySet();
        sl = false;
        copyOnWriteArraySet2.addAll(Arrays.asList(".*thefatherofsalmon\\.com.*@3", ".*qallzmx\\.quicklyopen\\.com.*@3", ".*fastappjump-drcn\\.hispace\\.hicloud\\.com.*@3", ".*fastappjump-drcn\\.hispace\\.dbankcloud\\.cn.*@3"));
        copyOnWriteArraySet.addAll(Arrays.asList("^hap://app", "^hwfastapp://", ".*thefatherofsalmon\\.com.*", ".*qallzmx\\.quicklyopen\\.com.*", ".*fastappjump-drcn\\.hispace\\.hicloud\\.com.*", ".*fastappjump-drcn\\.hispace\\.dbankcloud\\.cn.*"));
    }

    public vr(JSONObject jSONObject) {
        this.ix = jSONObject.optInt("block_auto_open");
    }

    public static void ix(JSONObject jSONObject) {
        try {
            JSONArray optJSONArray = jSONObject.optJSONArray("turn_up_white_list");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                k.clear();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    String optString = optJSONArray.optString(i);
                    if (!TextUtils.isEmpty(optString)) {
                        k.add(optString);
                    }
                }
            }
        } catch (Exception unused) {
        }
        try {
            JSONArray optJSONArray2 = jSONObject.optJSONArray("turn_up_black_list_1");
            if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                eb.clear();
                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                    String optString2 = optJSONArray2.optString(i2);
                    if (!TextUtils.isEmpty(optString2)) {
                        eb.add(optString2);
                    }
                }
            }
        } catch (Exception unused2) {
        }
        try {
            JSONArray optJSONArray3 = jSONObject.optJSONArray("turn_up_black_list_2");
            if (optJSONArray3 != null && optJSONArray3.length() > 0) {
                re.clear();
                for (int i3 = 0; i3 < optJSONArray3.length(); i3++) {
                    String optString3 = optJSONArray3.optString(i3);
                    if (!TextUtils.isEmpty(optString3)) {
                        re.add(optString3);
                    }
                }
            }
        } catch (Exception unused3) {
        }
        JSONObject optJSONObject = jSONObject.optJSONObject("app_common_config");
        if (optJSONObject != null) {
            try {
                JSONArray optJSONArray4 = optJSONObject.optJSONArray("url_report_rule_list");
                if (optJSONArray4 != null && optJSONArray4.length() > 0) {
                    mi.clear();
                    for (int i4 = 0; i4 < optJSONArray4.length(); i4++) {
                        String optString4 = optJSONArray4.optString(i4);
                        if (!TextUtils.isEmpty(optString4)) {
                            mi.add(optString4);
                        }
                    }
                }
                JSONArray optJSONArray5 = optJSONObject.optJSONArray("net_url_block_list");
                if (optJSONArray5 != null && optJSONArray5.length() > 0) {
                    dm.clear();
                    for (int i5 = 0; i5 < optJSONArray5.length(); i5++) {
                        String optString5 = optJSONArray5.optString(i5);
                        if (!TextUtils.isEmpty(optString5)) {
                            dm.add(optString5);
                        }
                    }
                }
                JSONArray optJSONArray6 = optJSONObject.optJSONArray("dialog_black_list");
                if (optJSONArray6 != null && optJSONArray6.length() > 0) {
                    lg.clear();
                    for (int i6 = 0; i6 < optJSONArray6.length(); i6++) {
                        String optString6 = optJSONArray6.optString(i6);
                        if (!TextUtils.isEmpty(optString6)) {
                            lg.add(optString6);
                        }
                    }
                }
            } catch (Exception unused4) {
            }
        }
        m = true;
    }

    public void st(JSONObject jSONObject) {
        try {
            jSONObject.put("block_auto_open", this.ix);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
    }

    public static void st(com.byazt.yk.l lVar) {
        lVar.put("turn_up_white_list", k);
        lVar.put("turn_up_black_list_1", eb);
        lVar.put("turn_up_black_list_2", re);
        lVar.put("url_report_rule_list", mi);
        lVar.put("net_url_block_list", dm);
        lVar.put("_turn_up_is_get_list", m);
        lVar.put("dialog_black_list", lg);
    }

    public static int st(zw zwVar) {
        vr vt;
        if (zwVar == null || (vt = zwVar.vt()) == null) {
            return 0;
        }
        return vt.ix;
    }

    public static boolean st(WebView webView, AtomicInteger atomicInteger, com.byazt.hv.mp mpVar, String str, boolean z, boolean z2) {
        if (!str.startsWith("bytedance") && !str.startsWith("nativeapp") && !str.startsWith("bds")) {
            if (!com.byazt.iv.uh.st(str, atomicInteger) && st(webView, atomicInteger, str, true)) {
                return true;
            }
            if (mpVar == null || !TextUtils.isEmpty(ix(str, l)) || !TextUtils.isEmpty(ix(str, k))) {
                return false;
            }
            String ix = ix(str, mi);
            if (!TextUtils.isEmpty(ix)) {
                ix(mpVar.dm(), str, ix);
            }
            String st2 = st(str, mpVar.eb(z2), z, z2);
            if (!TextUtils.isEmpty(st2) && m) {
                st(mpVar.dm(), str, st2);
            }
            if (!TextUtils.isEmpty(st2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean st(WebView webView, AtomicInteger atomicInteger, String str, boolean z) {
        if (TextUtils.isEmpty(str) || webView == null) {
            return false;
        }
        final String[] strArr = {""};
        try {
            final String path = Uri.parse(str).getPath();
            Map<String, String> map = v;
            if (map.containsKey(path)) {
                return st(atomicInteger, map.get(path), str, webView, z);
            }
            if (!sl) {
                for (String str2 : com.byazt.iv.vr.st("cloud_path_check_res").get("cloud_path_check_res", new HashSet())) {
                    if (!TextUtils.isEmpty(str2)) {
                        String[] split = str2.split(",");
                        v.put(split[0], split[1]);
                    }
                }
                Map<String, String> map2 = v;
                if (map2.containsKey(path)) {
                    return st(atomicInteger, map2.get(path), str, webView, z);
                }
            }
            com.byazt.rf.eb ix = com.byazt.xn.eb.st().ix().ix();
            ix.st(Uri.parse("https://scc.bytedance.com/scc_sdk/url_scan_v4").buildUpon().appendQueryParameter("aid", "1181").appendQueryParameter("device_platform", "android").appendQueryParameter("device_id", com.byazt.hv.f.l()).appendQueryParameter("scc_mode", "raw").appendQueryParameter("scc_from", "App").toString());
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ts", System.currentTimeMillis());
            jSONObject.put(a.InterfaceC0463a.hnadsd, "common");
            jSONObject.put("url", str);
            jSONObject.put(BaseConstants.EVENT_LABEL_EXTRA, "");
            ix.st(jSONObject);
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            ix.st(new com.byazt.ng.st() { // from class: com.byazt.tmb.vr.1
                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                    try {
                        strArr[0] = new JSONObject(ixVar.eb()).optJSONObject("data").optString("label");
                    } catch (Throwable unused) {
                    }
                    if (TextUtils.isEmpty(strArr[0])) {
                        return;
                    }
                    if (vr.v.size() > 1000) {
                        Iterator it = vr.v.entrySet().iterator();
                        for (int i = 0; i < 200; i++) {
                            it.next();
                            it.remove();
                        }
                    }
                    vr.v.put(path, strArr[0]);
                    if (!vr.sl) {
                        boolean unused2 = vr.sl = true;
                        com.byazt.hd.lg.st().postDelayed(new Runnable() { // from class: com.byazt.tmb.vr.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                com.byazt.yk.l st2 = com.byazt.iv.vr.st("cloud_path_check_res");
                                st2.clear();
                                HashSet hashSet = new HashSet();
                                for (Map.Entry entry : vr.v.entrySet()) {
                                    hashSet.add(((String) entry.getKey()) + "," + ((String) entry.getValue()));
                                }
                                st2.put("cloud_path_check_res", hashSet);
                                boolean unused3 = vr.sl = false;
                            }
                        }, 1800000L);
                    }
                    countDownLatch.countDown();
                }

                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, IOException iOException) {
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await();
            return st(atomicInteger, strArr[0], str, webView, z);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void ix(com.byazt.yk.l lVar) {
        Set<String> set = k;
        set.addAll(lVar.get("turn_up_white_list", set));
        Set<String> set2 = eb;
        set2.addAll(lVar.get("turn_up_black_list_1", set2));
        Set<String> set3 = re;
        set3.addAll(lVar.get("turn_up_black_list_2", set3));
        Set<String> set4 = mi;
        set4.addAll(lVar.get("url_report_rule_list", set4));
        Set<String> set5 = dm;
        set5.addAll(lVar.get("net_url_block_list", set5));
        m = lVar.get("_turn_up_is_get_list", false);
        Set<String> set6 = lg;
        set6.addAll(lVar.get("dialog_black_list", set6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String ix(String str, Set<String> set) {
        if (str == null) {
            return null;
        }
        try {
            for (String str2 : set) {
                if (!TextUtils.isEmpty(str2) && Pattern.compile(str2).matcher(str).find()) {
                    return str2;
                }
            }
            return null;
        } catch (Exception e) {
            com.byazt.hd.ax.k("JumpModel", e.getMessage());
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static boolean st(AtomicInteger atomicInteger, String str, String str2, WebView webView, boolean z) {
        String str3;
        if (webView == null || TextUtils.isEmpty(str) || atomicInteger == null) {
            return false;
        }
        if (atomicInteger.get() == 1) {
            return true;
        }
        switch (str.hashCode()) {
            case -284840886:
                str3 = "unknown";
                str.equals(str3);
                break;
            case 3181155:
                str3 = "gray";
                str.equals(str3);
                break;
            case 93818879:
                if (str.equals("black")) {
                    atomicInteger.set(1);
                    com.byazt.iv.mi.st(webView.getContext(), (String) null, true, (mi.st) null);
                    break;
                }
                break;
            case 113101865:
                str3 = "white";
                str.equals(str3);
                break;
        }
        return false;
    }

    public static void ix(final zw zwVar, final String str, final String str2) {
        com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.tmb.vr.4
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("url", str);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("aid", zwVar.bq());
                jSONObject2.put(ba.D, zwVar.yj());
                jSONObject2.put("req_id", zwVar.kr());
                jSONObject2.put("customer_id", com.byazt.iv.uh.ax(zwVar));
                jSONObject.putOpt(MediationConstant.KEY_EXTRA_INFO, jSONObject2.toString());
                jSONObject.putOpt("pattern", str2);
                return com.byazt.ir.ix.ix().st("stats_url_report_rule").dm(zwVar.oe()).ix(jSONObject.toString());
            }
        }, "stats_url_report_rule");
    }

    public static com.byazt.lx.lg ix() {
        return new com.byazt.lx.lg() { // from class: com.byazt.tmb.vr.5
            @Override // com.byazt.lx.lg
            public com.byazt.lx.e st(lg.st stVar) throws IOException {
                String str;
                com.byazt.lx.e st2 = stVar.st(stVar.st());
                String str2 = "";
                final String st3 = st2.st("csj-location-record", "");
                final String st4 = st2.st("csj-source-from", "");
                final String st5 = st2.st("csj-extra-info", "");
                if (st2.l() == 8848) {
                    final String eb2 = st2.eb();
                    com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.tmb.vr.5.1
                        @Override // com.byazt.lvb.st
                        public com.byazt.ir.st st() throws Exception {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.putOpt("url", eb2);
                            jSONObject.putOpt("sourceFrom", st4);
                            jSONObject.putOpt(MediationConstant.KEY_EXTRA_INFO, st5);
                            return com.byazt.ir.ix.ix().st("stats_net_block_url").ix(jSONObject.toString());
                        }
                    }, "stats_net_block_url");
                }
                int i = 0;
                try {
                    String[] st6 = vr.st(st3);
                    if (st6 == null || st6.length <= 1) {
                        str = "";
                    } else {
                        String str3 = st6[0];
                        try {
                            str = st6[st6.length - 1];
                            str2 = str3;
                        } catch (Exception unused) {
                            str = "";
                            str2 = str3;
                        }
                    }
                    try {
                        i = Integer.parseInt(st4);
                    } catch (Exception unused2) {
                    }
                } catch (Exception unused3) {
                    str = "";
                }
                final String str4 = str2;
                final String str5 = str;
                if (TextUtils.isEmpty(st3) || i == 0 || !TextUtils.isEmpty(vr.ix(str4, vr.k))) {
                    return st2;
                }
                com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.tmb.vr.5.2
                    @Override // com.byazt.lvb.st
                    public com.byazt.ir.st st() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.putOpt("url", st3);
                        jSONObject.putOpt("sourceFrom", st4);
                        jSONObject.putOpt("sourceUrl", str4);
                        jSONObject.putOpt("destUrl", str5);
                        jSONObject.putOpt(MediationConstant.KEY_EXTRA_INFO, st5);
                        return com.byazt.ir.ix.ix().st("stats_net_locations_url").ix(jSONObject.toString());
                    }
                }, "stats_net_locations_url");
                return st2;
            }
        };
    }

    public static boolean st(WebView webView, AtomicInteger atomicInteger, com.byazt.hv.mp mpVar, WebResourceRequest webResourceRequest, boolean z, boolean z2) {
        Uri url;
        if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) {
            return false;
        }
        return st(webView, atomicInteger, mpVar, url.toString(), z, z2);
    }

    public static boolean st(final com.byazt.hv.mp mpVar, final int i, final String str) {
        final String ix = ix(str, lg);
        boolean z = (m && TextUtils.isEmpty(ix)) ? false : true;
        final boolean z2 = z;
        com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.tmb.vr.2
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("url", str);
                    jSONObject.putOpt("type", Integer.valueOf(i));
                    jSONObject.putOpt("is_block", Boolean.valueOf(z2));
                    jSONObject.putOpt("is_get_setting", Boolean.valueOf(vr.m));
                    jSONObject.putOpt("pattern", ix);
                    jSONObject.putOpt("customer_id", com.byazt.iv.uh.ax(mpVar.dm()));
                    return com.byazt.ir.ix.ix().st("stats_dialog_report_rule").dm(mpVar.dm().oe()).ix(jSONObject.toString());
                } catch (Throwable unused) {
                    return com.byazt.ir.ix.ix();
                }
            }
        }, "stats_dialog_report_rule");
        return z;
    }

    private static String st(String str, int i, boolean z, boolean z2) {
        boolean z3 = (!z2 || str.startsWith("http://") || str.startsWith(HttpConstant.HTTPS)) ? false : true;
        if (i == 1) {
            if (m) {
                return ix(str, re);
            }
            return null;
        }
        if (i == 2) {
            if (!m) {
                if (z) {
                    return "local://no-setting";
                }
                return null;
            }
            if (z3) {
                return "local://short-internal";
            }
            String ix = ix(str, eb);
            if (!TextUtils.isEmpty(ix)) {
                return ix;
            }
            String ix2 = ix(str, re);
            if (TextUtils.isEmpty(ix2)) {
                return null;
            }
            return ix2;
        }
        if (i != 3) {
            return null;
        }
        if (z || !m) {
            return "local://preload-setting:" + m;
        }
        if (z3) {
            return "local://short-internal";
        }
        String ix3 = ix(str, eb);
        if (!TextUtils.isEmpty(ix3)) {
            return ix3;
        }
        String ix4 = ix(str, re);
        if (TextUtils.isEmpty(ix4)) {
            return null;
        }
        return ix4;
    }

    public static void st(final zw zwVar, final String str, final String str2) {
        com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.tmb.vr.3
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("url", str);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("aid", zwVar.bq());
                jSONObject2.put(ba.D, zwVar.yj());
                jSONObject2.put("req_id", zwVar.kr());
                jSONObject2.put("customer_id", com.byazt.iv.uh.ax(zwVar));
                jSONObject.putOpt(MediationConstant.KEY_EXTRA_INFO, jSONObject2.toString());
                jSONObject.putOpt("pattern", str2);
                return com.byazt.ir.ix.ix().st("stats_block_report").dm(zwVar.oe()).ix(jSONObject.toString());
            }
        }, "stats_block_report");
    }

    public static Set<String> st() {
        return dm;
    }

    public static String[] st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.substring(1, str.length() - 1).split(",");
    }
}
