package com.byazt.og;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.mjm.e;
import com.byazt.np.k;
import com.byazt.np.m;
import com.byazt.orw.eb;
import com.byazt.ra.re;
import com.byazt.ys.qj;
import com.byazt.ys.x;
import com.byazt.ys.y;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.igexin.push.core.b;
import com.yfanads.android.adx.thirdpart.filedownload.model.FileDownloadModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 164, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements st {

    /* renamed from: a, reason: collision with root package name */
    public com.byazt.bsy.ix f3804a;
    public int b;
    public String dm;
    public long eb;
    public long f;
    public long iy;
    public int j;
    public long k;
    public String l;
    public String lg;
    public int m;
    public String mi;
    public volatile JSONObject o;
    public com.byazt.epo.ix oy;
    public String re;
    public String sl;
    public int t;
    public boolean tf;
    public int tp;
    public int uh;
    public String v;
    public String yq;
    public int z;
    public com.byazt.wq.ix zw;
    public int st = 259200000;
    public final List<Object> ix = new CopyOnWriteArrayList();
    public String ax = null;
    public int ek = 0;
    public String e = "log-api.pangolin-sdk-toutiao.com/service/2/app_log/";
    public int q = Integer.MAX_VALUE;
    public final List<e> g = new CopyOnWriteArrayList();
    public Map<String, Boolean> jf = new HashMap();
    public final AtomicBoolean i = new AtomicBoolean(false);
    public final AtomicBoolean p = new AtomicBoolean(false);
    public int x = 0;
    public Map<String, String> c = new ConcurrentHashMap();
    public Map<String, List<String>> dw = new ConcurrentHashMap();
    public double gi = 0.0d;
    public boolean qj = false;
    public Map<String, com.byazt.np.l> ab = new ConcurrentHashMap();
    public int wy = 0;
    public final Map<String, List<com.byazt.np.l>> mp = new ConcurrentHashMap();
    public final Map<String, k> y = new ConcurrentHashMap();
    public final Map<String, Integer> vr = new ConcurrentHashMap();
    public final Map<String, Integer> ut = new ConcurrentHashMap();
    public int by = 0;
    public int gu = 0;
    public int rt = 0;
    public int oj = 0;
    public int jz = 0;
    public int ja = 0;
    public int an = 0;
    public boolean nh = false;
    public boolean s = false;
    public boolean sp = false;
    public boolean px = false;
    public long au = Long.MIN_VALUE;
    public long ds = Long.MIN_VALUE;
    public long d = Long.MIN_VALUE;
    public int aa = 0;
    public final AtomicInteger n = new AtomicInteger(0);

    /* JADX INFO: Access modifiers changed from: private */
    public void oy() {
        com.byazt.dg.st.st().k();
        if (y()) {
            Iterator<e> it = this.g.iterator();
            while (it.hasNext()) {
                it.next().st();
            }
            this.g.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qm() {
        qj st = com.byazt.wp.st.st();
        st.st("cache_refresh_interval", this.au);
        st.st("splash_ad_timeout", this.ds);
        st.st("non_splash_ad_timeout", this.d);
    }

    private boolean tf() {
        Boolean bool = this.jf.get("active_control");
        return bool == null || !bool.booleanValue();
    }

    public boolean a() {
        return this.j == 1;
    }

    public boolean aa() {
        return this.oj == 1 && this.jz == 2;
    }

    public boolean an() {
        return this.wy == 1;
    }

    public int au() {
        return this.gu;
    }

    public Map<String, com.byazt.np.l> b() {
        return this.ab;
    }

    public boolean d() {
        com.byazt.orw.ix.ix("TMe", "enable_bid_result_return = " + this.oj);
        com.byazt.orw.ix.ix("TMe", "enable_bid_result_return_for_baidu = " + this.jz);
        return o() || aa();
    }

    public int ds() {
        return this.rt;
    }

    public com.byazt.wq.ix gu() {
        return this.zw;
    }

    public String ja() {
        return this.yq;
    }

    public int jz() {
        return this.z;
    }

    public boolean n() {
        com.byazt.orw.ix.ix("TMe", "enable_bid_result_return = " + this.oj);
        com.byazt.orw.ix.ix("TMe", "enable_bid_result_return_for_ks = " + this.ja);
        return this.oj == 1 && this.ja == 1;
    }

    public int nh() {
        return this.st;
    }

    public boolean o() {
        return this.oj == 1 && this.jz == 1;
    }

    public boolean oj() {
        return this.z == 1;
    }

    public Map<String, Integer> px() {
        return this.ut;
    }

    public com.byazt.bsy.ix rt() {
        if (zw()) {
            return this.f3804a;
        }
        return null;
    }

    public int s() {
        com.byazt.wq.ix ixVar = this.zw;
        if (ixVar != null) {
            return ixVar.st();
        }
        return 0;
    }

    public Map<String, Integer> sp() {
        return this.vr;
    }

    public boolean tp() {
        return this.tp == 1;
    }

    public boolean uh() {
        return this.uh == 1;
    }

    public boolean zw() {
        return this.b == 1;
    }

    private void ax(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.ut.clear();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            this.ut.put(next, Integer.valueOf(jSONObject.optInt(next)));
        }
    }

    private String sl(JSONObject jSONObject) {
        this.jf.clear();
        if (jSONObject == null) {
            return null;
        }
        try {
            if (jSONObject.optBoolean("ad_event_control")) {
                this.jf.put("ad_event_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_banner_control")) {
                this.jf.put("type_banner_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_interaction_control")) {
                this.jf.put("type_interaction_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_interactionfull_control")) {
                this.jf.put("type_interactionfull_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_splash_control")) {
                this.jf.put("type_splash_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_feed_control")) {
                this.jf.put("type_feed_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_reward_control")) {
                this.jf.put("type_reward_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_full_control")) {
                this.jf.put("type_full_control", Boolean.TRUE);
            }
            if (jSONObject.optBoolean("type_native_control")) {
                this.jf.put("type_native_control", Boolean.TRUE);
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    private void t(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.vr.clear();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            this.vr.put(next, Integer.valueOf(jSONObject.optInt(next)));
        }
    }

    private void v(JSONObject jSONObject) {
        this.dw.clear();
        if (jSONObject != null) {
            try {
                Iterator<String> keys = jSONObject.keys();
                if (keys != null) {
                    while (keys.hasNext()) {
                        String next = keys.next();
                        JSONArray optJSONArray = jSONObject.optJSONArray(next);
                        ArrayList arrayList = new ArrayList();
                        if (optJSONArray != null) {
                            for (int i = 0; i < optJSONArray.length(); i++) {
                                if (optJSONArray.get(i) != null) {
                                    arrayList.add(optJSONArray.get(i).toString());
                                }
                            }
                        }
                        if (!TextUtils.isEmpty(next) && !arrayList.isEmpty()) {
                            this.dw.put(next, arrayList);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public int ab() {
        return com.byazt.jyd.ix.st().ix();
    }

    public Map<String, String> by() {
        return this.c;
    }

    public boolean c() {
        if (!tf()) {
            return false;
        }
        Boolean bool = this.jf.get("type_full_control");
        return bool == null || !bool.booleanValue();
    }

    public int dm() {
        return com.byazt.jyd.st.st(this.n.get());
    }

    public boolean dw() {
        if (!tf()) {
            return false;
        }
        Boolean bool = this.jf.get("type_native_control");
        return bool == null || !bool.booleanValue();
    }

    public long e() {
        if (this.ds == Long.MIN_VALUE) {
            this.ds = com.byazt.wp.st.st().ix("splash_ad_timeout", 0L);
        }
        return this.ds;
    }

    public boolean eb() {
        return this.px;
    }

    public long ek() {
        if (this.au == Long.MIN_VALUE) {
            this.au = com.byazt.wp.st.st().ix("cache_refresh_interval", 12L);
        }
        return this.au * 3600000;
    }

    public boolean f() {
        if (!tf()) {
            return false;
        }
        Boolean bool = this.jf.get("ad_event_control");
        return bool == null || !bool.booleanValue();
    }

    public boolean g() {
        if (!tf()) {
            return false;
        }
        Boolean bool = this.jf.get("type_interaction_control");
        return bool == null || !bool.booleanValue();
    }

    public boolean gi() {
        return this.m > 0;
    }

    public boolean i() {
        if (!tf()) {
            return false;
        }
        Boolean bool = this.jf.get("type_splash_control");
        return bool == null || !bool.booleanValue();
    }

    public boolean ix() {
        return this.nh;
    }

    public long iy() {
        if (this.d == Long.MIN_VALUE) {
            this.d = com.byazt.wp.st.st().ix("non_splash_ad_timeout", 0L);
        }
        return this.d;
    }

    public Map<String, List<String>> j() {
        return this.dw;
    }

    public boolean jf() {
        if (!tf()) {
            return false;
        }
        Boolean bool = this.jf.get("type_interactionfull_control");
        return bool == null || !bool.booleanValue();
    }

    public boolean k() {
        return this.sp;
    }

    public boolean l() {
        return this.s;
    }

    public String lg() {
        return this.dm;
    }

    public String m() {
        return this.lg;
    }

    public boolean mi() {
        return this.i.get();
    }

    public boolean mp() {
        return (com.byazt.jyd.k.st().l() || com.byazt.jyd.l.st().k()) ? false : true;
    }

    public boolean p() {
        if (!tf()) {
            return false;
        }
        Boolean bool = this.jf.get("type_feed_control");
        return bool == null || !bool.booleanValue();
    }

    public boolean q() {
        if (!tf()) {
            return false;
        }
        Boolean bool = this.jf.get("type_banner_control");
        return bool == null || !bool.booleanValue();
    }

    public boolean qj() {
        try {
            return Integer.valueOf(this.v).intValue() > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean re() {
        return this.aa == 1;
    }

    public int st() {
        return this.an;
    }

    public boolean ut() {
        return this.x == 1;
    }

    public boolean vr() {
        if (this.q == Integer.MAX_VALUE) {
            this.q = 1;
        }
        return this.q == 1;
    }

    public long wy() {
        return com.byazt.jyd.ix.st().l();
    }

    public boolean x() {
        if (!tf()) {
            return false;
        }
        Boolean bool = this.jf.get("type_reward_control");
        return bool == null || !bool.booleanValue();
    }

    public boolean y() {
        if (TextUtils.isEmpty(com.byazt.cm.st.v().sl())) {
            return false;
        }
        com.byazt.orw.ix.ix("TTMediationSDK_SDK_Init", "--==----- isConfigLoadAndAdnInit: " + mi());
        if (com.byazt.jyd.k.st().l() || !mi()) {
            com.byazt.orw.ix.ix("TTMediationSDK_SDK_Init", "--==----- isConfigLoadAndAdnInit 2");
            return false;
        }
        com.byazt.orw.ix.ix("TTMediationSDK_SDK_Init", "--==----- isConfigLoadAndAdnInit 1");
        return true;
    }

    public double yq() {
        return this.gi;
    }

    public boolean z() {
        return Integer.valueOf(this.v).intValue() > 1;
    }

    private String dm(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        this.t = jSONObject.optInt("fetch_ad_type", 0);
        return jSONObject.toString();
    }

    private String eb(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        this.f3804a = new com.byazt.bsy.ix(jSONObject);
        return jSONObject.toString();
    }

    private String k(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        this.zw = new com.byazt.wq.ix(jSONObject);
        return jSONObject.toString();
    }

    private void lg(JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("app_ab_version");
            if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString.trim()) || TextUtils.equals(optString.trim(), b.m)) {
                jSONObject.remove("app_ab_version");
            }
            JSONObject optJSONObject = new JSONObject(jSONObject.optString("app_ab_params")).optJSONObject("mediation_settings");
            if (optJSONObject != null) {
                this.by = optJSONObject.optInt("ad_request_optmize");
                this.nh = optJSONObject.optInt("applog_cypher") == 2;
                this.s = optJSONObject.optInt("reward_cypher") == 2;
                this.sp = optJSONObject.optInt("config_cypher") == 2;
                this.px = optJSONObject.optInt("exchange_cypher") == 2;
            }
        } catch (Throwable unused) {
        }
    }

    private void m(JSONObject jSONObject) {
        this.c.clear();
        this.x = 0;
        if (jSONObject == null) {
            return;
        }
        this.x = jSONObject.optInt("if_sample", 0);
        JSONObject optJSONObject = jSONObject.optJSONObject("call_stack_path");
        if (optJSONObject != null) {
            try {
                Iterator<String> keys = optJSONObject.keys();
                if (keys != null) {
                    while (keys.hasNext()) {
                        String next = keys.next();
                        String optString = optJSONObject.optString(next);
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(optString)) {
                            this.c.put(next, optString);
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    private String mi(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            this.ab.put(next, com.byazt.np.l.st(next, jSONObject.optJSONObject(next)));
        }
        return jSONObject.toString();
    }

    private String re(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() != 0) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray(next);
                    if (jSONArray.length() > 0) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            arrayList.add(com.byazt.np.l.st(next, jSONArray.optJSONObject(i)));
                        }
                        this.mp.put(next, arrayList);
                    }
                } catch (Exception e) {
                    ax.st(e);
                }
            }
            return jSONObject.toString();
        }
        return "";
    }

    public void ix(boolean z) {
        this.sp = z;
    }

    public boolean l(String str) {
        return com.byazt.jyd.l.st().ix(str);
    }

    public com.byazt.np.ix st(String str, int i, int i2) {
        return com.byazt.jyd.k.st().st(str, i, i2);
    }

    private void l(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.au = jSONObject.optLong("cache_refresh_interval", 12L);
        this.ds = jSONObject.optLong("splash_ad_timeout", 0L);
        this.d = jSONObject.optLong("non_splash_ad_timeout", 0L);
    }

    public com.byazt.np.st ix(String str) {
        return com.byazt.jyd.l.st().st(str);
    }

    public long st(int i, String str) {
        com.byazt.np.ix st = st(str, i, 101);
        if (st != null) {
            return st.tp();
        }
        return 3000L;
    }

    public k eb(String str) {
        return this.y.get(str);
    }

    @Override // com.byazt.og.st
    public void ix(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.optInt("state_code") != 30004) {
            return;
        }
        qj st = com.byazt.wp.st.st();
        this.k = jSONObject.optLong("max_age");
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.k;
        this.eb = currentTimeMillis + j;
        st.st("max_age", j);
        st.st("max_expire_time", this.eb);
    }

    public void k(String str) {
        try {
            qj st = com.byazt.wp.st.st();
            if ("2".equals(str)) {
                this.jf.put("active_control", Boolean.TRUE);
                st.st("all_active_control", true);
            } else {
                this.jf.put("active_control", Boolean.FALSE);
                st.st("all_active_control", false);
            }
        } catch (Exception e) {
            ax.st(e);
        }
    }

    public com.byazt.np.st st(String str) {
        return com.byazt.jyd.l.st().st(str);
    }

    private String l(JSONArray jSONArray) {
        JSONArray optJSONArray;
        JSONArray optJSONArray2;
        if (jSONArray != null) {
            ConcurrentHashMap<String, List<com.byazt.pk.ix>> concurrentHashMap = new ConcurrentHashMap<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString(MediationConstant.EXTRA_ADN_NAME);
                    if (!TextUtils.isEmpty(optString) && (optJSONArray = optJSONObject.optJSONArray("break_request_error_code")) != null && (optJSONArray2 = optJSONObject.optJSONArray("rit_list")) != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                            arrayList.add(optJSONArray.optString(i2));
                        }
                        com.byazt.pk.ix ixVar = new com.byazt.pk.ix();
                        ixVar.st(optJSONObject.optLong("break_request_duration"));
                        ixVar.st(arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                            arrayList2.add(optJSONArray2.optString(i3));
                        }
                        ixVar.ix(arrayList2);
                        List<com.byazt.pk.ix> list = concurrentHashMap.get(optString);
                        if (list == null) {
                            list = new ArrayList<>();
                        }
                        list.add(ixVar);
                        concurrentHashMap.put(optString, list);
                    }
                }
            }
            com.byazt.pk.ax.st().st(concurrentHashMap);
            return jSONArray.toString();
        }
        com.byazt.pk.ax.st().st(null);
        return null;
    }

    public boolean st(String str, String str2, int i) {
        List<m> oj;
        com.byazt.np.ix st = com.byazt.jyd.k.st().st(str, i, 101);
        if (st == null || (oj = st.oj()) == null) {
            return false;
        }
        for (m mVar : oj) {
            if (mVar != null && TextUtils.equals(mVar.f(), str2)) {
                return mVar.j();
            }
        }
        return false;
    }

    public String ax() {
        return this.ax;
    }

    public boolean t() {
        return this.t == 1;
    }

    public boolean ix(String str, int i) {
        return (com.byazt.jyd.l.st().k() || com.byazt.jyd.k.st().l() || com.byazt.jyd.k.st().st(str, i, 101) == null) ? false : true;
    }

    public void k(int i) {
        this.z = i;
    }

    public boolean st(String str, int i) {
        com.byazt.np.ix st;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return com.byazt.jyd.k.st().l() || (st = com.byazt.jyd.k.st().st(str, i, 101)) == null || st.by() == i;
    }

    private String ix(JSONArray jSONArray) {
        JSONArray optJSONArray;
        if (jSONArray != null) {
            ConcurrentHashMap<String, com.byazt.pk.ix> concurrentHashMap = new ConcurrentHashMap<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null && (optJSONArray = optJSONObject.optJSONArray("break_request_error_code")) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                        arrayList.add(optJSONArray.optString(i2));
                    }
                    com.byazt.pk.ix ixVar = new com.byazt.pk.ix();
                    ixVar.st(optJSONObject.optLong("break_request_duration"));
                    ixVar.st(arrayList);
                    concurrentHashMap.put(optJSONObject.optString(MediationConstant.EXTRA_ADN_NAME), ixVar);
                }
            }
            com.byazt.pk.l.st().st(concurrentHashMap);
            return jSONArray.toString();
        }
        com.byazt.pk.l.st().st(null);
        return null;
    }

    public String v() {
        if (this.l == null) {
            this.l = com.byazt.wp.st.st().ix(FileDownloadModel.ETAG);
        }
        return this.l;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(29:5|(4:100|101|102|(1:(4:105|(1:107)|52|53)(3:(1:109)|110|111))(1:112))(1:(1:8)(1:99))|9|(1:11)(1:98)|12|(1:15)|16|(1:19)|20|(1:23)|24|(1:26)(1:97)|27|(1:96)|31|(1:33)(1:95)|34|35|36|37|38|(1:40)(1:87)|41|42|43|44|45|46|(2:48|(4:50|51|52|53)(3:54|52|53))(4:55|(1:57)|58|59)) */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x02ff, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0300, code lost:
    
        r2 = 0;
        r3 = false;
        r1 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0312, code lost:
    
        if (com.byazt.eex.l.l() != false) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0296, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0297, code lost:
    
        r1 = r24;
        r2 = 0;
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0305, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0306, code lost:
    
        r3 = r12;
        r1 = r24;
        r2 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:66:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0315  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.byazt.epo.ix, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.byazt.epo.ix, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v55 */
    @Override // com.byazt.og.st
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(org.json.JSONObject r25, final boolean r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 836
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.og.l.st(org.json.JSONObject, boolean, boolean):void");
    }

    public List<com.byazt.np.l> re(String str) {
        return this.mp.get(str);
    }

    public String sl() {
        return this.e;
    }

    public boolean ix(int i) {
        if (!tf()) {
            return false;
        }
        if (i == 1) {
            return q();
        }
        if (i == 2) {
            return g();
        }
        if (i == 3) {
            return i();
        }
        if (i == 5) {
            return p() && dw();
        }
        if (i == 10) {
            return jf();
        }
        if (i == 7) {
            return x();
        }
        if (i != 8) {
            return true;
        }
        return c();
    }

    public void l(int i) {
        this.q = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0047, code lost:
    
        com.byazt.ra.st.st().ix();
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0053, code lost:
    
        if (com.byazt.eex.l.l() == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0042, code lost:
    
        if (com.byazt.eex.l.l() != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0044, code lost:
    
        st(false, (org.json.JSONObject) null, (com.byazt.epo.ix) null);
     */
    @Override // com.byazt.og.st
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(org.json.JSONObject r5) {
        /*
            r4 = this;
            if (r5 == 0) goto L56
            java.util.concurrent.atomic.AtomicInteger r0 = r4.n
            int r0 = r0.get()
            r1 = 3
            if (r0 < r1) goto Lc
            goto L56
        Lc:
            r0 = 0
            r2 = 0
            r4.o = r5     // Catch: java.lang.Throwable -> L4f
            r4.st(r1)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r1 = "adn_init_conf"
            org.json.JSONObject r1 = r5.optJSONObject(r1)     // Catch: java.lang.Throwable -> L4f
            com.byazt.jyd.l r3 = com.byazt.jyd.l.st()     // Catch: java.lang.Throwable -> L4f
            r3.st(r1)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r1 = "rit_conf"
            org.json.JSONArray r1 = r5.optJSONArray(r1)     // Catch: java.lang.Throwable -> L4f
            com.byazt.jyd.k r3 = com.byazt.jyd.k.st()     // Catch: java.lang.Throwable -> L4f
            r3.st(r1, r0)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r1 = "app_common_config"
            org.json.JSONObject r5 = r5.optJSONObject(r1)     // Catch: java.lang.Throwable -> L4f
            r4.l(r5)     // Catch: java.lang.Throwable -> L4f
            ps1 r5 = new ps1     // Catch: java.lang.Throwable -> L4f
            r5.<init>()     // Catch: java.lang.Throwable -> L4f
            com.byazt.orw.eb.k(r5)     // Catch: java.lang.Throwable -> L4f
            boolean r5 = com.byazt.eex.l.l()
            if (r5 == 0) goto L47
        L44:
            r4.st(r0, r2, r2)
        L47:
            com.byazt.ra.st r5 = com.byazt.ra.st.st()
            r5.ix()
            return
        L4f:
            boolean r5 = com.byazt.eex.l.l()
            if (r5 == 0) goto L47
            goto L44
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.og.l.st(org.json.JSONObject):void");
    }

    private String st(JSONArray jSONArray) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                k.st(jSONArray.optJSONObject(i), this.y);
            } catch (Exception e) {
                com.byazt.orw.ix.l("TTMediationSDK", "maybe some rit parse dynamic rules fail .....");
                ax.st(e);
            }
        }
        return jSONArray.toString();
    }

    public void st(com.byazt.epo.ix ixVar) {
        this.oy = ixVar;
    }

    public void st(final boolean z, final JSONObject jSONObject, com.byazt.epo.ix ixVar) {
        if (ixVar != null) {
            this.oy = ixVar;
        }
        final boolean mp = mp();
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        final int dm = dm();
        com.byazt.de.st.ix().st(com.byazt.cm.ix.getContext(), z, mp, new com.byazt.epo.ix() { // from class: com.byazt.og.l.2
            @Override // com.byazt.epo.ix
            public void st() {
                com.byazt.orw.ix.k("TTMediationSDK_SDK_Init", "MSDK init finish.........hasConfig:" + mp);
                if (mp) {
                    l.this.i.set(true);
                    l.this.oy();
                    if (l.this.oy != null) {
                        l.this.oy.st();
                    }
                    eb.k(new Runnable() { // from class: com.byazt.og.l.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (!l.this.p.get()) {
                                l.this.p.set(true);
                                int st = com.byazt.de.st.st();
                                long elapsedRealtime2 = SystemClock.elapsedRealtime() - com.byazt.eex.l.st();
                                long elapsedRealtime3 = SystemClock.elapsedRealtime();
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                long j = elapsedRealtime3 - elapsedRealtime;
                                try {
                                    JSONObject jSONObject2 = jSONObject;
                                    if (jSONObject2 != null) {
                                        jSONObject2.put("adn_time", j);
                                    }
                                } catch (Throwable unused) {
                                }
                                HashMap hashMap = new HashMap();
                                hashMap.put("csj_init_time", Long.valueOf(re.k - re.st));
                                hashMap.put("config_use_type", Integer.valueOf(dm));
                                if (l.this.tf) {
                                    hashMap.put("is_import_cfg", Boolean.valueOf(l.this.tf));
                                }
                                if (com.byazt.eex.k.st()) {
                                    com.byazt.orw.ix.st("TMe", "-----==---- 正常上报sdk_init_end");
                                    AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                                    com.byazt.eex.k.st(elapsedRealtime2, st, z ? 1 : 0, -1L, jSONObject, hashMap);
                                } else {
                                    com.byazt.orw.ix.st("TMe", "-----==---- 延时上报sdk_init_end");
                                    AnonymousClass2 anonymousClass23 = AnonymousClass2.this;
                                    com.byazt.eex.k.st(elapsedRealtime2, st, z ? 1 : 0, jSONObject, hashMap);
                                }
                                com.byazt.wq.st.st();
                                com.byazt.orw.ix.st("TTMediationSDK", "sdk init end, duration: " + elapsedRealtime2 + ", initAdnCount: " + st + ", isFromLocalConfig: " + z);
                            }
                            ix.st(com.byazt.cm.ix.ix()).st(new com.byazt.mjm.eb() { // from class: com.byazt.og.l.2.1.1
                                @Override // com.byazt.mjm.eb
                                public void st(List<String> list) {
                                    com.byazt.orw.ix.st("TMe", "初始化更新pangle配置成功");
                                }
                            });
                        }
                    });
                }
            }
        });
    }

    public void st(int i) {
        if (i == 3) {
            if (this.n.get() == 1) {
                i = 5;
            } else if (this.n.get() == 2) {
                i = 4;
            }
        }
        if (i < this.n.get()) {
            return;
        }
        this.n.set(i);
    }

    @Override // com.byazt.og.st
    public void st(boolean z) {
        JSONObject gi;
        try {
            qj st = com.byazt.wp.st.st();
            if (!st.eb("has_config_in_sp") && (gi = com.byazt.cm.st.v().gi()) != null) {
                this.tf = true;
                if (gi.optInt("cypher", -1) == 4) {
                    String optString = gi.optString("message");
                    com.byazt.ze.st re = y.re();
                    String decryptWithCBC = re != null ? re.decryptWithCBC(optString) : null;
                    if (!TextUtils.isEmpty(decryptWithCBC)) {
                        try {
                            gi = new JSONObject(decryptWithCBC);
                        } catch (Throwable th) {
                            ax.st(th);
                            com.byazt.orw.ix.st("TTMediationSDK", ">>>>> setting data error: " + th.toString());
                        }
                    }
                }
                int optInt = gi.optInt("state_code");
                String optString2 = gi.optString("message");
                if (optInt == 20000 && !TextUtils.isEmpty(gi.toString())) {
                    gi.optJSONObject("adn_init_conf");
                    if (gi.optString("app_id").equals(com.byazt.cm.st.v().sl())) {
                        com.byazt.orw.ix.ix("TTMediationSDK", "本地配置解析成功");
                        st(gi, true, false);
                        if (this.o != null) {
                            st(this.o);
                        }
                        com.byazt.dg.st.st().eb();
                        com.byazt.cm.st.v().st((JSONObject) null);
                        this.o = null;
                        if (!com.byazt.jyd.l.st().k()) {
                            st(1);
                        }
                        if (!z) {
                            st(true, (JSONObject) null, (com.byazt.epo.ix) null);
                        }
                        if (!com.byazt.jyd.k.st().l() || x.st(com.byazt.cm.ix.getContext())) {
                            return;
                        }
                        com.byazt.dg.st.st().st(-2, "本地没有配置/当前网络不可用");
                        return;
                    }
                    com.byazt.orw.ix.ix("TTMediationSDK", "本地配置appid或appkey非法");
                } else {
                    com.byazt.orw.ix.ix("TTMediationSDK", " 解密错误或者解析错误：stateCode=" + optInt + "，msg=" + optString2);
                }
            }
            com.byazt.cm.st.v().st((JSONObject) null);
            this.o = null;
            this.an = st.l("is_trusteeship_monetize");
            this.aa = st.l("share_cache_enable");
            this.l = st.ix(FileDownloadModel.ETAG);
            this.k = st.k("max_age");
            this.eb = st.k("max_expire_time");
            this.re = st.ix("ab_version");
            this.mi = st.ix("ab_params");
            this.dm = st.ix("country");
            this.lg = st.ix("transparent_params");
            this.z = st.l("if_test");
            this.m = st.l("network_permission");
            this.v = st.ix("ecpm_precision_level");
            this.sl = st.ix("fetch_primerit_level");
            this.e = st.ix("tt_app_log_url", "log-api.pangolin-sdk-toutiao.com/service/2/app_log/");
            this.iy = st.ix("break_request_times", 0L);
            this.f = st.ix("break_request_hold_time", 10000L);
            this.j = st.ix("ex_info", 0);
            this.wy = st.ix("if_enable_label", 0);
            this.st = st.ix("cpm_expire_time", 259200000);
            this.gi = st.ix("custom_adn_sample_ratio", 0.0f);
            this.uh = st.ix("enable_label_return", 0);
            this.tp = st.ix("dynamic_policy_enable", 0);
            this.b = st.ix("behavior_policy_enable", 0);
            this.gu = st.ix("limit_p_a", 0);
            this.rt = st.ix("limit_p_r", 0);
            this.oj = st.ix("enable_bid_result_return", 0);
            this.jz = st.ix("enable_bid_result_return_for_baidu", 0);
            this.ja = st.ix("enable_bid_result_return_for_ks", 0);
            com.byazt.oo.st.st().st(this.iy, this.f);
            String ix = st.ix("network_conf");
            if (!TextUtils.isEmpty(ix)) {
                dm(new JSONObject(ix));
            }
            String ix2 = st.ix("adn_control_conf");
            if (!TextUtils.isEmpty(ix2)) {
                if (!ix2.startsWith("[") && !ix2.startsWith("{")) {
                    ix2 = com.byazt.ys.st.ix(ix2, com.byazt.ys.ix.st());
                }
                ix(new JSONArray(ix2));
            }
            String ix3 = st.ix("rit_adn_control_conf");
            if (!TextUtils.isEmpty(ix3)) {
                l(new JSONArray(ix3));
            }
            String ix4 = st.ix("module_control");
            if (!TextUtils.isEmpty(ix4)) {
                sl(new JSONObject(ix4));
            }
            boolean eb = st.eb("all_active_control");
            if (eb) {
                this.jf.put("active_control", Boolean.valueOf(eb));
            }
            String ix5 = st.ix("call_stack");
            if (!TextUtils.isEmpty(ix5)) {
                m(new JSONObject(ix5));
            }
            String ix6 = st.ix("custom_adn_feature");
            if (!TextUtils.isEmpty(ix6)) {
                v(new JSONObject(ix6));
            }
            String ix7 = st.ix("timeout_req");
            if (!TextUtils.isEmpty(ix7)) {
                t(new JSONObject(ix7));
            }
            String ix8 = st.ix("is_callback");
            if (!TextUtils.isEmpty(ix8)) {
                ax(new JSONObject(ix8));
            }
            String ix9 = st.ix("key_supervisor_feature");
            if (!TextUtils.isEmpty(ix9)) {
                com.byazt.ys.e.st(true);
                com.byazt.ys.e.st(new JSONObject(ix9));
            } else {
                com.byazt.ys.e.st(false);
            }
            String ix10 = st.ix("label_outputs");
            if (!TextUtils.isEmpty(ix10)) {
                if (!ix10.startsWith("[") && !ix10.startsWith("{")) {
                    ix10 = com.byazt.ys.st.ix(ix10, com.byazt.ys.ix.st());
                }
                if (!TextUtils.isEmpty(ix10)) {
                    mi(new JSONObject(ix10));
                }
            }
            String ix11 = st.ix("label_group_infos");
            if (!TextUtils.isEmpty(ix11)) {
                if (!ix11.startsWith("[") && !ix11.startsWith("{")) {
                    ix11 = com.byazt.ys.st.ix(ix11, com.byazt.ys.ix.st());
                }
                if (!TextUtils.isEmpty(ix11)) {
                    re(new JSONObject(ix11));
                }
            }
            String ix12 = st.ix("dynamic_rules");
            if (!TextUtils.isEmpty(ix12)) {
                if (!ix12.startsWith("[") && !ix12.startsWith("{")) {
                    ix12 = com.byazt.ys.st.ix(ix12, com.byazt.ys.ix.st());
                }
                if (!TextUtils.isEmpty(ix12)) {
                    st(new JSONArray(ix12));
                }
            }
            String ix13 = st.ix("dynamic_policy");
            if (!TextUtils.isEmpty(ix13)) {
                if (!ix13.startsWith("[") && !ix13.startsWith("{")) {
                    ix13 = com.byazt.ys.st.ix(ix13, com.byazt.ys.ix.st());
                }
                if (!TextUtils.isEmpty(ix13)) {
                    k(new JSONObject(ix13));
                }
            }
            String ix14 = st.ix("behavior_policy");
            if (!TextUtils.isEmpty(ix14)) {
                if (!ix14.startsWith("[") && !ix14.startsWith("{")) {
                    ix14 = com.byazt.ys.st.ix(ix14, com.byazt.ys.ix.st());
                }
                if (!TextUtils.isEmpty(ix14)) {
                    eb(new JSONObject(ix14));
                }
            }
            String ix15 = st.ix("inter_full_refresh_cfg");
            if (!TextUtils.isEmpty(ix15)) {
                String ix16 = com.byazt.ys.st.ix(ix15, com.byazt.ys.ix.st());
                if (!TextUtils.isEmpty(ix16)) {
                    com.byazt.ylr.st.st(ix16);
                }
            }
            String ix17 = st.ix("gm_req_sr");
            if (!TextUtils.isEmpty(ix17)) {
                String ix18 = com.byazt.ys.st.ix(ix17, com.byazt.ys.ix.st());
                if (!TextUtils.isEmpty(ix18)) {
                    try {
                        com.byazt.fcy.eb.st(new JSONArray(ix18));
                    } catch (Throwable th2) {
                        ax.st(th2);
                    }
                }
            }
            String ix19 = st.ix("ex_");
            if (!TextUtils.isEmpty(ix19) && !ix19.startsWith("[") && !ix19.startsWith("{")) {
                this.yq = com.byazt.ys.st.ix(ix19, com.byazt.ys.ix.st());
            }
            if (!TextUtils.isEmpty(st.ix("app_abtest"))) {
                this.ax = st.ix("app_abtest");
                try {
                    lg(new JSONObject(this.ax));
                } catch (Throwable th3) {
                    ax.st(th3);
                }
            }
            if (z) {
                com.byazt.ct.st.st(true);
            }
            if (!com.byazt.jyd.l.st().k()) {
                st(1);
            }
            if (!z) {
                st(true, (JSONObject) null, (com.byazt.epo.ix) null);
            }
            if (!com.byazt.jyd.k.st().l() || x.st(com.byazt.cm.ix.getContext())) {
                return;
            }
            com.byazt.dg.st.st().st(-2, "本地没有配置/当前网络不可用");
        } catch (Throwable unused) {
            if (!com.byazt.jyd.l.st().k()) {
                st(1);
            }
            if (!z) {
                st(true, (JSONObject) null, (com.byazt.epo.ix) null);
            }
            if (!com.byazt.jyd.k.st().l() || x.st(com.byazt.cm.ix.getContext())) {
                return;
            }
            com.byazt.dg.st.st().st(-2, "本地没有配置/当前网络不可用");
        }
    }

    public List<String> st(List<String> list) {
        if (list != null && list.size() > 0) {
            if (com.byazt.jyd.k.st().l()) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            for (String str : list) {
                if (com.byazt.jyd.k.st().st(str, 0, 101) == null) {
                    arrayList.add(str);
                }
            }
            if (arrayList.size() > 0) {
                return arrayList;
            }
        }
        return null;
    }

    public void st(e eVar) {
        if (eVar == null) {
            return;
        }
        if (y()) {
            eVar.st();
            return;
        }
        synchronized (this.g) {
            try {
                if (!this.g.contains(eVar)) {
                    this.g.add(eVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean st(long j) {
        return j < ((long) this.st);
    }
}
