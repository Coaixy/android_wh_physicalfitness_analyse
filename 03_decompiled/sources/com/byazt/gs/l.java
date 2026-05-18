package com.byazt.gs;

import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1409, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    public Function<SparseArray<Object>, Object> eb;
    public PluginValueSet ix;
    public com.byazt.cy.st k = new com.byazt.cy.st(com.byazt.cm.st.v().y().sparseArray());
    public PluginValueSet l;
    public PluginValueSet st;

    private l(SparseArray<Object> sparseArray) {
        this.eb = null;
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        this.st = ix;
        if (ix != null) {
            this.l = com.byazt.th.k.st(8457, ix);
            PluginValueSet st = com.byazt.th.k.st(8475, this.st);
            this.ix = st;
            if (st != null) {
                this.eb = (Function) st.objectValue(8311, Function.class);
            }
        }
        b();
    }

    private void a() {
        com.byazt.orw.ix.ix("---------  sdk 聚合信息 start ----");
        com.byazt.orw.ix.ix("getHttps：" + ut());
        com.byazt.orw.ix.ix("getWxAppId：" + by());
        com.byazt.orw.ix.ix("getPublisherDid：" + j());
        com.byazt.orw.ix.ix("isOpenAdnTest：" + yq());
        com.byazt.orw.ix.ix("getMediationConfigUserInfoForSegment：" + uh());
        com.byazt.orw.ix.ix("getLocalExtra：" + tp());
        com.byazt.orw.ix.ix("getCustomLocalConfig：" + zw());
        com.byazt.orw.ix.ix("getOpensdkVer：" + gu());
        com.byazt.orw.ix.ix("isWxInstalled：" + rt());
        com.byazt.orw.ix.ix("isSupportH265：" + oj());
        com.byazt.orw.ix.ix("isSupportSplashZoomout：" + jz());
        com.byazt.orw.ix.ix("---------  sdk 聚合信息 end ----");
    }

    private void an() {
        com.byazt.orw.ix.ix("---------  sdk 隐私设置 start ----");
        com.byazt.orw.ix.ix("isCanUseLocation：" + lg());
        k ek = ek();
        com.byazt.orw.ix.ix("getLocation：".concat(String.valueOf(ek)));
        if (ek != null) {
            com.byazt.orw.ix.ix("getLocation getLatitude：" + ek.st());
            com.byazt.orw.ix.ix("getLocation getLongitude：" + ek.ix());
        }
        com.byazt.orw.ix.ix("appList：" + v());
        com.byazt.orw.ix.ix("isCanUsePhoneState：" + dm());
        com.byazt.orw.ix.ix("isLimitPersonalAds：" + mi());
        com.byazt.orw.ix.ix("getDevImei：" + f());
        com.byazt.orw.ix.ix("isCanUseWifiState：" + c());
        com.byazt.orw.ix.ix("getMacAddress：" + p());
        com.byazt.orw.ix.ix("userPrivacyConfig：" + x());
        com.byazt.orw.ix.ix("isCanUseWriteExternal：" + m());
        com.byazt.orw.ix.ix("isCanUseAndroidId：" + t());
        com.byazt.orw.ix.ix("getAndroidId：" + g());
        List<String> gi = gi();
        com.byazt.orw.ix.ix("getAppList：".concat(String.valueOf(gi)));
        if (gi != null) {
            Iterator<String> it = gi.iterator();
            while (it.hasNext()) {
                com.byazt.orw.ix.ix("getAppList item: ".concat(String.valueOf(it.next())));
            }
        }
        List<String> q = q();
        com.byazt.orw.ix.ix("getDevImeis：".concat(String.valueOf(q)));
        if (q != null) {
            Iterator<String> it2 = q.iterator();
            while (it2.hasNext()) {
                com.byazt.orw.ix.ix("getDevImeis item: ".concat(String.valueOf(it2.next())));
            }
        }
        com.byazt.orw.ix.ix("getDevOaid：" + i());
        com.byazt.orw.ix.ix("isCanUseOaid：" + jf());
        com.byazt.orw.ix.ix("isCanUseMacAddress：" + sl());
        com.byazt.orw.ix.ix("isProgrammaticRecommend：" + ax());
        com.byazt.orw.ix.ix("---------  sdk 隐私设置 end ----");
    }

    private void b() {
        ja();
        an();
        a();
    }

    private void ja() {
        com.byazt.orw.ix.ix("---------  sdk 初始化信息 start ----");
        com.byazt.orw.ix.ix("isDebug：" + mp());
        com.byazt.orw.ix.ix("getClassName：" + st());
        com.byazt.orw.ix.ix("getAppId：" + ix());
        com.byazt.orw.ix.ix("getAppName：" + l());
        com.byazt.orw.ix.ix("getADNName：" + k());
        com.byazt.orw.ix.ix("getAppKey：" + eb());
        com.byazt.orw.ix.ix("getInitCallback：" + re());
        com.byazt.orw.ix.ix("getAgeGroup：" + qj());
        com.byazt.orw.ix.ix("isCustom：" + z());
        com.byazt.orw.ix.ix("getCustomInitMap：" + ab());
        com.byazt.orw.ix.ix("getCustomGMConfiguration：" + wy());
        com.byazt.orw.ix.ix("getGromoreVersion：" + y());
        com.byazt.orw.ix.ix("getMap：" + vr());
        com.byazt.orw.ix.ix("---------  sdk 初始化信息 end ----");
    }

    private boolean nh() {
        PluginValueSet pluginValueSet = this.st;
        return (pluginValueSet == null || pluginValueSet.isEmpty()) ? false : true;
    }

    public static l st(SparseArray<Object> sparseArray) {
        return new l(sparseArray);
    }

    public Map ab() {
        if (nh()) {
            return (Map) this.st.objectValue(8400, Map.class);
        }
        return null;
    }

    public boolean ax() {
        PluginValueSet ix;
        Function<SparseArray<Object>, Object> function = this.eb;
        if (function == null || (ix = com.byazt.kz.l.ix(function)) == null) {
            return true;
        }
        return ix.booleanValue(8028);
    }

    public String by() {
        PluginValueSet pluginValueSet = this.l;
        return pluginValueSet != null ? pluginValueSet.stringValue(8459) : "";
    }

    public boolean c() {
        PluginValueSet pluginValueSet = this.ix;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8480);
        }
        return true;
    }

    public boolean dm() {
        PluginValueSet pluginValueSet = this.ix;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8023);
        }
        return true;
    }

    public boolean dw() {
        PluginValueSet pluginValueSet = this.ix;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8549);
        }
        return true;
    }

    public double e() {
        Function function;
        PluginValueSet ix;
        PluginValueSet pluginValueSet = this.ix;
        if (pluginValueSet == null || (function = (Function) pluginValueSet.objectValue(8312, Function.class)) == null || (ix = com.byazt.kz.l.ix(function)) == null) {
            return -1.0d;
        }
        return ix.doubleValue(8481);
    }

    public String eb() {
        return nh() ? this.st.stringValue(AVMDLDataLoader.KeyIsLiveWatchDurationThreshold) : "";
    }

    public k ek() {
        if (e() == -1.0d || e() == -1.0d) {
            return null;
        }
        return new k() { // from class: com.byazt.gs.l.1
            @Override // com.byazt.gs.k
            public double ix() {
                return l.this.iy();
            }

            @Override // com.byazt.gs.k
            public double st() {
                return l.this.e();
            }
        };
    }

    public String f() {
        PluginValueSet pluginValueSet = this.ix;
        return pluginValueSet != null ? pluginValueSet.stringValue(8484) : "";
    }

    public String g() {
        PluginValueSet pluginValueSet = this.ix;
        return pluginValueSet != null ? pluginValueSet.stringValue(8485) : "";
    }

    public List<String> gi() {
        PluginValueSet ix;
        Function<SparseArray<Object>, Object> function = this.eb;
        return (function == null || (ix = com.byazt.kz.l.ix(function)) == null) ? new LinkedList() : (List) ix.objectValue(8476, List.class);
    }

    public String gu() {
        PluginValueSet pluginValueSet = this.l;
        return pluginValueSet != null ? pluginValueSet.stringValue(8464) : "";
    }

    public String i() {
        PluginValueSet pluginValueSet = this.ix;
        return pluginValueSet != null ? pluginValueSet.stringValue(8486) : "";
    }

    public void ix(SparseArray<Object> sparseArray) {
        PluginValueSet ix = com.byazt.n.st.st(sparseArray).ix();
        this.ix = ix;
        if (ix != null) {
            this.eb = (Function) ix.objectValue(8311, Function.class);
        }
        an();
    }

    public double iy() {
        Function function;
        PluginValueSet ix;
        PluginValueSet pluginValueSet = this.ix;
        if (pluginValueSet == null || (function = (Function) pluginValueSet.objectValue(8312, Function.class)) == null || (ix = com.byazt.kz.l.ix(function)) == null) {
            return -1.0d;
        }
        return ix.doubleValue(8482);
    }

    public String j() {
        PluginValueSet pluginValueSet = this.l;
        return pluginValueSet != null ? pluginValueSet.stringValue(8460) : "";
    }

    public boolean jf() {
        PluginValueSet ix;
        Function<SparseArray<Object>, Object> function = this.eb;
        if (function == null || (ix = com.byazt.kz.l.ix(function)) == null) {
            return true;
        }
        return ix.booleanValue(8478);
    }

    public boolean jz() {
        PluginValueSet pluginValueSet = this.l;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8467);
        }
        return false;
    }

    public String k() {
        return nh() ? this.st.stringValue(8003) : "";
    }

    public String l() {
        return nh() ? this.st.stringValue(8) : "";
    }

    public boolean lg() {
        PluginValueSet pluginValueSet = this.ix;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8024);
        }
        return true;
    }

    public boolean m() {
        PluginValueSet pluginValueSet = this.ix;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8025);
        }
        return true;
    }

    public boolean mi() {
        PluginValueSet ix;
        Function<SparseArray<Object>, Object> function = this.eb;
        if (function == null || (ix = com.byazt.kz.l.ix(function)) == null) {
            return false;
        }
        return ix.booleanValue(8027);
    }

    public boolean mp() {
        PluginValueSet pluginValueSet = this.st;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(1);
        }
        return false;
    }

    public boolean oj() {
        PluginValueSet pluginValueSet = this.l;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8466);
        }
        return false;
    }

    public String p() {
        PluginValueSet pluginValueSet = this.ix;
        return pluginValueSet != null ? pluginValueSet.stringValue(8487) : "";
    }

    public List<String> q() {
        PluginValueSet ix;
        Function<SparseArray<Object>, Object> function = this.eb;
        return (function == null || (ix = com.byazt.kz.l.ix(function)) == null) ? new LinkedList() : (List) ix.objectValue(8477, List.class);
    }

    public int qj() {
        return this.k.t();
    }

    public Function<SparseArray<Object>, Object> re() {
        if (nh()) {
            return (Function) this.st.objectValue(8300, Function.class);
        }
        return null;
    }

    public boolean rt() {
        PluginValueSet pluginValueSet = this.l;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8465);
        }
        return false;
    }

    public boolean sl() {
        return c();
    }

    public boolean t() {
        PluginValueSet pluginValueSet = this.ix;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8479);
        }
        return true;
    }

    public Map tp() {
        PluginValueSet pluginValueSet = this.l;
        return pluginValueSet != null ? (Map) pluginValueSet.objectValue(8462, Map.class) : new HashMap();
    }

    public Function<SparseArray<Object>, Object> uh() {
        PluginValueSet pluginValueSet = this.l;
        if (pluginValueSet != null) {
            return (Function) pluginValueSet.objectValue(8310, Function.class);
        }
        return null;
    }

    public boolean ut() {
        PluginValueSet pluginValueSet = this.l;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8458);
        }
        return false;
    }

    public boolean v() {
        PluginValueSet pluginValueSet = this.ix;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8026);
        }
        return true;
    }

    public Map vr() {
        PluginValueSet pluginValueSet = this.st;
        return pluginValueSet != null ? (Map) pluginValueSet.objectValue(8425, Map.class) : new HashMap();
    }

    public Function<SparseArray<Object>, Object> wy() {
        if (nh()) {
            return (Function) this.st.objectValue(8401, Function.class);
        }
        return null;
    }

    public Map<String, Object> x() {
        PluginValueSet pluginValueSet = this.ix;
        if (pluginValueSet != null) {
            return (Map) pluginValueSet.objectValue(8554, Map.class);
        }
        return null;
    }

    public String y() {
        PluginValueSet pluginValueSet = this.st;
        return pluginValueSet != null ? pluginValueSet.stringValue(8411) : "";
    }

    public boolean yq() {
        PluginValueSet pluginValueSet = this.l;
        if (pluginValueSet != null) {
            return pluginValueSet.booleanValue(8461);
        }
        return false;
    }

    public boolean z() {
        if (nh()) {
            return this.st.booleanValue(8098);
        }
        return false;
    }

    public JSONObject zw() {
        PluginValueSet pluginValueSet = this.l;
        if (pluginValueSet != null) {
            return (JSONObject) pluginValueSet.objectValue(8463, JSONObject.class);
        }
        return null;
    }

    public String st() {
        return nh() ? this.st.stringValue(AVMDLDataLoader.KeyIsLiveMobileUploadAllow) : "";
    }

    public String ix() {
        if (nh()) {
            return this.st.stringValue(3);
        }
        return null;
    }
}
