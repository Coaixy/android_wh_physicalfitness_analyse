package com.byazt.bw;

import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.nt.PluginConstants;
import com.byazt.pw.BaseConstants;
import com.byazt.ul.eb;
import com.byazt.ul.k;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.hihonor.adsdk.base.mediation.adn.AdnConfig;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.openalliance.ad.views.PPSLabelView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1227, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static final LinkedList<String> st = new LinkedList<>();
    public static final LinkedList<String> ix = new LinkedList<>();
    public static final LinkedList<String> l = new LinkedList<>();
    public static final LinkedList<String> k = new LinkedList<>();
    public static final Map<String, Integer> eb = new HashMap();
    public static String re = "upload_init";
    public static int mi = 0;
    public static int dm = 0;
    public static AtomicLong lg = new AtomicLong();
    public static AtomicLong m = new AtomicLong();

    public static void dm(com.byazt.ul.ix ixVar, eb ebVar) {
        if (ebVar == null || ebVar.k() == null || !ebVar.k().l()) {
            return;
        }
        try {
            com.byazt.qp.ix.st.st(System.currentTimeMillis() - ixVar.dm());
            ixVar.ix(System.currentTimeMillis());
            if (ixVar.k() == 0 && ebVar.k() != null && ebVar.k().ax()) {
                String st2 = st(ixVar, ebVar);
                if (l(st2)) {
                    return;
                }
                JSONObject mi2 = ixVar.mi();
                String optString = ixVar.mi().optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
                if (TextUtils.isEmpty(optString)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("save_success_labels", k(st2));
                    mi2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
                } else {
                    JSONObject jSONObject2 = new JSONObject(optString);
                    if (TextUtils.isEmpty(jSONObject2.optString("save_success_labels"))) {
                        jSONObject2.put("save_success_labels", k(st2));
                    }
                    mi2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
                }
            }
        } catch (Exception unused) {
        }
    }

    private static synchronized String eb(String str) {
        String sb;
        synchronized (st.class) {
            try {
                LinkedList<String> linkedList = l;
                if (linkedList.size() >= 10) {
                    linkedList.removeFirst();
                    linkedList.add(str);
                } else {
                    linkedList.add(str);
                }
                StringBuilder sb2 = new StringBuilder();
                Iterator<String> it = linkedList.iterator();
                while (it.hasNext()) {
                    sb2.append(it.next());
                    sb2.append(",");
                }
                sb = sb2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb;
    }

    public static synchronized String ix(String str) {
        String sb;
        synchronized (st.class) {
            try {
                LinkedList<String> linkedList = st;
                if (linkedList.size() >= 10) {
                    linkedList.removeFirst();
                    linkedList.add(str);
                } else {
                    linkedList.add(str);
                }
                StringBuilder sb2 = new StringBuilder();
                Iterator<String> it = linkedList.iterator();
                while (it.hasNext()) {
                    sb2.append(it.next());
                    sb2.append(",");
                }
                sb = sb2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb;
    }

    private static synchronized String k(String str) {
        String sb;
        synchronized (st.class) {
            try {
                LinkedList<String> linkedList = ix;
                if (linkedList.size() >= 10) {
                    linkedList.removeFirst();
                    linkedList.add(str);
                } else {
                    linkedList.add(str);
                }
                StringBuilder sb2 = new StringBuilder();
                Iterator<String> it = linkedList.iterator();
                while (it.hasNext()) {
                    sb2.append(it.next());
                    sb2.append(",");
                }
                sb = sb2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb;
    }

    public static boolean l(String str) {
        return false;
    }

    public static boolean lg(com.byazt.ul.ix ixVar, eb ebVar) {
        return ixVar != null && ixVar.k() == 0 && st(ebVar);
    }

    public static void mi(com.byazt.ul.ix ixVar, eb ebVar) {
        try {
            if (ixVar.k() == 0 && ebVar.k() != null && ebVar.k().ax()) {
                JSONObject mi2 = ixVar.mi();
                String st2 = st(ixVar, ebVar);
                if (l(st2)) {
                    return;
                }
                String optString = mi2.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
                if (TextUtils.isEmpty(optString)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("will_send_labels", eb(st2));
                    jSONObject.put("send_success_valid_labels", ix());
                    mi2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
                    return;
                }
                JSONObject jSONObject2 = new JSONObject(optString);
                if (TextUtils.isEmpty(jSONObject2.optString("will_send_labels"))) {
                    jSONObject2.put("will_send_labels", eb(st2));
                    jSONObject2.put("send_success_valid_labels", ix());
                }
                mi2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        } catch (Exception e) {
            ax.st(e);
        }
    }

    private static synchronized void re(String str) {
        synchronized (st.class) {
            LinkedList<String> linkedList = k;
            if (linkedList.size() < 10) {
                linkedList.add(str);
            } else {
                linkedList.removeFirst();
                linkedList.add(str);
            }
        }
    }

    public static boolean st(int i) {
        return i == 72 || i == 71;
    }

    public static String l(com.byazt.ul.ix ixVar, eb ebVar) {
        if (ebVar == null || ebVar.k() == null || !ebVar.k().st()) {
            return "";
        }
        String st2 = st(ixVar, ebVar);
        if (!TextUtils.isEmpty(st2)) {
            return "label:" + st2;
        }
        if (TextUtils.isEmpty(ix(ixVar, ebVar))) {
            return null;
        }
        return "type:" + ix(ixVar, ebVar);
    }

    public static synchronized int st(String str) {
        synchronized (st.class) {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            Map<String, Integer> map = eb;
            Integer num = map.get(str);
            if (num == null) {
                map.put(str, 1);
                return 1;
            }
            int intValue = num.intValue() + 1;
            map.put(str, Integer.valueOf(intValue));
            return intValue;
        }
    }

    public static String re(com.byazt.ul.ix ixVar, eb ebVar) {
        if (ixVar != null && ixVar.mi() != null && !ix(ebVar) && !k(ebVar)) {
            String optString = ixVar.mi().optString("log_extra");
            if (!TextUtils.isEmpty(optString)) {
                try {
                    return new JSONObject(optString).optString("req_id");
                } catch (JSONException e) {
                    ax.st(e);
                }
            }
        }
        return null;
    }

    public static synchronized int eb(com.byazt.ul.ix ixVar, eb ebVar) {
        synchronized (st.class) {
            if (ixVar != null) {
                if (ixVar.mi() != null) {
                    try {
                        return new JSONObject(ixVar.mi().optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA)).optInt("sdk_event_self_count");
                    } catch (Exception e) {
                        ax.st(e);
                        return 0;
                    }
                }
            }
            return 0;
        }
    }

    private static synchronized String ix() {
        String sb;
        synchronized (st.class) {
            try {
                StringBuilder sb2 = new StringBuilder();
                Iterator<String> it = k.iterator();
                while (it.hasNext()) {
                    sb2.append(it.next());
                    sb2.append(",");
                }
                sb = sb2.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb;
    }

    public static String k(com.byazt.ul.ix ixVar, eb ebVar) {
        if (ixVar != null && ixVar.mi() != null && ixVar.k() == 1) {
            JSONObject mi2 = ixVar.mi();
            String optString = mi2.optString("event_extra");
            String optString2 = mi2.optString(PluginConstants.KEY_PLUGIN_VERSION);
            try {
                return new JSONObject(optString).optInt("stats_index") + BundleUtil.UNDERLINE_TAG + optString2;
            } catch (JSONException e) {
                ax.st(e);
            }
        }
        return "-1";
    }

    public static boolean l(eb ebVar) {
        return ebVar != null && TextUtils.equals(ebVar.eb(), MediationConstant.ADN_PANGLE);
    }

    public static String st(com.byazt.ul.ix ixVar, eb ebVar) {
        if (ixVar == null || ixVar.mi() == null || ix(ebVar) || k(ebVar)) {
            return null;
        }
        if (ixVar.ix() == 3) {
            return ixVar.mi().optString("event");
        }
        return ixVar.mi().optString("label");
    }

    public static boolean l(com.byazt.ul.ix ixVar) {
        return ixVar != null && ixVar.k() == 0 && ixVar.eb() == 2;
    }

    public static int l(List<com.byazt.ul.ix> list, eb ebVar) {
        JSONObject mi2;
        String optString;
        if (list != null && list.size() == 1) {
            try {
                com.byazt.ul.ix ixVar = list.get(0);
                if (ixVar != null && ixVar.eb() == 1 && (mi2 = ixVar.mi()) != null && ixVar.k() == 0) {
                    JSONObject optJSONObject = mi2.optJSONObject("params");
                    if (optJSONObject == null) {
                        optString = mi2.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
                    } else {
                        optString = optJSONObject.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
                    }
                    JSONObject jSONObject = new JSONObject(optString);
                    int optInt = jSONObject.optInt("inner_appid", 0);
                    if (optInt != 0) {
                        jSONObject.remove("inner_appid");
                        if (optJSONObject == null) {
                            mi2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
                        } else {
                            optJSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject.toString());
                            mi2.put("params", optJSONObject);
                        }
                        return optInt;
                    }
                }
            } catch (Throwable th) {
                ax.st(th);
            }
        }
        return 0;
    }

    public static String ix(com.byazt.ul.ix ixVar, eb ebVar) {
        if (ixVar == null || ixVar.mi() == null || ix(ebVar) || k(ebVar)) {
            return null;
        }
        return ixVar.mi().optString("type");
    }

    public static boolean re(com.byazt.ul.ix ixVar) {
        return ixVar != null && ixVar.k() == 2 && ixVar.eb() == 3;
    }

    public static void st(List<com.byazt.ul.ix> list, String str) {
        com.byazt.ul.ix ixVar;
        JSONObject mi2;
        JSONObject mi3;
        if (list != null) {
            try {
                if (list.isEmpty() || (ixVar = list.get(0)) == null) {
                    return;
                }
                byte k2 = ixVar.k();
                if (k2 == 0) {
                    long incrementAndGet = lg.incrementAndGet();
                    for (com.byazt.ul.ix ixVar2 : list) {
                        if (ixVar2 != null && (mi2 = ixVar2.mi()) != null) {
                            String optString = mi2.optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA);
                            if (!TextUtils.isEmpty(optString)) {
                                mi2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, st(optString, incrementAndGet));
                            }
                        }
                    }
                    return;
                }
                if (k2 != 1) {
                    return;
                }
                long incrementAndGet2 = m.incrementAndGet();
                for (com.byazt.ul.ix ixVar3 : list) {
                    if (ixVar3 != null && (mi3 = ixVar3.mi()) != null) {
                        String optString2 = mi3.optString("event_extra");
                        if (!TextUtils.isEmpty(optString2)) {
                            mi3.put("event_extra", st(optString2, incrementAndGet2));
                        }
                    }
                }
            } catch (Throwable th) {
                ax.st(th);
            }
        }
    }

    public static boolean ix(eb ebVar) {
        return ebVar != null && TextUtils.equals(ebVar.eb(), "csj_mediation");
    }

    public static boolean eb(eb ebVar) {
        return st(ebVar) || l(ebVar);
    }

    public static boolean ix(List<com.byazt.ul.ix> list, eb ebVar) {
        com.byazt.ul.ix ixVar;
        return (list == null || list.size() == 0 || (ixVar = list.get(0)) == null || ixVar.k() != 0 || !st(ebVar)) ? false : true;
    }

    public static boolean k(eb ebVar) {
        return ebVar != null && TextUtils.equals(ebVar.eb(), "pgl_mediation");
    }

    public static boolean eb(com.byazt.ul.ix ixVar) {
        return ixVar != null && ixVar.k() == 1 && ixVar.eb() == 3;
    }

    public static boolean k(com.byazt.ul.ix ixVar) {
        return ixVar != null && ixVar.k() == 1 && ixVar.eb() == 2;
    }

    public static boolean ix(com.byazt.ul.ix ixVar) {
        return ixVar != null && ixVar.k() == 3 && ixVar.eb() == 2;
    }

    public static String ix(int i) {
        switch (i) {
            case 71:
                return "flush once";
            case 72:
                return "flush memory db";
            case 73:
                return "flush memory";
            case 74:
                return "new event";
            case 75:
            default:
                return "default";
            case 76:
                return "empty message";
            case 77:
                return "net error";
            case 78:
                return "direct upload";
        }
    }

    private static String st(String str, long j) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            jSONObject.put("upload_count", j);
            jSONObject.put("upload_ts", System.currentTimeMillis());
            return jSONObject.toString();
        } catch (Exception unused) {
            return str;
        }
    }

    public static String st(JSONObject jSONObject, eb ebVar) {
        if (jSONObject != null && !ix(ebVar) && !k(ebVar)) {
            String optString = jSONObject.optString("log_extra");
            if (!TextUtils.isEmpty(optString)) {
                try {
                    return new JSONObject(optString).optString("rit");
                } catch (JSONException e) {
                    ax.st(e);
                }
            }
        }
        return "";
    }

    public static void st(List<com.byazt.ul.ix> list, eb ebVar) {
        try {
            if (ebVar.k().l()) {
                for (com.byazt.ul.ix ixVar : list) {
                    if (ixVar != null && ixVar.lg() != 0) {
                        long currentTimeMillis = System.currentTimeMillis() - ixVar.lg();
                        com.byazt.xt.st stVar = com.byazt.qp.ix.st;
                        stVar.dm().incrementAndGet();
                        stVar.t().getAndAdd(currentTimeMillis);
                        ixVar.l(System.currentTimeMillis());
                    }
                    if (ixVar != null) {
                        mi(ixVar, ebVar);
                    }
                }
                com.byazt.qp.ix.st.m().getAndAdd(list.size());
            }
        } catch (Exception e) {
            ax.st(e);
        }
    }

    public static boolean st(eb ebVar) {
        return ebVar != null && TextUtils.equals(ebVar.eb(), AdnConfig.a.hnadsb);
    }

    public static void st(JSONObject jSONObject, com.byazt.st.st stVar, eb ebVar, int i) {
        k k2;
        if (ebVar != null && (k2 = ebVar.k()) != null && k2.st() && eb(ebVar)) {
            jSONObject.optString("label");
        }
    }

    public static void st(List<com.byazt.ul.ix> list, int i, String str, eb ebVar) {
        k k2;
        if (ebVar == null || (k2 = ebVar.k()) == null || !k2.st() || list == null || ix(ebVar) || k(ebVar)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        for (com.byazt.ul.ix ixVar : list) {
            if (ixVar.k() == 0) {
                JSONObject mi2 = ixVar.mi();
                String st2 = st(ixVar, ebVar);
                if (ixVar.ix() == 3) {
                    if (mi2 != null) {
                        st2 = mi2.optString("event");
                    }
                    sb.append(" [v3:");
                    sb.append(st2);
                    sb.append("] ");
                } else {
                    long st3 = st(ebVar, ixVar);
                    int eb2 = eb(ixVar, ebVar);
                    sb.append(" [");
                    sb.append(st3);
                    sb.append(BundleUtil.UNDERLINE_TAG);
                    sb.append(st2);
                    if (eb2 == 0) {
                        sb.append("] ");
                    } else {
                        sb.append(BundleUtil.UNDERLINE_TAG);
                        sb.append(eb2);
                        sb.append("] ");
                    }
                }
                z = true;
            } else if (ixVar.k() == 1) {
                String ix2 = ix(ixVar, ebVar);
                String k3 = k(ixVar, ebVar);
                sb.append(" [");
                sb.append(k3);
                sb.append(BundleUtil.UNDERLINE_TAG);
                sb.append(ix2);
                sb.append("] ");
            }
        }
        if (z) {
            l.ix("_upload", "ads:" + ((Object) sb) + ix(i) + "," + str + ",total:" + list.size(), ebVar);
            return;
        }
        l.ix("_upload", "stats:" + ((Object) sb) + ix(i) + "," + str + ",total:" + list.size(), ebVar);
    }

    public static boolean st(com.byazt.ul.ix ixVar) {
        return ixVar != null && ixVar.k() == 0 && ixVar.eb() == 1;
    }

    private static void st(com.byazt.ul.ix ixVar, String str, k kVar, eb ebVar) {
        String st2 = st(ixVar, ebVar);
        if (l(st2)) {
            return;
        }
        String re2 = re(ixVar, ebVar);
        if (ixVar.k() == 0 && kVar.ax()) {
            re(st2 + BundleUtil.UNDERLINE_TAG + re2 + BundleUtil.UNDERLINE_TAG + str);
        }
    }

    public static long st(eb ebVar, com.byazt.ul.ix ixVar) {
        if (ixVar != null && ixVar.mi() != null) {
            try {
                return new JSONObject(ixVar.mi().optString(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA)).optLong("sdk_event_index");
            } catch (Exception e) {
                l.l(e.getMessage(), ebVar);
            }
        }
        return 0L;
    }

    public static void st(boolean z, int i, String str, String str2, int i2, String str3) {
        mi++;
        if (z) {
            dm++;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("suc", z);
            jSONObject.put("scnt", dm);
            jSONObject.put("acnt", mi);
            jSONObject.put("code", i);
            jSONObject.put("reqid", str2);
            jSONObject.put("len:", i2);
            jSONObject.put("rit", str3);
            jSONObject.put("msg", str);
            k k2 = com.byazt.go.st.ix(AdnConfig.a.hnadsb).k();
            if (k2 != null) {
                jSONObject.put("url", k2.sl().re());
            } else {
                jSONObject.put("url", "emptyurl");
            }
            re = jSONObject.toString();
        } catch (Exception unused) {
            re = "unknown_json";
        }
    }

    public static String st() {
        return re;
    }

    public static void st(com.byazt.ul.ix ixVar, eb ebVar, String str) {
        k k2;
        if (ix(ebVar) || ebVar == null || k(ebVar) || (k2 = com.byazt.go.st.ix(ebVar.eb()).k()) == null || !k2.st()) {
            return;
        }
        if (!TextUtils.isEmpty(ix(ixVar, ebVar))) {
            k(ixVar, ebVar);
        }
        if (TextUtils.isEmpty(st(ixVar, ebVar))) {
            return;
        }
        st(ebVar, ixVar);
    }

    public static void st(List<com.byazt.ul.ix> list, eb ebVar, String str) {
        if (ebVar == null) {
            return;
        }
        try {
            k k2 = ebVar.k();
            if (k2 == null || !k2.st()) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            for (com.byazt.ul.ix ixVar : list) {
                if (ixVar.k() == 1) {
                    sb.append(ix(ixVar, ebVar));
                    sb.append(BundleUtil.UNDERLINE_TAG);
                    sb.append(k(ixVar, ebVar));
                    sb.append("; ");
                } else if (ixVar.k() == 0) {
                    if (ixVar.ix() == 3) {
                        if (ixVar.mi() != null) {
                            sb.append(ixVar.mi().optString("event"));
                            long st2 = st(ebVar, ixVar);
                            if (st2 != 0) {
                                sb.append(BundleUtil.UNDERLINE_TAG);
                                sb.append(st2);
                            }
                            sb.append("; ");
                        } else {
                            l.ix("_delete", "v3_error", ebVar);
                        }
                    } else {
                        sb.append(st(ixVar, ebVar));
                        long st3 = st(ebVar, ixVar);
                        if (st3 != 0) {
                            sb.append(BundleUtil.UNDERLINE_TAG);
                            sb.append(st3);
                        }
                        sb.append("; ");
                    }
                }
            }
            sb.append("]");
            sb.append(" total:" + list.size());
            sb.append(" table:" + str);
            l.ix("_remove", sb.toString(), ebVar);
        } catch (Exception e) {
            l.l("_delete error", e.getMessage(), ebVar);
        }
    }

    public static void st(int i, List<com.byazt.ul.ix> list, long j, eb ebVar, com.byazt.hf.ix ixVar, com.byazt.vv.ix ixVar2) {
        com.byazt.ul.ix ixVar3;
        if (ebVar != null) {
            try {
                if (ebVar.k().l()) {
                    long currentTimeMillis = System.currentTimeMillis() - j;
                    if (i == 200) {
                        com.byazt.xt.st stVar = com.byazt.qp.ix.st;
                        stVar.p().getAndAdd(currentTimeMillis);
                        stVar.jf().incrementAndGet();
                        stVar.f().getAndAdd(list.size());
                        stVar.eb().getAndAdd(list.size());
                        return;
                    }
                    l.l("-------AdThread code is " + i + " error  ------------", ebVar);
                    byte b = -1;
                    if (i == -1) {
                        com.byazt.qp.ix.st.q().getAndAdd(list.size());
                    } else {
                        com.byazt.qp.ix.st.mi().getAndAdd(list.size());
                    }
                    com.byazt.xt.st stVar2 = com.byazt.qp.ix.st;
                    stVar2.x().getAndAdd(currentTimeMillis);
                    stVar2.i().incrementAndGet();
                    if (!list.isEmpty() && (ixVar3 = list.get(0)) != null) {
                        b = ixVar3.k();
                    }
                    if (ixVar != null) {
                        String str = ixVar.k;
                        int i2 = ixVar.ix;
                        String str2 = ixVar.l;
                        StringBuffer c = stVar2.c();
                        c.append((int) b);
                        c.append(BundleUtil.UNDERLINE_TAG);
                        c.append(str);
                        c.append(BundleUtil.UNDERLINE_TAG);
                        c.append(i2);
                        c.append(BundleUtil.UNDERLINE_TAG);
                        c.append(str2);
                        c.append(PPSLabelView.Code);
                    } else {
                        StringBuffer c2 = stVar2.c();
                        c2.append((int) b);
                        c2.append(BundleUtil.UNDERLINE_TAG);
                        c2.append(i);
                        c2.append(PPSLabelView.Code);
                    }
                    if (ixVar2 != null) {
                        String ix2 = ixVar2.ix();
                        boolean st2 = ixVar2.st();
                        StringBuffer dw = stVar2.dw();
                        dw.append((int) b);
                        dw.append(BundleUtil.UNDERLINE_TAG);
                        dw.append(st2);
                        dw.append(BundleUtil.UNDERLINE_TAG);
                        dw.append(ix2);
                        return;
                    }
                    StringBuffer dw2 = stVar2.dw();
                    dw2.append((int) b);
                    dw2.append("_ok");
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void st(List<com.byazt.ul.ix> list, String str, eb ebVar) {
        try {
            k k2 = ebVar.k();
            if (k2 != null && k2.l() && list != null && k2.ax()) {
                for (com.byazt.ul.ix ixVar : list) {
                    if (ixVar != null) {
                        st(ixVar, str, k2, ebVar);
                    }
                }
            }
        } catch (Exception e) {
            l.l(e.getMessage(), ebVar);
        }
    }
}
