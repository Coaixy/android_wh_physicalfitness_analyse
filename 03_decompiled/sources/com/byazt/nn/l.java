package com.byazt.nn;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.framework.common.BundleUtil;
import com.tencent.smtt.sdk.TbsListener;
import com.tianmu.http.constant.HttpConstant;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@com.byazt.od.st(st = {0, 1, 1550, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements ix {
    public final eb ix;
    public com.byazt.ul.eb l;
    public final Context st;

    @com.byazt.od.st(st = {0, 1, 1550, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    @SuppressLint({"StaticFieldLeak"})
    public class st extends com.byazt.bz.ix {
        public final k ix;
        public final Map<String, String> k;
        public final String l;

        private String l(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            if (str.contains("{TS}") || str.contains("__TS__")) {
                long currentTimeMillis = System.currentTimeMillis();
                str = str.replace("{TS}", String.valueOf(currentTimeMillis)).replace("__TS__", String.valueOf(currentTimeMillis));
            }
            return ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(this.l)) ? str.replace("{UID}", this.l).replace("__UID__", this.l) : str;
        }

        public String ix(String str) {
            if (TextUtils.isEmpty(str)) {
                return str;
            }
            try {
                return str.replace("[ss_random]", String.valueOf(l.ix().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
            } catch (Exception e) {
                ax.st(e);
                return str;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            com.byazt.pc.eb ebVar;
            com.byazt.ul.k k = l.this.l.k();
            if (k == null || l.this.l.getContext() == null || !k.k()) {
                return;
            }
            if (!st(this.ix.l())) {
                k kVar = this.ix;
                st(null, k, kVar, kVar.l(), "not http url");
                return;
            }
            if (this.ix.eb() == 0) {
                l.this.ix.delete(this.ix);
                k kVar2 = this.ix;
                st(null, k, kVar2, kVar2.l(), "retry max");
                return;
            }
            try {
                if (this.ix.eb() == 5) {
                    l.this.ix.insert(this.ix);
                }
                if (!k.st(l.this.getContext())) {
                    k kVar3 = this.ix;
                    st(null, k, kVar3, kVar3.l(), "no net");
                    return;
                }
                System.currentTimeMillis();
                String l = this.ix.l();
                if (k.m() == 0) {
                    l = l(this.ix.l());
                    if (this.ix.k()) {
                        l = ix(l);
                    }
                }
                String str = l;
                com.byazt.pc.ix mi = k.mi();
                if (mi == null) {
                    st(null, this.ix, str, "no executor");
                    return;
                }
                mi.st("User-Agent", k.eb());
                mi.st("csj_client_source_from", "1");
                if (this.k != null) {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, String> entry : this.k.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    mi.st("csj_extra_info", jSONObject.toString());
                }
                mi.st(str);
                try {
                    ebVar = mi.st();
                } catch (Throwable unused) {
                    ebVar = null;
                }
                if (ebVar == null || !ebVar.st()) {
                    if (ebVar != null && ebVar.l() == 8848) {
                        ebVar.k();
                        l.this.ix.delete(this.ix);
                    }
                    com.byazt.ul.eb unused2 = l.this.l;
                    this.ix.st(r0.eb() - 1);
                    if (this.ix.eb() == 0) {
                        l.this.ix.delete(this.ix);
                        com.byazt.ul.eb unused3 = l.this.l;
                    } else {
                        l.this.ix.update(this.ix);
                    }
                    if (ebVar != null) {
                        ebVar.k();
                        System.currentTimeMillis();
                    } else {
                        System.currentTimeMillis();
                    }
                } else {
                    l.this.ix.delete(this.ix);
                    com.byazt.ul.eb unused4 = l.this.l;
                    System.currentTimeMillis();
                }
                st(ebVar, k, this.ix, str, null);
            } catch (Throwable unused5) {
            }
        }

        public boolean st(String str) {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            return str.startsWith("http://") || str.startsWith(HttpConstant.HTTPS);
        }

        private st(k kVar, String str, Map<String, String> map) {
            super("AdsStats");
            this.ix = kVar;
            this.l = str;
            this.k = map;
        }

        private void st(com.byazt.pc.eb ebVar, com.byazt.ul.k kVar, k kVar2, String str, String str2) {
            try {
                kVar.st(this.ix.st(), st(ebVar, kVar2, str, str2));
            } catch (Exception e) {
                ax.st(e);
            }
        }

        private JSONObject st(com.byazt.pc.eb ebVar, k kVar, String str, String str2) {
            JSONObject jSONObject = new JSONObject();
            if (kVar == null) {
                return jSONObject;
            }
            try {
                jSONObject.put("retry_count", 5 - kVar.eb());
                JSONObject st = kVar.st();
                if (st != null) {
                    jSONObject.put("track_type", st.optString("track_type", ""));
                }
                jSONObject.put("url", str);
                jSONObject.put("current", System.currentTimeMillis());
                jSONObject.put(a.hnadst, str2);
                if (ebVar != null) {
                    jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_HTTP_CODE, ebVar.l());
                    String ix = ebVar.ix();
                    if (!TextUtils.isEmpty(ix)) {
                        if (ix.length() > 5000) {
                            ix = ix.substring(0, 5000);
                        }
                        jSONObject.put("http_response", ix);
                    }
                    jSONObject.put("success", ebVar.st() ? 1 : 0);
                }
            } catch (JSONException unused) {
            }
            return jSONObject;
        }
    }

    public l(eb ebVar, com.byazt.ul.eb ebVar2) {
        this.st = ebVar2.getContext();
        this.ix = ebVar;
        this.l = ebVar2;
    }

    public Context getContext() {
        Context context = this.st;
        return context == null ? this.l.getContext() : context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Random ix() {
        try {
            return SecureRandom.getInstanceStrong();
        } catch (Throwable unused) {
            return new SecureRandom();
        }
    }

    @Override // com.byazt.nn.ix
    public void st(String str, List<String> list, boolean z, Map<String, String> map, JSONObject jSONObject) {
        com.byazt.ul.k k = this.l.k();
        if (k == null || this.l.getContext() == null || k.dm() == null || !k.k() || list == null || list.size() == 0) {
            return;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            k.dm().execute(new st(new k(UUID.randomUUID().toString() + BundleUtil.UNDERLINE_TAG + System.currentTimeMillis(), it.next(), z, 5, jSONObject, 1), str, map));
        }
    }

    @Override // com.byazt.nn.ix
    public void st(final String str) {
        com.byazt.ul.k k = this.l.k();
        if (k == null || this.l.getContext() == null || !k.k()) {
            return;
        }
        com.byazt.bz.ix ixVar = new com.byazt.bz.ix("trackFailedUrls") { // from class: com.byazt.nn.l.1
            @Override // java.lang.Runnable
            public void run() {
                l.this.st(l.this.ix.st(), str);
            }
        };
        ixVar.st(1);
        if (k.dm() != null) {
            k.dm().execute(ixVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(List<k> list, String str) {
        if (list == null || list.size() == 0) {
            return;
        }
        com.byazt.ul.k k = this.l.k();
        for (k kVar : list) {
            if (k != null && k.dm() != null) {
                k.dm().execute(new st(kVar, str, null));
            }
        }
    }
}
