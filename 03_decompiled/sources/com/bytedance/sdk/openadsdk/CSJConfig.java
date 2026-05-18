package com.bytedance.sdk.openadsdk;

import com.bytedance.sdk.openadsdk.mediation.init.IMediationConfig;
import java.util.HashMap;
import java.util.Map;

@com.byazt.od.st(st = {0, 86, 87, 88, 1882})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class CSJConfig implements AdConfig {
    private int ax;
    private boolean dm;
    private boolean e;
    private String eb;
    private int ek;
    private String ix;
    private IMediationConfig iy;
    private String k;
    private boolean l;
    private int[] lg;
    private boolean m;
    private boolean mi;
    private int re;
    private TTCustomController sl;
    private String st;
    private int t;
    private Map<String, Object> v;

    @com.byazt.od.st(st = {0, 86, 87, 88, 1207})
    public static class st {
        private IMediationConfig e;
        private String eb;
        private boolean ek;
        private String ix;
        private String k;
        private int[] lg;
        private int sl;
        private String st;
        private TTCustomController v;
        private boolean l = false;
        private int re = 0;
        private boolean mi = true;
        private boolean dm = false;
        private boolean m = false;
        private int t = 2;
        private int ax = 0;
        private Map<String, Object> iy = null;

        public st eb(boolean z) {
            this.ek = z;
            return this;
        }

        public st ix(String str) {
            this.ix = str;
            return this;
        }

        public st k(String str) {
            this.eb = str;
            return this;
        }

        public st l(String str) {
            this.k = str;
            return this;
        }

        public st st(String str) {
            this.st = str;
            return this;
        }

        public st ix(boolean z) {
            this.mi = z;
            return this;
        }

        public st k(boolean z) {
            this.m = z;
            return this;
        }

        public st l(boolean z) {
            this.dm = z;
            return this;
        }

        public st st(boolean z) {
            this.l = z;
            return this;
        }

        public st ix(int i) {
            this.sl = i;
            return this;
        }

        public st k(int i) {
            this.ax = i;
            return this;
        }

        public st l(int i) {
            this.t = i;
            return this;
        }

        public st st(int i) {
            this.re = i;
            return this;
        }

        public st st(int... iArr) {
            this.lg = iArr;
            return this;
        }

        public st st(TTCustomController tTCustomController) {
            this.v = tTCustomController;
            return this;
        }

        public st st(IMediationConfig iMediationConfig) {
            this.e = iMediationConfig;
            return this;
        }

        public st st(String str, Object obj) {
            if (this.iy == null) {
                this.iy = new HashMap();
            }
            this.iy.put(str, obj);
            return this;
        }
    }

    public CSJConfig(st stVar) {
        this.l = false;
        this.re = 0;
        this.mi = true;
        this.dm = false;
        this.m = false;
        this.st = stVar.st;
        this.ix = stVar.ix;
        this.l = stVar.l;
        this.k = stVar.k;
        this.eb = stVar.eb;
        this.re = stVar.re;
        this.mi = stVar.mi;
        this.dm = stVar.dm;
        this.lg = stVar.lg;
        this.m = stVar.m;
        this.sl = stVar.v;
        this.t = stVar.sl;
        this.ek = stVar.ax;
        this.ax = stVar.t;
        this.e = stVar.ek;
        this.iy = stVar.e;
        this.v = stVar.iy;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public int getAgeGroup() {
        return this.ek;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public String getAppId() {
        return this.st;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public String getAppName() {
        return this.ix;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public TTCustomController getCustomController() {
        return this.sl;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public String getData() {
        return this.eb;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public int[] getDirectDownloadNetworkType() {
        return this.lg;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public Object getExtra(String str) {
        Map<String, Object> map = this.v;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public Map<String, Object> getInitExtra() {
        return this.v;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public String getKeywords() {
        return this.k;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public IMediationConfig getMediationConfig() {
        return this.iy;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public int getPluginUpdateConfig() {
        return this.ax;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public int getThemeStatus() {
        return this.t;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public int getTitleBarTheme() {
        return this.re;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isAllowShowNotify() {
        return this.mi;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isDebug() {
        return this.dm;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isPaid() {
        return this.l;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isSupportMultiProcess() {
        return this.m;
    }

    @Override // com.bytedance.sdk.openadsdk.AdConfig
    public boolean isUseMediation() {
        return this.e;
    }

    public void setAgeGroup(int i) {
        this.ek = i;
    }

    public void setAllowShowNotify(boolean z) {
        this.mi = z;
    }

    public void setAppId(String str) {
        this.st = str;
    }

    public void setAppName(String str) {
        this.ix = str;
    }

    public void setCustomController(TTCustomController tTCustomController) {
        this.sl = tTCustomController;
    }

    public void setData(String str) {
        this.eb = str;
    }

    public void setDebug(boolean z) {
        this.dm = z;
    }

    public void setDirectDownloadNetworkType(int... iArr) {
        this.lg = iArr;
    }

    public void setKeywords(String str) {
        this.k = str;
    }

    public void setPaid(boolean z) {
        this.l = z;
    }

    public void setSupportMultiProcess(boolean z) {
        this.m = z;
    }

    public void setThemeStatus(int i) {
        this.t = i;
    }

    public void setTitleBarTheme(int i) {
        this.re = i;
    }
}
