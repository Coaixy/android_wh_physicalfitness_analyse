package com.byazt.au;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.Looper;
import com.acse.ottn.p3;
import com.baidu.oauth.sdkbqt.result.OauthResult;
import com.byazt.hd.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import com.tianmu.http.constant.HttpConstant;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HW_ERR_REASON, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class dm {
    public final com.byazt.au.ix ix;
    public final Context st;
    public boolean l = false;
    public int k = 0;
    public int eb = -3;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HW_ERR_REASON, 889})
    public static class ix {
        public static volatile ix eb;
        public Network ix;
        public boolean k;
        public ConnectivityManager.NetworkCallback l;
        public final Runnable mi = new Runnable() { // from class: com.byazt.au.dm.ix.2
            @Override // java.lang.Runnable
            public void run() {
                ix.this.st();
            }
        };
        public Handler re;
        public ConnectivityManager st;

        private ix(Context context) {
            try {
                this.st = (ConnectivityManager) context.getSystemService("connectivity");
                this.re = new Handler(Looper.getMainLooper());
            } catch (Exception e) {
                ax.st(e);
            }
        }

        public static ix st(Context context) {
            if (eb == null) {
                synchronized (ix.class) {
                    try {
                        if (eb == null) {
                            eb = new ix(context);
                        }
                    } finally {
                    }
                }
            }
            return eb;
        }

        @TargetApi(21)
        public void st(final ConnectivityManager.NetworkCallback networkCallback) {
            NetworkInfo networkInfo;
            this.re.removeCallbacks(this.mi);
            ConnectivityManager connectivityManager = this.st;
            if (connectivityManager == null) {
                ax.st("transmit_business", "forceNet mConnectivityManager is null");
                return;
            }
            Network network = this.ix;
            if (network != null && !this.k && (networkInfo = connectivityManager.getNetworkInfo(network)) != null && networkInfo.isAvailable()) {
                ax.st("transmit_business", "forceNet reuse network");
                networkCallback.onAvailable(this.ix);
                return;
            }
            ConnectivityManager.NetworkCallback networkCallback2 = this.l;
            if (networkCallback2 != null) {
                try {
                    this.st.unregisterNetworkCallback(networkCallback2);
                } catch (Exception e) {
                    ax.st(e);
                    this.l = null;
                }
                ax.st("transmit_business", "forceNet clear");
            }
            NetworkRequest build = new NetworkRequest.Builder().addCapability(12).addTransportType(0).build();
            ConnectivityManager.NetworkCallback networkCallback3 = new ConnectivityManager.NetworkCallback() { // from class: com.byazt.au.dm.ix.1
                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network2) {
                    try {
                        if (ix.this.st.getNetworkCapabilities(network2).hasTransport(0)) {
                            ix.this.ix = network2;
                            networkCallback.onAvailable(network2);
                            ix.this.k = false;
                        } else {
                            ax.st("transmit_business", "forceNet check fail...");
                            ix.this.ix = null;
                            networkCallback.onAvailable(null);
                            ix.this.k = true;
                        }
                    } catch (Exception e2) {
                        ax.st(e2);
                        networkCallback.onAvailable(null);
                    }
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network2) {
                    ix.this.k = true;
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onUnavailable() {
                    super.onUnavailable();
                    networkCallback.onUnavailable();
                }
            };
            this.l = networkCallback3;
            this.st.requestNetwork(build, networkCallback3, 5000);
        }

        public void st(long j) {
            this.re.postDelayed(this.mi, j);
        }

        public void st() {
            if (this.st == null) {
                return;
            }
            try {
                if (this.l == null) {
                    return;
                }
                ax.st("transmit_business", "unregisterNetwork");
                this.st.unregisterNetworkCallback(this.l);
                this.l = null;
                this.ix = null;
            } catch (Exception e) {
                ax.st(e);
            }
        }
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HW_ERR_REASON, 109})
    public static final class st {
        public static String st(int i) {
            switch (i) {
                case 200:
                    return "200_但取号失败";
                case 102101:
                    return "无网络状态";
                case 102102:
                    return OauthResult.RESULT_MSG_NETWORK_EXCEPTION;
                case 102103:
                    return "预取号只开WiFi";
                case 102203:
                    return "输入参数错误";
                case 102204:
                    return "崩溃错误";
                case 102508:
                    return "数据网络切换失败";
                case 200010:
                    return "imsi获取失败或者没有sim卡，预取号失败";
                case 200050:
                    return "EOF异常";
                default:
                    return "wifi取号失败....";
            }
        }
    }

    public dm(Context context, com.byazt.au.ix ixVar) {
        this.st = context;
        this.ix = ixVar;
    }

    public void st(String str, k kVar) {
        if (kVar == null) {
            return;
        }
        boolean st2 = re.st(this.st);
        this.k = re.st(this.st, st2);
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject optJSONObject = jSONObject.optJSONObject("headers");
            JSONObject optJSONObject2 = jSONObject.optJSONObject("params");
            Map<String, List<String>> st3 = st(optJSONObject);
            String upperCase = jSONObject.optString("method").toUpperCase();
            String optString = jSONObject.optString("url");
            this.ix.st("method", upperCase);
            this.ix.st("url", optString);
            this.eb = jSONObject.optInt("operType");
            try {
                if (st(st2, this.ix, kVar)) {
                    if (this.l) {
                        st(st3, optJSONObject2, kVar);
                    } else {
                        st(null, st3, optJSONObject2, kVar);
                    }
                }
            } catch (Throwable th) {
                ax.st(th);
                kVar.st(false, this.k, 102204, st.st(102204), null, null);
            }
        } catch (JSONException e) {
            ax.st(e);
            kVar.st(false, this.k, 102203, st.st(102203), null, null);
        }
    }

    private Map<String, List<String>> st(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                String optString = jSONObject.optString(next);
                List list = (List) hashMap.get(next);
                if (list == null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(optString);
                    hashMap.put(next, arrayList);
                } else {
                    list.add(optString);
                }
            }
        } catch (Exception e) {
            ax.st(e);
        }
        return hashMap;
    }

    private boolean st(boolean z, com.byazt.au.ix ixVar, k kVar) {
        ixVar.st("networktype", this.k);
        ax.st("transmit_business", "preCheck networkType:" + this.k);
        String packageName = this.st.getPackageName();
        String st2 = l.st(eb.st(this.st, packageName));
        ixVar.st("apppackage", packageName);
        ixVar.st("appsign", st2);
        int i = this.k;
        if (i == 3) {
            this.l = true;
        }
        if (!z) {
            kVar.st(false, i, 200010, st.st(200010), null, null);
            return false;
        }
        if (i == 0) {
            kVar.st(false, i, 102101, st.st(102101), null, null);
            return false;
        }
        if (i != 2) {
            return true;
        }
        kVar.st(false, i, 102103, st.st(102103), null, null);
        return false;
    }

    @TargetApi(21)
    private void st(final Map<String, List<String>> map, final JSONObject jSONObject, final k kVar) {
        ax.st("transmit_business", "wifiSwitchAndDoRequest");
        final ix st2 = ix.st(this.st);
        ix.st(this.st).st(new ConnectivityManager.NetworkCallback() { // from class: com.byazt.au.dm.1
            public final AtomicBoolean re = new AtomicBoolean(false);

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onAvailable(Network network) {
                ax.st("transmit_business", "wifiSwitchAndDoRequest onAvailable:".concat(String.valueOf(network)));
                if (this.re.getAndSet(true) || network == null) {
                    return;
                }
                dm.this.st(network, map, jSONObject, kVar);
                st2.st(1000L);
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public void onUnavailable() {
                ax.st("transmit_business", "wifiSwitchAndDoRequest onUnavailable");
                kVar.st(false, dm.this.k, 102508, st.st(102508), null, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Network network, Map<String, List<String>> map, JSONObject jSONObject, k kVar) {
        String st2 = this.ix.st("url");
        String st3 = this.ix.st("method");
        lg lgVar = new lg(st2, st3, map, jSONObject);
        lgVar.st(this.ix.st("apppackage"));
        lgVar.ix(this.ix.st("appsign"));
        if (p3.f.equalsIgnoreCase(st3)) {
            lgVar.st("Content-Type", HttpConstant.DEFAULT_CONTENT_TYPE);
        }
        try {
            com.byazt.uak.st.st(lgVar, this.ix.ix("networktype"), this.ix.st("apppackage"), this.eb);
            st(network, lgVar, kVar);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0203  */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.byazt.au.dm] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v24, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v28 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v31 */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.io.Closeable] */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(android.net.Network r19, com.byazt.au.lg r20, com.byazt.au.k r21) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.au.dm.st(android.net.Network, com.byazt.au.lg, com.byazt.au.k):void");
    }

    private void st(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                ax.st(e);
            }
        }
    }
}
