package com.byazt.osb;

import android.content.Context;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.byazt.au.dm;
import com.byazt.au.ix;
import com.byazt.au.k;
import com.byazt.au.re;
import com.byazt.hd.ax;
import com.byazt.hd.t;
import com.byazt.hv.f;
import com.byazt.id.lg;
import com.byazt.nf.mi;
import com.byazt.pw.BaseConstants;
import com.byazt.qc.SSWebView;
import com.byazt.tmb.zw;
import com.byazt.ue.eb;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 1911, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public SSWebView ix;
    public int k;
    public Context l;
    public zw st;
    public int eb = 1;
    public int re = -3;
    public int mi = -1;

    public st(SSWebView sSWebView, Context context, int i, zw zwVar) {
        this.ix = sSWebView;
        this.l = context;
        this.k = i;
        this.st = zwVar;
    }

    public static /* synthetic */ int l(st stVar) {
        int i = stVar.eb;
        stVar.eb = i + 1;
        return i;
    }

    @JavascriptInterface
    public int getNetOperatorType() {
        ax.st("transmit_TTWifiObject", "getNetOperatorType PhoneNumStatus:" + this.k);
        final int ix = ix();
        if (ix == -1 || ix == -2) {
            final long currentTimeMillis = System.currentTimeMillis();
            mi.st(new lg("getNetOperatorType") { // from class: com.byazt.osb.st.1
                @Override // java.lang.Runnable
                public void run() {
                    st.this.st(-1, System.currentTimeMillis() - currentTimeMillis, false, "获取运行商类型为-1或-2,直接标记取号失败", ix, st.this.eb);
                }
            });
        }
        ax.st("transmit_TTWifiObject", "getNetOperatorType type:".concat(String.valueOf(ix)));
        return ix;
    }

    @JavascriptInterface
    public String sendNetworkSwitch(final String str) {
        Context context;
        ax.st("transmit_TTWifiObject", "send_switch PhoneNumStatus:" + this.k + "  params:" + str);
        final long currentTimeMillis = System.currentTimeMillis();
        if (this.k > 0) {
            mi.st(new lg("send_network_switch") { // from class: com.byazt.osb.st.2
                @Override // java.lang.Runnable
                public void run() {
                    int i;
                    try {
                        i = new JSONObject(str).optInt("operType");
                    } catch (JSONException e) {
                        ax.st(e);
                        i = -3;
                    }
                    if (i != 1 && i != 2 && i != 3) {
                        i = st.this.ix();
                    }
                    final int i2 = i;
                    if (i2 == 3 && st.this.re == 3) {
                        st.l(st.this);
                    } else {
                        st.this.eb = 1;
                    }
                    st.this.re = i2;
                    if (st.this.l != null) {
                        new dm(st.this.l, new ix()).st(str, new k() { // from class: com.byazt.osb.st.2.1
                            @Override // com.byazt.au.k
                            public void st(boolean z, int i3, int i4, String str2, Map<String, List<String>> map, String str3) {
                                ax.st("transmit_TTWifiObject", "TransmitBusiness_onResponse s : " + z + " code:" + i4 + " msg:" + str2 + "  body:" + str3);
                                if (TextUtils.isEmpty(str3)) {
                                    ax.st("transmit_TTWifiObject", "TransmitBusiness_onResponse body is null and code:".concat(String.valueOf(i4)));
                                }
                                if (z) {
                                    str2 = "取号成功";
                                } else if (TextUtils.isEmpty(str2)) {
                                    str2 = "取号失败";
                                }
                                String str4 = str2;
                                st stVar = st.this;
                                long currentTimeMillis2 = System.currentTimeMillis();
                                AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                                stVar.st(i3, currentTimeMillis2 - currentTimeMillis, z, str4, i2, st.this.eb);
                                JSONObject jSONObject = new JSONObject();
                                if (str3 == null) {
                                    str3 = "";
                                }
                                try {
                                    jSONObject.put("data", str3);
                                    jSONObject.put("networkType", i3);
                                } catch (JSONException unused) {
                                }
                                if (st.this.ix != null) {
                                    t.st(st.this.ix, "javascript:receiveNetworkSwitch(" + jSONObject + ")");
                                }
                            }
                        });
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("data", "取号失败，context is null");
                        jSONObject.put("networkType", 0);
                    } catch (JSONException unused) {
                    }
                    if (st.this.ix != null) {
                        t.st(st.this.ix, "javascript:receiveNetworkSwitch(" + jSONObject + ")");
                    }
                    st.this.st(-1, System.currentTimeMillis() - currentTimeMillis, false, "context is null", i2, st.this.eb);
                }
            });
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        if (this.mi == -1 && (context = this.l) != null) {
            this.mi = re.st(context, re.st(context));
        }
        try {
            jSONObject.put("data", "没有wifi网络下获取手机号权限");
            jSONObject.put("networkType", this.mi);
        } catch (JSONException unused) {
        }
        SSWebView sSWebView = this.ix;
        if (sSWebView != null) {
            t.st(sSWebView, "javascript:receiveNetworkSwitch(" + jSONObject + ")");
        }
        st(-1, System.currentTimeMillis() - currentTimeMillis, false, "没有wifi网络下获取手机号权限", -1, this.eb);
        return "";
    }

    public int ix() {
        int i = this.k;
        if (i <= 0) {
            return -1;
        }
        Context context = this.l;
        if (context == null || i == 1) {
            return -3;
        }
        int st = re.st(context, re.st(context));
        this.mi = st;
        if (st == 0 || st == 2) {
            return -2;
        }
        String st2 = eb.st(st());
        st2.hashCode();
        switch (st2) {
            case "1":
                return 1;
            case "2":
                return 3;
            case "3":
                return 2;
            default:
                return -3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(final int i, final long j, final boolean z, final String str, final int i2, final int i3) {
        ax.st("transmit_TTWifiObject", "TTWifiObject sendWifiEvent duration:" + j + "  networkType:" + i + "   s:" + z + "  detailInfo:" + str + " simType:" + i2 + "  redirectTime:" + i3);
        com.byazt.zc.k.st(this.st, "wifi_auth", "click_other", new com.byazt.ao.st() { // from class: com.byazt.osb.st.3
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject) throws JSONException {
                jSONObject.put("duration", j);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("wifi_auth_referer", "huoshan_JSSDK");
                jSONObject2.putOpt("wifi_auth_network_type", Integer.valueOf(i));
                jSONObject2.putOpt("wifi_auth_duration", Long.valueOf(j));
                jSONObject2.putOpt("wifi_auth_status", z ? "success" : "failure");
                String str2 = str;
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject2.putOpt("wifi_auth_detail_info", str2);
                jSONObject2.putOpt("wifi_auth_carrier", Integer.valueOf(i2));
                jSONObject2.putOpt("wifi_auth_redirect_time", Integer.valueOf(i3));
                jSONObject.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, jSONObject2.toString());
            }
        });
    }

    public static String st() {
        TelephonyManager st;
        try {
            com.byazt.cy.k f = com.byazt.hv.dm.iy().f();
            if ((f == null || f.l()) && (st = f.st()) != null) {
                return st.createForSubscriptionId(SubscriptionManager.getDefaultDataSubscriptionId()).getSimOperator();
            }
            return null;
        } catch (Exception e) {
            ax.k("transmit_TTWifiObject", " getActiveSimOperator error :" + e.toString());
            return null;
        }
    }
}
