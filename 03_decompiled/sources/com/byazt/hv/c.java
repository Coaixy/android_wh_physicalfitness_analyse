package com.byazt.hv;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import com.byazt.hv.dm;
import com.byazt.hv.x;
import com.byazt.iv.gu;
import com.byazt.iv.tp;
import com.byazt.iv.uh;
import com.byazt.iv.yq;
import com.byazt.nt.PluginConstants;
import com.byazt.pw.BaseConstants;
import com.byazt.tmb.id;
import com.byazt.tmb.jn;
import com.byazt.tmb.nh;
import com.byazt.tmb.rt;
import com.byazt.tmb.zw;
import com.byazt.wg.l;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.hihonor.adsdk.base.c;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.ads.ClickAreaSource;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.openalliance.ad.constant.ba;
import com.igexin.assist.sdk.AssistPushConsts;
import com.obs.services.internal.utils.Mimetypes;
import com.tencent.open.SocialConstants;
import com.tianmu.http.constant.HttpConstant;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.io.IOException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 26, 169})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class c implements x<com.byazt.zc.st> {
    public static final AtomicInteger ix = new AtomicInteger(0);
    public static final AtomicInteger l = new AtomicInteger(0);
    public AtomicLong k = new AtomicLong(0);
    public final Context st;

    @com.byazt.od.st(st = {0, 1, 26, 2118})
    public static class ix {
        public final boolean ix;
        public final int st;

        private ix(int i, boolean z) {
            this.st = i;
            this.ix = z;
        }

        public static ix st(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new ix(jSONObject.optInt("error_code"), jSONObject.optBoolean("result"));
        }
    }

    @com.byazt.od.st(st = {0, 1, 26, MediaPlayer.MEDIA_PLAYER_OPTION_OUTLET_DROP_FRAME_TYPE})
    public static class k {
        public final boolean ix;
        public final jn l;
        public final int st;

        private k(int i, boolean z, jn jnVar) {
            this.st = i;
            this.ix = z;
            this.l = jnVar;
        }

        public static k st(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int optInt = jSONObject.optInt("code");
            boolean optBoolean = jSONObject.optBoolean("verify");
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            jn jnVar = new jn();
            if (optJSONObject != null) {
                try {
                    jnVar.st(optJSONObject.optInt("reason"));
                    jnVar.ix(optJSONObject.optInt("corp_type"));
                    jnVar.l(optJSONObject.optInt(MediationConstant.REWARD_AMOUNT));
                    jnVar.st(optJSONObject.optString(MediationConstant.REWARD_NAME));
                } catch (Throwable th) {
                    com.byazt.hd.ax.st(th);
                }
            }
            return new k(optInt, optBoolean, jnVar);
        }
    }

    @com.byazt.od.st(st = {0, 1, 26, 96})
    public static class l {
        public final String ix;
        public final nh l;
        public final int st;

        private l(int i, String str, nh nhVar) {
            this.st = i;
            this.ix = str;
            this.l = nhVar;
        }

        public static l st(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int optInt = jSONObject.optInt("code");
            String optString = jSONObject.optString("message");
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            nh nhVar = new nh();
            if (optJSONObject != null) {
                try {
                    nhVar.st(optJSONObject.optBoolean("is_open"));
                    nhVar.st(optJSONObject.optString("req_id"));
                } catch (Throwable th) {
                    com.byazt.hd.ax.st(th);
                }
            }
            return new l(optInt, optString, nhVar);
        }
    }

    @com.byazt.od.st(st = {0, 1, 26, 529})
    public static class st {
        public final com.byazt.tmb.st dm;
        public final String eb;
        public final long ix;
        public final int k;
        public final long l;
        public final String lg;
        public final ArrayList<Integer> m;
        public final String mi;
        public final int re;
        public final int st;

        private st(String str, int i, int i2, String str2, int i3, String str3, com.byazt.tmb.st stVar, long j, long j2, ArrayList<Integer> arrayList) {
            this.st = i;
            this.k = i2;
            this.eb = str2;
            this.mi = str3;
            this.dm = stVar;
            this.lg = str;
            this.re = i3;
            this.ix = j;
            this.l = j2;
            this.m = arrayList;
        }

        public static st st(JSONObject jSONObject) {
            return st(jSONObject, null, null);
        }

        public static st st(JSONObject jSONObject, com.byazt.cy.ix ixVar, rt rtVar) {
            Object obj;
            String optString = jSONObject.optString("did");
            int optInt = jSONObject.optInt("processing_time_ms");
            long optLong = jSONObject.optLong("s_receive_ts");
            long optLong2 = jSONObject.optLong("s_send_ts");
            int optInt2 = jSONObject.optInt("status_code");
            String optString2 = jSONObject.optString(SocialConstants.PARAM_APP_DESC);
            String optString3 = jSONObject.optString("request_id");
            int optInt3 = jSONObject.optInt("reason");
            Pair<com.byazt.tmb.st, ArrayList<Integer>> st = com.byazt.hv.st.st(jSONObject, ixVar, rtVar, optLong2);
            if (st != null && (obj = st.first) != null) {
                ((com.byazt.tmb.st) obj).st(jSONObject.optLong("request_after"));
            }
            return st == null ? new st(optString, optInt, optInt2, optString2, optInt3, optString3, null, optLong, optLong2, null) : new st(optString, optInt, optInt2, optString2, optInt3, optString3, (com.byazt.tmb.st) st.first, optLong, optLong2, (ArrayList) st.second);
        }
    }

    public c(Context context) {
        this.st = context;
    }

    private boolean ix(int i) {
        return i == 3 || i == 4;
    }

    private boolean l(String str) {
        if (com.byazt.lw.l.l()) {
            return true;
        }
        if (!com.byazt.lw.l.ix(str)) {
            return false;
        }
        String k2 = com.byazt.lw.l.k();
        if (!TextUtils.isEmpty(k2)) {
            com.byazt.vl.ax.st(k2, System.currentTimeMillis(), true);
        }
        return true;
    }

    public void eb(final com.byazt.cy.ix ixVar, final rt rtVar, final int i, x.ix ixVar2) {
        final com.byazt.gn.st stVar = new com.byazt.gn.st(ixVar2);
        com.byazt.id.mi.ix(new com.byazt.id.lg("bid_p_f") { // from class: com.byazt.hv.c.22
            @Override // java.lang.Runnable
            public void run() {
                c.this.st(ixVar, rtVar, i, stVar, "/api/ad/union/server_bidding/pre_fetch/", 1);
            }
        });
    }

    public void k(com.byazt.cy.ix ixVar, rt rtVar, int i, x.ix ixVar2) {
        ix(ixVar, rtVar, i, ixVar2, "/api/ad/union/sdk/get_ads/", 5);
    }

    private boolean ix(String str) {
        if (com.byazt.lw.l.st()) {
            return true;
        }
        if (!com.byazt.lw.l.st(str)) {
            return false;
        }
        String ix2 = com.byazt.lw.l.ix();
        if (!TextUtils.isEmpty(ix2)) {
            com.byazt.vl.ax.st(ix2, System.currentTimeMillis(), false);
        }
        return true;
    }

    private boolean k(com.byazt.cy.ix ixVar) {
        return ixVar != null && ixVar.mi() == 320 && ixVar.re() == 640;
    }

    private void k(String str) {
        com.byazt.rf.l l2 = com.byazt.xn.eb.st().ix().l();
        l2.st(str);
        l2.st(new com.byazt.ng.st() { // from class: com.byazt.hv.c.18
            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
            }

            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, IOException iOException) {
            }
        });
    }

    @Override // com.byazt.hv.x
    public void l(final com.byazt.cy.ix ixVar, final rt rtVar, final int i, x.ix ixVar2) {
        final com.byazt.gn.st stVar = new com.byazt.gn.st(ixVar2);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            com.byazt.id.mi.ix(new com.byazt.id.lg("bid_g_m") { // from class: com.byazt.hv.c.23
                @Override // java.lang.Runnable
                public void run() {
                    c.this.st(ixVar, rtVar, i, stVar, "/api/ad/union/server_bidding/get_materials/", 3);
                }
            });
        } else {
            st(ixVar, rtVar, i, stVar, "/api/ad/union/server_bidding/get_materials/", 3);
        }
    }

    @Override // com.byazt.hv.x
    public void ix(final com.byazt.cy.ix ixVar, final rt rtVar, final int i, x.ix ixVar2) {
        final com.byazt.gn.st stVar = new com.byazt.gn.st(ixVar2);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            com.byazt.id.mi.ix(new com.byazt.id.lg("bid_pre") { // from class: com.byazt.hv.c.12
                @Override // java.lang.Runnable
                public void run() {
                    c.this.st(ixVar, rtVar, i, stVar, "/api/ad/union/server_bidding/pre_cache/", 2);
                }
            });
        } else {
            st(ixVar, rtVar, i, stVar, "/api/ad/union/server_bidding/pre_cache/", 2);
        }
    }

    private static String l(com.byazt.cy.ix ixVar) {
        String gi = dm.iy().gi();
        String re = dm.iy().re();
        dm.iy().ix((String) null);
        String i = ixVar != null ? ixVar.i() : null;
        if (TextUtils.isEmpty(gi)) {
            return st(i, re);
        }
        try {
            if (!TextUtils.isEmpty(gi) && gi.contains("game_adapter_did")) {
                gi = st(new JSONArray(gi)).toString();
            }
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        if (TextUtils.isEmpty(i)) {
            return st(gi, re);
        }
        HashSet hashSet = new HashSet();
        try {
            JSONArray jSONArray = new JSONArray(i);
            int length = jSONArray.length();
            boolean z = false;
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                if (jSONObject != null) {
                    String optString = jSONObject.optString("name", null);
                    if (TextUtils.equals("is_shake_ads", optString)) {
                        if (TextUtils.equals(re, "0")) {
                            jSONObject.put("value", "0");
                            dm.iy().ix("0");
                        } else {
                            dm.iy().ix(jSONObject.optString("value"));
                        }
                        z = true;
                    }
                    hashSet.add(optString);
                }
            }
            try {
                JSONArray jSONArray2 = new JSONArray(gi);
                int length2 = jSONArray2.length();
                for (int i3 = 0; i3 < length2; i3++) {
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i3);
                    if (jSONObject2 != null) {
                        String optString2 = jSONObject2.optString("name", null);
                        if (!hashSet.contains(optString2)) {
                            if (TextUtils.equals("is_shake_ads", optString2)) {
                                if (TextUtils.equals(re, "0")) {
                                    jSONObject2.put("value", "0");
                                    dm.iy().ix("0");
                                } else {
                                    dm.iy().ix(jSONObject2.optString("value"));
                                }
                                z = true;
                            }
                            jSONArray.put(jSONObject2);
                        }
                    }
                }
                if (!z) {
                    jSONArray = ix(jSONArray, re);
                }
                return st(st(jSONArray), re).toString();
            } catch (Throwable unused) {
                return st(i, re);
            }
        } catch (Throwable unused2) {
            return st(gi, re);
        }
    }

    public JSONObject st(com.byazt.cy.ix ixVar, rt rtVar, int i, boolean z, int i2, boolean z2) {
        return st(ixVar, rtVar, i, z, i2, z2, (String) null);
    }

    private void ix(final com.byazt.cy.ix ixVar, final rt rtVar, final int i, final x.ix ixVar2, String str, final int i2) {
        final com.byazt.tmb.ix ixVar3 = new com.byazt.tmb.ix();
        ixVar3.st(ixVar);
        try {
            boolean[] zArr = {false};
            if (st(ixVar, ixVar3, ixVar2, i2 == 5, rtVar, i, zArr)) {
                return;
            }
            com.byazt.rf.eb st2 = st(ixVar, rtVar, i, ixVar2, str, i2, ixVar3, zArr[0]);
            if (st2 == null) {
                ixVar3.st(-15);
                ixVar2.st(-15, mi.st(-15), ixVar3);
            } else {
                st2.st(new com.byazt.ng.st() { // from class: com.byazt.hv.c.19
                    @Override // com.byazt.ng.st
                    public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar4) {
                        c.this.st(kVar, ixVar4, ixVar3, ixVar2, ixVar, rtVar, i, i2);
                    }

                    @Override // com.byazt.ng.st
                    public void st(com.byazt.rf.k kVar, IOException iOException) {
                        c.this.st(kVar, iOException, ixVar3, ixVar2);
                    }
                });
                com.byazt.hv.k.st().l();
                st();
            }
        } catch (Throwable th) {
            st(th, ixVar3, ixVar2);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(49:0|1|(3:158|159|(44:161|6|(2:10|(1:(1:13)(1:14))(1:15))|16|(2:(1:21)|(1:25))(2:151|(1:156))|26|27|(1:29)|(2:31|(1:33))(1:149)|34|(1:36)|37|(1:147)|43|(1:47)|48|(1:50)|51|(1:53)(1:146)|54|(2:142|143)|56|(1:58)|59|(1:61)(1:141)|62|(16:67|68|69|70|71|(11:73|(1:77)|78|(1:82)|83|(1:85)|86|87|(1:89)(1:135)|(1:91)|92)(1:136)|93|94|(1:134)(1:98)|99|(1:101)|102|(1:105)|106|(4:108|(3:110|(1:112)(1:117)|113)(1:118)|114|(1:116))|(2:120|121)(8:123|(1:125)|126|(1:128)|129|(1:131)|132|133))|140|68|69|70|71|(0)(0)|93|94|(1:96)|134|99|(0)|102|(1:105)|106|(0)|(0)(0)))|3|(1:5)(1:157)|6|(3:8|10|(0)(0))|16|(0)(0)|26|27|(0)|(0)(0)|34|(0)|37|(1:39)|147|43|(2:45|47)|48|(0)|51|(0)(0)|54|(0)|56|(0)|59|(0)(0)|62|(18:64|67|68|69|70|71|(0)(0)|93|94|(0)|134|99|(0)|102|(0)|106|(0)|(0)(0))|140|68|69|70|71|(0)(0)|93|94|(0)|134|99|(0)|102|(0)|106|(0)|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:101:0x02ed A[Catch: all -> 0x03e3, TryCatch #0 {all -> 0x03e3, blocks: (B:71:0x01e1, B:73:0x01e9, B:75:0x01f3, B:77:0x01f9, B:80:0x0202, B:82:0x0208, B:83:0x0211, B:85:0x021b, B:86:0x0228, B:89:0x0236, B:91:0x024f, B:92:0x0258, B:93:0x028b, B:96:0x02b8, B:98:0x02bb, B:99:0x02c5, B:101:0x02ed, B:102:0x02f2, B:105:0x0336, B:106:0x0346, B:108:0x0351, B:110:0x0378, B:113:0x0382, B:114:0x0397, B:116:0x039b, B:118:0x038a, B:120:0x03a7, B:125:0x03b0, B:126:0x03b9, B:128:0x03c3, B:129:0x03d0, B:131:0x03d4, B:132:0x03e0, B:135:0x023d), top: B:70:0x01e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0334 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0351 A[Catch: all -> 0x03e3, TryCatch #0 {all -> 0x03e3, blocks: (B:71:0x01e1, B:73:0x01e9, B:75:0x01f3, B:77:0x01f9, B:80:0x0202, B:82:0x0208, B:83:0x0211, B:85:0x021b, B:86:0x0228, B:89:0x0236, B:91:0x024f, B:92:0x0258, B:93:0x028b, B:96:0x02b8, B:98:0x02bb, B:99:0x02c5, B:101:0x02ed, B:102:0x02f2, B:105:0x0336, B:106:0x0346, B:108:0x0351, B:110:0x0378, B:113:0x0382, B:114:0x0397, B:116:0x039b, B:118:0x038a, B:120:0x03a7, B:125:0x03b0, B:126:0x03b9, B:128:0x03c3, B:129:0x03d0, B:131:0x03d4, B:132:0x03e0, B:135:0x023d), top: B:70:0x01e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03a7 A[Catch: all -> 0x03e3, TryCatch #0 {all -> 0x03e3, blocks: (B:71:0x01e1, B:73:0x01e9, B:75:0x01f3, B:77:0x01f9, B:80:0x0202, B:82:0x0208, B:83:0x0211, B:85:0x021b, B:86:0x0228, B:89:0x0236, B:91:0x024f, B:92:0x0258, B:93:0x028b, B:96:0x02b8, B:98:0x02bb, B:99:0x02c5, B:101:0x02ed, B:102:0x02f2, B:105:0x0336, B:106:0x0346, B:108:0x0351, B:110:0x0378, B:113:0x0382, B:114:0x0397, B:116:0x039b, B:118:0x038a, B:120:0x03a7, B:125:0x03b0, B:126:0x03b9, B:128:0x03c3, B:129:0x03d0, B:131:0x03d4, B:132:0x03e0, B:135:0x023d), top: B:70:0x01e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0164 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057 A[Catch: all -> 0x0026, TryCatch #2 {all -> 0x0026, blocks: (B:159:0x0017, B:161:0x0021, B:8:0x003c, B:10:0x0042, B:13:0x004e, B:14:0x0053, B:15:0x0057, B:19:0x005f, B:21:0x0063, B:23:0x0068, B:25:0x0070, B:45:0x00e9, B:47:0x00f1, B:48:0x00f6, B:50:0x00fd, B:51:0x0102, B:54:0x012c, B:154:0x0085, B:156:0x0089, B:3:0x0029, B:5:0x002f), top: B:158:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7 A[Catch: all -> 0x00e5, TryCatch #1 {all -> 0x00e5, blocks: (B:27:0x008c, B:29:0x00a7, B:31:0x00ae, B:33:0x00bc, B:34:0x00c3, B:36:0x00c9, B:37:0x00ce, B:39:0x00d4, B:41:0x00da, B:147:0x00e0), top: B:26:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ae A[Catch: all -> 0x00e5, TryCatch #1 {all -> 0x00e5, blocks: (B:27:0x008c, B:29:0x00a7, B:31:0x00ae, B:33:0x00bc, B:34:0x00c3, B:36:0x00c9, B:37:0x00ce, B:39:0x00d4, B:41:0x00da, B:147:0x00e0), top: B:26:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c9 A[Catch: all -> 0x00e5, TryCatch #1 {all -> 0x00e5, blocks: (B:27:0x008c, B:29:0x00a7, B:31:0x00ae, B:33:0x00bc, B:34:0x00c3, B:36:0x00c9, B:37:0x00ce, B:39:0x00d4, B:41:0x00da, B:147:0x00e0), top: B:26:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fd A[Catch: all -> 0x0026, TryCatch #2 {all -> 0x0026, blocks: (B:159:0x0017, B:161:0x0021, B:8:0x003c, B:10:0x0042, B:13:0x004e, B:14:0x0053, B:15:0x0057, B:19:0x005f, B:21:0x0063, B:23:0x0068, B:25:0x0070, B:45:0x00e9, B:47:0x00f1, B:48:0x00f6, B:50:0x00fd, B:51:0x0102, B:54:0x012c, B:154:0x0085, B:156:0x0089, B:3:0x0029, B:5:0x002f), top: B:158:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a7 A[Catch: all -> 0x017f, TryCatch #3 {all -> 0x017f, blocks: (B:143:0x0164, B:56:0x0183, B:58:0x01a7, B:59:0x01ac, B:62:0x01b9, B:68:0x01d8), top: B:142:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e9 A[Catch: all -> 0x03e3, TryCatch #0 {all -> 0x03e3, blocks: (B:71:0x01e1, B:73:0x01e9, B:75:0x01f3, B:77:0x01f9, B:80:0x0202, B:82:0x0208, B:83:0x0211, B:85:0x021b, B:86:0x0228, B:89:0x0236, B:91:0x024f, B:92:0x0258, B:93:0x028b, B:96:0x02b8, B:98:0x02bb, B:99:0x02c5, B:101:0x02ed, B:102:0x02f2, B:105:0x0336, B:106:0x0346, B:108:0x0351, B:110:0x0378, B:113:0x0382, B:114:0x0397, B:116:0x039b, B:118:0x038a, B:120:0x03a7, B:125:0x03b0, B:126:0x03b9, B:128:0x03c3, B:129:0x03d0, B:131:0x03d4, B:132:0x03e0, B:135:0x023d), top: B:70:0x01e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02b8 A[Catch: all -> 0x03e3, TRY_ENTER, TryCatch #0 {all -> 0x03e3, blocks: (B:71:0x01e1, B:73:0x01e9, B:75:0x01f3, B:77:0x01f9, B:80:0x0202, B:82:0x0208, B:83:0x0211, B:85:0x021b, B:86:0x0228, B:89:0x0236, B:91:0x024f, B:92:0x0258, B:93:0x028b, B:96:0x02b8, B:98:0x02bb, B:99:0x02c5, B:101:0x02ed, B:102:0x02f2, B:105:0x0336, B:106:0x0346, B:108:0x0351, B:110:0x0378, B:113:0x0382, B:114:0x0397, B:116:0x039b, B:118:0x038a, B:120:0x03a7, B:125:0x03b0, B:126:0x03b9, B:128:0x03c3, B:129:0x03d0, B:131:0x03d4, B:132:0x03e0, B:135:0x023d), top: B:70:0x01e1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject st(com.byazt.cy.ix r22, com.byazt.tmb.rt r23, int r24, boolean r25, int r26, boolean r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 996
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hv.c.st(com.byazt.cy.ix, com.byazt.tmb.rt, int, boolean, int, boolean, java.lang.String):org.json.JSONObject");
    }

    private JSONObject ix(com.byazt.su.ix ixVar, List<com.byazt.uj.re> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("action", "dislike");
            jSONObject2.put("timestamp", System.currentTimeMillis());
            jSONObject2.put("ad_sdk_version", z.eb);
            com.byazt.hmk.ix.st(this.st, jSONObject2);
            if (ixVar != null) {
                jSONObject2.put(BaseConstants.EVENT_LABEL_EXTRA, ixVar.eb());
                if (ixVar.l() == null) {
                    ixVar.st("other");
                }
                jSONObject2.put("dislike_source", ixVar.l());
            }
            String st2 = st(list);
            if (st2 != null) {
                jSONObject2.put("comment", st2);
                list.clear();
            } else {
                jSONObject2.put("comment", (Object) null);
            }
            jSONObject2.put("filter_words", ix(list));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            jSONObject.put(AssistPushConsts.MSG_TYPE_ACTIONS, jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private JSONArray ix(List<com.byazt.uj.re> list) {
        if (list != null && !list.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            Iterator<com.byazt.uj.re> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().st());
            }
            return jSONArray;
        }
        return new JSONArray();
    }

    private static String ix(com.byazt.cy.ix ixVar) {
        String l2 = l(ixVar);
        Map<String, Object> qj = dm.iy().qj();
        if (qj != null && !qj.isEmpty()) {
            try {
                JSONArray jSONArray = TextUtils.isEmpty(l2) ? new JSONArray() : new JSONArray(l2);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    String optString = optJSONObject != null ? optJSONObject.optString("name") : "";
                    if (!TextUtils.isEmpty(optString) && qj.containsKey(optString)) {
                        qj.remove(optString);
                    }
                }
                for (Map.Entry<String, Object> entry : qj.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey())) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("name", entry.getKey());
                        jSONObject.put("value", entry.getValue());
                        jSONArray.put(jSONObject);
                    }
                }
                return st(jSONArray).toString();
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
        }
        return l2;
    }

    private static JSONArray ix(JSONArray jSONArray, String str) {
        JSONObject jSONObject;
        try {
            if (TextUtils.equals("0", str)) {
                jSONObject = new JSONObject();
                jSONObject.put("name", "is_shake_ads");
                jSONObject.put("value", "0");
                dm.iy().ix("0");
            } else {
                jSONObject = null;
            }
            if (jSONObject == null) {
                return jSONArray;
            }
            if (jSONArray != null && jSONArray.length() > 0) {
                jSONArray.put(jSONArray.length(), jSONObject);
                return jSONArray;
            }
            JSONArray jSONArray2 = new JSONArray();
            jSONArray2.put(0, jSONObject);
            return jSONArray2;
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
            return jSONArray;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(id idVar, String str, String str2, final x.l lVar, int i, long j) {
        JSONObject st2 = st(idVar, str, str2);
        com.byazt.rf.eb ix2 = com.byazt.xn.eb.st().ix().ix();
        if (i == 1) {
            ix2.st(idVar.mi());
        } else {
            ix2.st(idVar.st());
        }
        ix2.st(st2);
        ix2.eb(new HashMap());
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        com.byazt.hd.lg.st().postDelayed(new Runnable() { // from class: com.byazt.hv.c.11
            @Override // java.lang.Runnable
            public void run() {
                if (atomicBoolean.get()) {
                    return;
                }
                atomicBoolean.set(true);
                lVar.st(602, "time out!");
            }
        }, j);
        ix2.st(new com.byazt.ng.st() { // from class: com.byazt.hv.c.13
            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                if (atomicBoolean.get()) {
                    return;
                }
                atomicBoolean.set(true);
                if (ixVar == null) {
                    lVar.st(MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_BUFLEN, "response is null!");
                    return;
                }
                if (!ixVar.lg()) {
                    lVar.st(ixVar.ix(), ixVar.l());
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(ixVar.eb());
                    String optString = jSONObject.optString("message");
                    int optInt = jSONObject.optInt("status", -1);
                    if (optInt != 200) {
                        lVar.st(optInt, optString);
                        return;
                    }
                    JSONObject optJSONObject = jSONObject.optJSONObject("data");
                    if (optJSONObject != null) {
                        lVar.st(optJSONObject);
                        return;
                    }
                    lVar.st(MediaPlayer.MEDIA_PLAYER_OPTION_BASEPLAYER_AUDIO_BUFLEN, optString + ", data is null!");
                } catch (Throwable th) {
                    lVar.st(MediaPlayer.MEDIA_PLAYER_OPTION_BASEPLAYER_AUDIO_BUFLEN, th.getMessage());
                }
            }

            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, IOException iOException) {
                if (atomicBoolean.get()) {
                    return;
                }
                atomicBoolean.set(true);
                lVar.st(601, iOException.getMessage());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ix(JSONObject jSONObject, final x.l<com.byazt.kf.ix> lVar) {
        String st2 = uh.st("/api/ad/union/sdk/apply_coupon/v2", false);
        gu guVar = new gu(com.byazt.xn.eb.st().ix().re());
        guVar.st(st2);
        guVar.l(jSONObject, "coupon_apply");
        guVar.eb(new HashMap());
        guVar.st(new com.byazt.ng.st() { // from class: com.byazt.hv.c.17
            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                x.l lVar2 = lVar;
                if (lVar2 != null) {
                    lVar2.st(ixVar);
                }
            }

            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, IOException iOException) {
                x.l lVar2 = lVar;
                if (lVar2 != null) {
                    lVar2.st(601, iOException.getMessage());
                }
            }
        });
    }

    private void st(JSONObject jSONObject, rt rtVar) {
        JSONArray jSONArray;
        if (rtVar == null || (jSONArray = rtVar.eb) == null) {
            return;
        }
        try {
            jSONObject.put("source_temai_product_ids", jSONArray);
        } catch (Exception unused) {
        }
    }

    private void st(com.byazt.tmb.ix ixVar, long j, long j2, long j3, long j4) {
        if (ixVar == null) {
            return;
        }
        ixVar.st(j);
        ixVar.ix(j3);
        ixVar.l(j2);
        ixVar.k(j4);
    }

    private boolean st(String str, rt rtVar) {
        float k2 = com.byazt.eb.eb.st().k();
        if (rtVar != null && rtVar.k == 2 && k2 > 0.0f) {
            return l(str);
        }
        return ix(str);
    }

    @Override // com.byazt.hv.x
    public void st(final com.byazt.cy.ix ixVar, final rt rtVar, final int i, x.ix ixVar2) {
        final com.byazt.gn.st stVar = new com.byazt.gn.st(ixVar2);
        stVar.st(i);
        if ((i != 3 || !com.byazt.fq.re.st(ixVar)) && Looper.myLooper() == Looper.getMainLooper()) {
            com.byazt.id.mi.eb(new com.byazt.id.lg("get_ad") { // from class: com.byazt.hv.c.1
                @Override // java.lang.Runnable
                public void run() {
                    c.this.k(ixVar, rtVar, i, stVar);
                }
            });
        } else {
            k(ixVar, rtVar, i, stVar);
        }
    }

    public com.byazt.ge.ix st(com.byazt.cy.ix ixVar, com.byazt.tmb.ix ixVar2, rt rtVar, int i, int i2, x.ix ixVar3, boolean z) {
        com.byazt.ge.ix ix2;
        com.byazt.br.l.st(ixVar);
        boolean z2 = i2 == 5;
        rtVar.st("buildAdBodyReady", z2);
        JSONObject st2 = st(ixVar, rtVar, i, false, i2, z);
        rtVar.st("doBuildAdBody", z2);
        if (st2 == null) {
            ixVar2.st(-9);
            ixVar3.st(-9, mi.st(-9), ixVar2);
            return null;
        }
        String jSONObject = st2.toString();
        if (i2 == 5) {
            long currentTimeMillis = System.currentTimeMillis();
            ix2 = com.byazt.eb.re.st().st(jSONObject);
            rtVar.st("encrypt", System.currentTimeMillis() - currentTimeMillis, z2);
        } else {
            ix2 = com.byazt.eb.re.st().ix(jSONObject);
        }
        if (ix2 == null) {
            ixVar2.st(-9);
            ixVar3.st(-9, mi.st(-9), ixVar2);
            return null;
        }
        ix2.st(st2);
        return ix2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.cy.ix ixVar, rt rtVar, int i, x.ix ixVar2, String str, int i2) {
        ix(ixVar, rtVar, i, ixVar2, str, i2);
    }

    private boolean st(com.byazt.cy.ix ixVar, com.byazt.tmb.ix ixVar2, x.ix ixVar3, boolean z, rt rtVar, int i, boolean[] zArr) {
        if (ixVar3 == null) {
            return true;
        }
        if (!com.byazt.kl.lg.st()) {
            ixVar2.st(1000);
            ixVar3.st(1000, "广告请求开关已关闭,请联系穿山甲管理员", ixVar2);
            return true;
        }
        if (z) {
            rtVar.st("execGetAdReady", z);
            if (!TextUtils.isEmpty(ixVar.jf()) && rtVar.k <= 0) {
                st(ixVar2, ixVar, ixVar3, rtVar, i);
                com.byazt.vl.ix.st();
                return true;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (st(ixVar.k(), rtVar)) {
                if (com.byazt.lw.re.st().ix(ixVar.k())) {
                    zArr[0] = true;
                    return false;
                }
                ixVar2.st(-8);
                ixVar3.st(-8, mi.st(-8), ixVar2);
                l.incrementAndGet();
                com.byazt.vl.ix.st();
                return true;
            }
            rtVar.st("checkCallFreq", System.currentTimeMillis() - currentTimeMillis, z);
        }
        return false;
    }

    private void st(com.byazt.tmb.ix ixVar, com.byazt.cy.ix ixVar2, final x.ix ixVar3, rt rtVar, int i) {
        ixVar.l(2);
        ixVar.st(ixVar2.jf());
        try {
            boolean z = false;
            JSONObject st2 = com.byazt.eb.re.st(new JSONObject(ixVar2.jf()), false, true);
            if (st2 == null) {
                st(ixVar3, ixVar);
                return;
            }
            st st3 = st.st(st2, ixVar2, rtVar);
            ixVar.st(st3.m);
            f.st(st3.lg);
            int i2 = st3.k;
            if (i2 != 20000) {
                ixVar.st(i2);
                ixVar3.st(st3.k, "reason: " + st3.re + "  message: " + st3.eb, ixVar);
                return;
            }
            com.byazt.tmb.st stVar = st3.dm;
            if (stVar == null) {
                st(ixVar3, ixVar);
                return;
            }
            stVar.st(st2);
            List<zw> ix2 = st3.dm.ix();
            if (ix2 != null) {
                List<zw> arrayList = new ArrayList<>(ix2);
                for (zw zwVar : ix2) {
                    zw st4 = com.byazt.iv.re.st(zwVar.by(), i);
                    if (st4 != null) {
                        arrayList.remove(zwVar);
                        st4.ab(zwVar.cr());
                        arrayList.add(st4);
                    } else if (zwVar.j()) {
                        final String str = st3.mi;
                        if (!TextUtils.isEmpty(str) && rtVar != null) {
                            rtVar.st(str);
                        }
                        final String k2 = ixVar2.k();
                        final String st5 = uh.st(ixVar2);
                        jf.st().l(ixVar2, rtVar, i, new x.ix() { // from class: com.byazt.hv.c.20
                            @Override // com.byazt.hv.x.ix
                            public void st(int i3, String str2, com.byazt.tmb.ix ixVar4) {
                                com.byazt.vl.ax.st().st(i3, str2, str, k2, st5);
                                ixVar3.st(i3, str2, ixVar4);
                            }

                            @Override // com.byazt.hv.x.ix
                            public void st(com.byazt.tmb.st stVar2, com.byazt.tmb.ix ixVar4) {
                                com.byazt.vl.ax.st().st(0, "success", str, k2, st5);
                                ixVar3.st(stVar2, ixVar4);
                            }
                        });
                        z = true;
                    }
                }
                if (z) {
                    return;
                } else {
                    st3.dm.st(arrayList);
                }
            }
            ixVar3.st(st3.dm, ixVar);
        } catch (Throwable th) {
            com.byazt.hd.ax.l("NetApiImpl", "get ad error: ", th);
            st(ixVar3, ixVar);
        }
    }

    private com.byazt.rf.eb st(com.byazt.cy.ix ixVar, rt rtVar, int i, x.ix ixVar2, String str, int i2, com.byazt.tmb.ix ixVar3, boolean z) throws JSONException {
        byte[] bytes;
        Map<String, String> st2;
        com.byazt.ge.ix st3 = st(ixVar, ixVar3, rtVar, i, i2, ixVar2, z);
        if (st3 == null) {
            return null;
        }
        String st4 = uh.st(str, true);
        com.byazt.rf.eb ix2 = com.byazt.xn.eb.st().ix().ix();
        String st5 = com.byazt.rr.l.st(ix2, st4);
        ix2.st(st5);
        if (st3.st() != null) {
            com.byazt.rr.l.st(st3.st(), 0);
        }
        if (i2 == 5) {
            if (st3.k() != null) {
                JSONObject k2 = st3.k();
                ix2.st(k2);
                bytes = k2.toString().getBytes(StandardCharsets.UTF_8);
                ix2.st(false);
            } else {
                if (st3.l() == null) {
                    return null;
                }
                bytes = st3.l();
                ix2.st(Mimetypes.MIMETYPE_OCTET_STREAM, bytes);
                ix2.st(true);
            }
        } else {
            JSONObject k3 = st3.k();
            ix2.st(k3);
            bytes = k3.toString().getBytes(StandardCharsets.UTF_8);
        }
        boolean z2 = i2 == 5;
        rtVar.st("doHttpReqSignReady", z2);
        com.byazt.mw.st st6 = com.byazt.mw.st.st(true);
        rtVar.st("MSInst", z2);
        Map<String, String> st7 = st6.st(st5, bytes);
        rtVar.st("doHttpReqSign", z2);
        if (st7 == null) {
            st7 = new HashMap<>();
        }
        if (i2 == 5 && (st2 = com.byazt.br.l.st(ixVar.k())) != null) {
            st7.putAll(st2);
        }
        yq.st(st7);
        Map<String, String> eb = st3.eb();
        ix2.ix("User-Agent", com.byazt.iv.v.t());
        if (eb != null) {
            st7.putAll(eb);
        }
        if (st7.size() > 0) {
            for (Map.Entry<String, String> entry : st7.entrySet()) {
                ix2.ix(entry.getKey(), entry.getValue());
            }
        }
        ix2.eb(st(bytes, eb, st3));
        rtVar.st("appendHeader", z2);
        return ix2;
    }

    private Map<String, Object> st(byte[] bArr, Map<String, String> map, com.byazt.ge.ix ixVar) {
        HashMap hashMap = new HashMap();
        try {
            com.byazt.ge.st stVar = new com.byazt.ge.st();
            stVar.dm(System.currentTimeMillis());
            stVar.lg(bArr == null ? 0L : bArr.length);
            stVar.l(ixVar.ix());
            if (map != null) {
                stVar.st(map.get("x-pglcypher"));
            }
            stVar.st(ixVar.st());
            com.byazt.ze.st ix2 = com.byazt.iv.dw.ix();
            stVar.ix(ix2 != null ? ix2.getSpecificArmorLoadStatus() : 0);
            stVar.st(jf.ix().ws());
            hashMap.put("load_time_model", stVar);
        } catch (Exception unused) {
        }
        return hashMap;
    }

    private void st() {
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.k.get() >= 30000) {
            this.k.set(currentTimeMillis);
            com.byazt.hd.lg.st().postDelayed(new Runnable() { // from class: com.byazt.hv.c.21
                @Override // java.lang.Runnable
                public void run() {
                    com.byazt.kl.dm.st((com.byazt.kl.eb) null).l();
                }
            }, 10000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(com.byazt.rf.k kVar, IOException iOException, com.byazt.tmb.ix ixVar, x.ix ixVar2) {
        com.byazt.vl.ix.st();
        if (iOException != null) {
            ixVar.st(602);
            ixVar2.st(602, iOException.getMessage(), ixVar);
            com.byazt.hd.ax.st("NetApiImpl", "onFailure: ", 601);
        }
    }

    private void st(Throwable th, com.byazt.tmb.ix ixVar, x.ix ixVar2) {
        if (ixVar2 != null) {
            ixVar.st(4000);
            ixVar2.st(4000, th.getMessage(), ixVar);
            com.byazt.hd.ax.l("NetApiImpl", " msg = ", th.getMessage());
        }
    }

    private void st(com.byazt.kf.ix ixVar, com.byazt.cy.ix ixVar2, int i, rt rtVar, x.ix ixVar3, com.byazt.tmb.ix ixVar4, com.byazt.rf.k kVar) {
        st stVar;
        String str;
        JSONObject jSONObject;
        int i2;
        JSONObject jSONObject2;
        rt rtVar2 = rtVar;
        com.byazt.tmb.ix ixVar5 = ixVar4;
        if (ixVar == null) {
            return;
        }
        if (ixVar.lg()) {
            try {
                com.byazt.ge.st st2 = st(kVar);
                long currentTimeMillis = System.currentTimeMillis();
                String eb = ixVar.eb();
                ixVar5.st(eb);
                com.byazt.br.ix ixVar6 = com.byazt.br.ix.st;
                if (ixVar6 != null) {
                    ixVar6.k("NetApiImpl", "response:");
                    com.byazt.br.ix.st.k("NetApiImpl", eb);
                }
                JSONObject jSONObject3 = new JSONObject(eb);
                int optInt = jSONObject3.optInt("status_code");
                String optString = new JSONObject(ixVar2.jf()).optString("auction_price");
                int i3 = 20000;
                try {
                    if (optInt != 20000) {
                        if (optInt == 40046) {
                            ixVar5.st(optInt);
                            ixVar3.st(40046, mi.st(optInt), ixVar5);
                            return;
                        }
                        return;
                    }
                    JSONObject optJSONObject = jSONObject3.optJSONObject("adms");
                    Iterator<String> keys = optJSONObject.keys();
                    while (keys.hasNext()) {
                        JSONObject jSONObject4 = new JSONObject(optJSONObject.optString(keys.next()));
                        jSONObject4.put("auction_price", optString);
                        JSONObject st3 = com.byazt.eb.re.st(jSONObject4, false, true);
                        if (st3 == null) {
                            st(ixVar3, ixVar4);
                            return;
                        }
                        st st4 = st.st(st3, ixVar2, rtVar2);
                        ixVar5.st(st4.m);
                        int i4 = st4.k;
                        if (i4 != i3) {
                            ixVar5.st(i4);
                            ixVar3.st(st4.k, "reason: " + st4.re + "  message: " + st4.eb, ixVar5);
                            com.byazt.lw.re.st().st(ixVar2.k(), st4.k, st4.re);
                            return;
                        }
                        com.byazt.tmb.st stVar2 = st4.dm;
                        if (stVar2 == null) {
                            st(ixVar3, ixVar4);
                            return;
                        }
                        stVar2.st(st3);
                        long currentTimeMillis2 = System.currentTimeMillis();
                        if (rtVar2 != null) {
                            try {
                                stVar = st4;
                                str = optString;
                                jSONObject = optJSONObject;
                                i2 = 20000;
                                jSONObject2 = st3;
                                st(ixVar4, st2.lg() - rtVar2.mi, st4.st, currentTimeMillis - st2.lg(), currentTimeMillis2 - currentTimeMillis);
                            } catch (Throwable th) {
                                th = th;
                                com.byazt.hd.ax.l("NetApiImpl", "get ad error: ", th);
                                st(ixVar3, ixVar4);
                                return;
                            }
                        } else {
                            stVar = st4;
                            jSONObject = optJSONObject;
                            jSONObject2 = st3;
                            str = optString;
                            i2 = i3;
                        }
                        ixVar3.st(stVar.dm, ixVar4);
                        com.byazt.gfo.ix.st().st(jSONObject2);
                        optJSONObject = jSONObject;
                        rtVar2 = rtVar;
                        ixVar5 = ixVar4;
                        optString = str;
                        i3 = i2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } else {
            int ix2 = ixVar.ix();
            String l2 = ixVar.l();
            ixVar5.st(ix2);
            ixVar3.st(ix2, l2, ixVar5);
        }
    }

    private void st(com.byazt.kf.ix ixVar, com.byazt.cy.ix ixVar2, int i, rt rtVar, x.ix ixVar3, com.byazt.tmb.ix ixVar4) {
        if (ixVar != null) {
            try {
                JSONArray optJSONArray = new JSONObject(ixVar.eb()).optJSONArray("ads");
                if (optJSONArray == null || optJSONArray.length() == 0) {
                    if (ixVar3 != null) {
                        ixVar3.st(-9, mi.st(-9), ixVar4);
                        return;
                    }
                    return;
                }
                int tp = jf.ix().tp();
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    JSONObject optJSONObject = optJSONArray.getJSONObject(i2).optJSONObject(ClickAreaSource.CREATIVE);
                    if (optJSONObject != null) {
                        JSONObject st2 = com.byazt.eb.re.st(new JSONObject(optJSONObject.optString("adm")), false, true);
                        if (st2 == null && ixVar3 != null) {
                            ixVar3.st(-9, mi.st(-9), ixVar4);
                        } else {
                            st st3 = st.st(st2, ixVar2, rtVar);
                            com.byazt.iv.re.st(st3.dm, i, tp);
                            if (ixVar3 != null) {
                                ixVar3.st(st3.dm, ixVar4);
                            }
                        }
                    } else if (ixVar3 != null) {
                        ixVar3.st(-9, mi.st(-9), ixVar4);
                    }
                }
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
                if (ixVar3 != null) {
                    ixVar3.st(-9, mi.st(-9), ixVar4);
                }
            }
        }
    }

    private com.byazt.ge.st st(com.byazt.rf.k kVar) {
        try {
            Object obj = kVar.l().get("load_time_model");
            if (obj instanceof com.byazt.ge.st) {
                com.byazt.ge.st stVar = (com.byazt.ge.st) obj;
                stVar.l(true);
                return stVar;
            }
        } catch (Throwable unused) {
        }
        return new com.byazt.ge.st();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0283 A[Catch: all -> 0x01c2, TryCatch #0 {all -> 0x01c2, blocks: (B:56:0x01be, B:57:0x01cd, B:58:0x01dc, B:60:0x01e2, B:62:0x01ea, B:63:0x0204, B:65:0x020a, B:68:0x0210, B:75:0x021e, B:77:0x0225, B:79:0x022d, B:81:0x0239, B:84:0x025b, B:89:0x0266, B:91:0x0283, B:92:0x029c, B:95:0x029f), top: B:55:0x01be }] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(com.byazt.rf.k r28, com.byazt.kf.ix r29, com.byazt.tmb.ix r30, com.byazt.hv.x.ix r31, com.byazt.cy.ix r32, com.byazt.tmb.rt r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 695
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hv.c.st(com.byazt.rf.k, com.byazt.kf.ix, com.byazt.tmb.ix, com.byazt.hv.x$ix, com.byazt.cy.ix, com.byazt.tmb.rt, int, int):void");
    }

    private void st(rt rtVar, zw zwVar, String str, com.byazt.ge.st stVar) {
        long j;
        long j2;
        if (jf.ix().uj() && stVar != null) {
            JSONObject jSONObject = new JSONObject();
            if (rtVar != null) {
                try {
                    if (rtVar.mi > 0) {
                        jSONObject.put("client_start_time", stVar.lg() - rtVar.mi);
                        j = stVar.ix() - rtVar.mi;
                    } else {
                        j = 0;
                    }
                    if (rtVar.dm > 0) {
                        jSONObject.put("real_user_duration", stVar.ix() - rtVar.dm);
                        jSONObject.put("switch_st1_time", rtVar.mi - rtVar.dm);
                    }
                    j2 = j;
                } catch (Exception unused) {
                    return;
                }
            } else {
                j2 = 0;
            }
            jSONObject.put("net_send_time", stVar.eb() - stVar.lg());
            jSONObject.put("net_rcv_time", stVar.k() - stVar.eb());
            jSONObject.put("net_callback_time", stVar.re() - stVar.k());
            jSONObject.put("network_time", stVar.re() - stVar.lg());
            jSONObject.put("sever_time", stVar.st());
            jSONObject.put("client_end_time", stVar.ix() - stVar.re());
            if (stVar.m() > 0) {
                jSONObject.put("req_body_length", stVar.m());
            }
            if (stVar.dm() > 0) {
                jSONObject.put("res_body_length", stVar.dm());
            }
            if (!TextUtils.isEmpty(stVar.v())) {
                jSONObject.put("x-pglcypher", stVar.v());
            }
            jSONObject.put("cypher_v", stVar.f());
            jSONObject.put("armor_s", stVar.q());
            long l2 = stVar.l();
            if (l2 > 0) {
                jSONObject.put("raw_req_length", l2);
            }
            int i = 1;
            jSONObject.put("sdk_parallel_load", 1);
            jSONObject.put("net_module", com.byazt.eb.l.st().re());
            if (!stVar.mi()) {
                i = 2;
            }
            jSONObject.put("has_base64", i);
            jSONObject.put("req_build_opt", com.byazt.eb.l.st().mi());
            jSONObject.put("is_boost", com.byazt.kb.st.k());
            jSONObject.put("opt_config", String.valueOf(jf.ix().we()));
            jSONObject.put("report_index", ix.getAndIncrement());
            if (stVar.e() > 0) {
                jSONObject.put("net_whqueue", stVar.ax() - stVar.t());
                jSONObject.put("net_wtqueue", stVar.ek() - stVar.ax());
                jSONObject.put("net_oconn", stVar.iy() - stVar.e());
                jSONObject.put("net_bconn", stVar.e() - stVar.ek());
            }
            try {
                JSONObject st2 = rtVar.ax.st(-1L);
                Iterator<String> keys = st2.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    if (!TextUtils.isEmpty(next)) {
                        jSONObject.put(next, st2.opt(next));
                    }
                }
            } catch (Exception unused2) {
            }
            com.byazt.zc.k.st(zwVar, str, "load_ad_time", j2, jSONObject);
        }
    }

    @Override // com.byazt.hv.x
    public void st(com.byazt.su.ix ixVar, List<com.byazt.uj.re> list) {
        JSONObject ix2;
        if (com.byazt.kl.lg.st() && (ix2 = ix(ixVar, list)) != null) {
            gu guVar = new gu(com.byazt.xn.eb.st().ix().re());
            guVar.st(uh.m("/api/ad/union/dislike_event/"));
            guVar.l(ix2, "dislike");
            guVar.st(new com.byazt.ng.st() { // from class: com.byazt.hv.c.25
                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar2) {
                }

                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, IOException iOException) {
                }
            });
        }
    }

    private String st(List<com.byazt.uj.re> list) {
        if (list.get(0).st().equals("0:00")) {
            return list.get(0).ix();
        }
        return null;
    }

    public static void st(x.ix ixVar, com.byazt.tmb.ix ixVar2) {
        ixVar2.st(-1);
        ixVar.st(-1, mi.st(-1), ixVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(x.eb ebVar) {
        ebVar.st(-1, mi.st(-1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(x.k kVar) {
        kVar.st(-1, mi.st(-1));
    }

    private JSONObject st(com.byazt.cy.ix ixVar, int i) {
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        try {
            st(jSONObject, c.y.hnadsa, dm.iy().c());
            jSONObject.put("protection_of_minors", dm.iy().zw());
            if (!com.byazt.eb.k.st().mi(i)) {
                com.byazt.hmk.ix.k(this.st, jSONObject);
            }
            String ix2 = ix(ixVar);
            String st2 = com.byazt.eb.k.st().st(ixVar.k(), "");
            if (!TextUtils.isEmpty(st2)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("name", "dynamic_slot_ab_extra");
                jSONObject2.putOpt("value", st2);
                if (TextUtils.isEmpty(ix2)) {
                    jSONArray = new JSONArray();
                } else {
                    jSONArray = new JSONArray(ix2);
                }
                jSONArray.put(jSONObject2);
                String jSONArray2 = jSONArray.toString();
                if (!TextUtils.equals(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, jSONArray2)) {
                    st(jSONObject, "data", jSONArray2);
                }
            } else if (!TextUtils.equals(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, ix2)) {
                st(jSONObject, "data", ix2);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static JSONArray st(JSONArray jSONArray, String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                jSONObject = new JSONObject();
                jSONObject.put("name", "can_use_sensor");
                jSONObject.put("value", str);
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
                return jSONArray;
            }
        } else {
            jSONObject = null;
        }
        if (jSONObject == null) {
            return jSONArray;
        }
        if (jSONArray != null && jSONArray.length() > 0) {
            jSONArray.put(jSONArray.length(), jSONObject);
            return jSONArray;
        }
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(0, jSONObject);
        return jSONArray2;
    }

    private static String st(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            JSONArray ix2 = ix(st((JSONArray) null, str2), str2);
            if (ix2 == null) {
                return null;
            }
            return ix2.toString();
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            boolean z = false;
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null && TextUtils.equals(optJSONObject.optString("name"), "is_shake_ads")) {
                    if (TextUtils.equals("0", str2)) {
                        optJSONObject.put("value", "0");
                        dm.iy().ix("0");
                    } else {
                        dm.iy().ix(optJSONObject.optString("value"));
                    }
                    z = true;
                }
            }
            if (!z) {
                jSONArray = ix(jSONArray, str2);
            }
            JSONArray st2 = st(jSONArray, str2);
            return st2 == null ? str : st2.toString();
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
            return str;
        }
    }

    private static JSONArray st(JSONArray jSONArray) throws JSONException {
        if (z.dm() && jSONArray != null && jSONArray.length() != 0) {
            JSONArray jSONArray2 = new JSONArray();
            int length = jSONArray.length();
            JSONObject jSONObject = null;
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                if (jSONObject2 != null) {
                    String optString = jSONObject2.optString("name", null);
                    if (!"device_id".equals(optString)) {
                        if ("game_adapter_did".equals(optString)) {
                            jSONObject = jSONObject2;
                        } else {
                            jSONArray2.put(jSONObject2);
                        }
                    }
                }
            }
            if (jSONObject != null) {
                jSONObject.put("name", "device_id");
                jSONArray2.put(jSONObject);
                return jSONArray2;
            }
        }
        return jSONArray;
    }

    private void st(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    private JSONObject st(com.byazt.cy.ix ixVar, int i, rt rtVar) {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", ixVar.k());
            jSONObject.put(MediationConstant.KEY_GM_PRIME_RIT, ixVar.q());
            jSONObject.put("show_seq", ixVar.f());
            jSONObject.put("adtype", i);
            jSONObject.put("themeStatus", dm.iy().ja());
            jSONObject.put("download_type", 0);
            jSONObject.put(a.U0, com.byazt.ox.l.eb().st(ixVar.k()));
            if (!TextUtils.isEmpty(ixVar.st()) || !TextUtils.isEmpty(ixVar.ix()) || !TextUtils.isEmpty(ixVar.l()) || com.byazt.br.l.st()) {
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(ixVar.st())) {
                    jSONObject2.put("ad_id", ixVar.st());
                }
                if (!TextUtils.isEmpty(ixVar.ix())) {
                    jSONObject2.put("creative_id", ixVar.ix());
                }
                if (ixVar.l() != null) {
                    jSONObject2.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, ixVar.l());
                }
                com.byazt.br.l.st(jSONObject2, ixVar.k());
                jSONObject.put("preview_ads", jSONObject2);
            }
            if (com.byazt.br.l.st() && dm.iy().d()) {
                com.byazt.br.l.ix(jSONObject, ixVar.k());
            }
            dm.k vz = dm.iy().vz();
            if (vz != null && uh.m().equals("com.pangolin_demo.toutiao")) {
                vz.st(jSONObject);
            }
            int i2 = 1;
            if (i == 3 || i == 4) {
                if (rtVar != null) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("publisher_timeout_control", rtVar.lg);
                    jSONObject3.put("time_out_control", rtVar.m);
                    jSONObject3.put("time_out", rtVar.v);
                    jSONObject.put("tmax", jSONObject3);
                }
                jSONObject.put("splash_button_type", 1);
            }
            if (rtVar != null) {
                jSONObject.put("render_method", rtVar.re);
                int i3 = rtVar.re;
                if (i3 == 1) {
                    if (k(ixVar)) {
                        st(i, jSONObject);
                    } else {
                        st(jSONObject, "accepted_size", ixVar.re(), ixVar.mi());
                    }
                } else if (i3 == 2) {
                    if (ixVar.dm() > 0.0f && ixVar.lg() > 0.0f) {
                        st(jSONObject, "accepted_size", tp.l(this.st, ixVar.dm()), tp.l(this.st, ixVar.lg()));
                    }
                    if (k(ixVar)) {
                        st(i, jSONObject);
                    } else {
                        st(jSONObject, "accepted_size", ixVar.re(), ixVar.mi());
                    }
                }
            } else {
                jSONObject.put("render_method", 1);
                st(jSONObject, "accepted_size", ixVar.re(), ixVar.mi());
            }
            jSONObject.put("ptpl_ids", com.byazt.eb.ix.st().st(ixVar.k(), i));
            jSONObject.put("ptpl_ids_v3", com.byazt.eb.ix.st().ix(ixVar.k(), i));
            jSONObject.put("pos", uh.eb(i));
            jSONObject.put("is_support_dpl", ixVar.m());
            jSONObject.put("if_support_render_control", ixVar.v() ? 1 : 0);
            jSONObject.put("support_icon_style", (z.k < 5900 || !ixVar.dw()) ? 0 : 1);
            if (i == 3 || i == 4) {
                jSONObject.put("splash_load_type", jf.ix().dm(uh.ix(ixVar)));
            }
            if (i == 1 || i == 2) {
                jSONObject.put("is_origin_ad", true);
            }
            if (rtVar != null && (obj = rtVar.sl) != null) {
                jSONObject.put("session_params", obj);
            }
            int sl = ixVar.sl();
            if (i == 7) {
                if (com.byazt.tmb.y.st()) {
                    jSONObject.put("insert_ad_control", 1);
                    jSONObject.put("insert_ad_req_num", com.byazt.tmb.y.eb());
                }
                if (com.byazt.tmb.y.l()) {
                    jSONObject.put("refresh_ad_control", 1);
                    jSONObject.put("refresh_ad_req_num", com.byazt.tmb.y.mi());
                }
                if (com.byazt.tmb.y.k()) {
                    jSONObject.put("force_refresh_ad_control", 1);
                    jSONObject.put("refresh_ad_req_num", com.byazt.tmb.y.mi());
                }
                sl = 1;
            }
            if (i == 8) {
                boolean ek = jf.ix().ek(ixVar.k());
                boolean st2 = com.byazt.lw.k.st(ixVar.k());
                if (!ek) {
                    jSONObject.put("refresh_control", 0);
                } else if (st2) {
                    jSONObject.put("refresh_control", 0);
                    com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.hv.c.2
                        @Override // com.byazt.lvb.st
                        public com.byazt.ir.st st() throws Exception {
                            JSONObject jSONObject4 = new JSONObject();
                            try {
                                jSONObject4.put(ba.D, "");
                            } catch (JSONException e) {
                                com.byazt.hd.ax.st(e);
                            }
                            return com.byazt.ir.ix.ix().st("refresh_max").ix(jSONObject4.toString());
                        }
                    }, "refresh_max");
                } else {
                    jSONObject.put("refresh_control", 1);
                    jSONObject.put("refresh_ad_req_num", jf.ix().ce());
                }
                if (com.byazt.tmb.y.ix()) {
                    jSONObject.put("insert_ad_control", 1);
                    jSONObject.put("insert_ad_req_num", com.byazt.tmb.y.re());
                }
            } else {
                i2 = sl;
            }
            if (rtVar != null && rtVar.eb != null) {
                i2 = ixVar.sl();
            }
            jSONObject.put(a.O, i2);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void st(int i, JSONObject jSONObject) {
        if (ix(i)) {
            st(jSONObject, "accepted_size", tp.k(this.st), tp.eb(this.st));
        } else {
            st(jSONObject, "accepted_size", 640, 320);
        }
    }

    private void st(JSONObject jSONObject, String str, int i, int i2) {
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            if (i > 0 && i2 > 0) {
                jSONObject2.put("width", i);
                jSONObject2.put("height", i2);
            } else {
                jSONObject2.put("width", 640);
                jSONObject2.put("height", 320);
            }
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    private void st(JSONObject jSONObject, String str, float f, float f2) {
        if (f <= 0.0f || f2 < 0.0f) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", (int) f);
            jSONObject2.put("height", (int) f2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    @Override // com.byazt.hv.x
    public void st(JSONObject jSONObject, final x.eb ebVar) {
        if (!com.byazt.kl.lg.st()) {
            if (ebVar != null) {
                ebVar.st(1000, "广告请求开关已关闭,请联系穿山甲管理员");
            }
        } else {
            if (jSONObject == null || ebVar == null) {
                return;
            }
            gu guVar = new gu(com.byazt.xn.eb.st().ix().re());
            guVar.st(uh.m("/api/ad/union/sdk/reward_video/reward/"));
            guVar.l(jSONObject, "verify");
            guVar.st(new com.byazt.ng.st() { // from class: com.byazt.hv.c.3
                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                    if (ixVar != null) {
                        if (!ixVar.lg()) {
                            String st2 = mi.st(-2);
                            int ix2 = ixVar.ix();
                            if (!ixVar.lg() && !TextUtils.isEmpty(ixVar.l())) {
                                st2 = ixVar.l();
                            }
                            ebVar.st(ix2, st2);
                            return;
                        }
                        try {
                            Object obj = com.byazt.eb.re.st(ixVar, "verify", false).second;
                            k st3 = k.st(obj != null ? (JSONObject) obj : new JSONObject(ixVar.eb()));
                            int i = st3.st;
                            if (i != 20000) {
                                ebVar.st(i, mi.st(i));
                                return;
                            } else if (st3.l == null) {
                                c.this.st(ebVar);
                                return;
                            } else {
                                ebVar.st(st3);
                                return;
                            }
                        } catch (Exception e) {
                            com.byazt.hd.ax.st(e);
                        }
                    }
                    c.this.st(ebVar);
                }

                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, IOException iOException) {
                    ebVar.st(-2, iOException.getMessage());
                }
            });
        }
    }

    @Override // com.byazt.hv.x
    public void st(JSONObject jSONObject, final x.k kVar) {
        if (!com.byazt.kl.lg.st()) {
            if (kVar != null) {
                kVar.st(1000, "广告请求开关已关闭,请联系穿山甲管理员");
            }
        } else {
            if (jSONObject == null || kVar == null) {
                return;
            }
            JSONObject st2 = com.byazt.hd.st.st(jSONObject);
            com.byazt.rf.eb ix2 = com.byazt.xn.eb.st().ix().ix();
            ix2.st(uh.m("/api/ad/union/sdk/reward_video/live_room/reward"));
            ix2.l(st2.toString());
            ix2.st(new com.byazt.ng.st() { // from class: com.byazt.hv.c.4
                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar2, com.byazt.kf.ix ixVar) {
                    if (ixVar != null) {
                        if (!ixVar.lg() || TextUtils.isEmpty(ixVar.eb())) {
                            String st3 = mi.st(-2);
                            int ix3 = ixVar.ix();
                            if (!ixVar.lg() && !TextUtils.isEmpty(ixVar.l())) {
                                st3 = ixVar.l();
                            }
                            kVar.st(ix3, st3);
                            return;
                        }
                        try {
                            JSONObject jSONObject2 = new JSONObject(ixVar.eb());
                            String l2 = jSONObject2.optInt("cypher", -1) == 3 ? com.byazt.hd.st.l(jSONObject2.optString("message")) : null;
                            if (!TextUtils.isEmpty(l2)) {
                                try {
                                    jSONObject2 = new JSONObject(l2);
                                } catch (Throwable unused) {
                                }
                            }
                            l st4 = l.st(jSONObject2);
                            int i = st4.st;
                            if (i != 20000) {
                                kVar.st(i, mi.st(i));
                                return;
                            } else if (st4.l == null) {
                                c.this.st(kVar);
                                return;
                            } else {
                                kVar.st(st4);
                                return;
                            }
                        } catch (JSONException e) {
                            com.byazt.hd.ax.st(e);
                        }
                    }
                    c.this.st(kVar);
                }

                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar2, IOException iOException) {
                    kVar.st(-2, iOException.getMessage());
                }
            });
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(23:0|1|(1:3)|4|(1:6)|7|(1:50)|11|(1:15)|16|(1:18)(1:(12:48|20|21|22|23|24|25|26|(4:28|(1:30)|31|(3:33|34|(2:36|37)(2:39|40)))|41|34|(0)(0))(1:49))|19|20|21|22|23|24|25|26|(0)|41|34|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x009c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009d, code lost:
    
        com.byazt.hd.ax.st(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e7  */
    @Override // com.byazt.hv.x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String st(com.byazt.cy.ix r18, boolean r19, int r20) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.hv.c.st(com.byazt.cy.ix, boolean, int):java.lang.String");
    }

    private void st(final com.byazt.cy.ix ixVar, String str) {
        String uuid = UUID.randomUUID().toString();
        com.byazt.yl.st stVar = (com.byazt.yl.st) com.byazt.wg.k.st(0);
        stVar.l(uuid);
        stVar.st(uuid, new com.byazt.fe.st());
        stVar.st(str, uuid);
        stVar.st(uuid, new l.st() { // from class: com.byazt.hv.c.5
            @Override // com.byazt.wg.l.st
            public void st(com.byazt.wg.st stVar2) {
                if (stVar2 instanceof com.byazt.lq.st) {
                    ((com.byazt.lq.st) stVar2).st = ixVar;
                }
            }
        });
        stVar.st(uuid, com.byazt.sh.st.START);
    }

    private boolean st(com.byazt.cy.ix ixVar, rt rtVar, int i) {
        boolean st2 = jf.ix().st(ixVar.k());
        if (st2) {
            eb(ixVar, rtVar, i, new x.ix() { // from class: com.byazt.hv.c.6
                @Override // com.byazt.hv.x.ix
                public void st(int i2, String str, com.byazt.tmb.ix ixVar2) {
                    com.byazt.vl.ax.st().st(i2);
                }

                @Override // com.byazt.hv.x.ix
                public void st(com.byazt.tmb.st stVar, com.byazt.tmb.ix ixVar2) {
                    com.byazt.vl.ax.st().st(0);
                }
            });
        }
        return st2;
    }

    private void st(boolean z, JSONObject jSONObject, String str) throws Exception {
        String st2 = com.byazt.aq.st.st().st(z, str);
        String str2 = "0";
        String str3 = null;
        if (st2 != null && !TextUtils.isEmpty(st2)) {
            if (TextUtils.equals(st2, "0")) {
                str3 = "0";
            } else if (TextUtils.equals(st2, "1")) {
                str3 = "1";
            } else {
                JSONObject jSONObject2 = new JSONObject(st2);
                jSONObject.putOpt("cache_info", jSONObject2);
                str2 = jSONObject2.optString("req_id");
            }
        }
        com.byazt.vl.ax.st().st(str, str2, str3, false);
    }

    @Override // com.byazt.hv.x
    public String st(com.byazt.cy.ix ixVar) {
        return st(ixVar, false, -1);
    }

    @Override // com.byazt.hv.x
    public void st(String str, String str2, final x.st stVar) {
        if (!com.byazt.kl.lg.st()) {
            if (stVar != null) {
                stVar.st(false, -1L, 0L);
                return;
            }
            return;
        }
        if (str == null || str2 == null || stVar == null) {
            return;
        }
        JSONObject st2 = com.byazt.ak.l.st(str, str2);
        gu guVar = new gu(com.byazt.xn.eb.st().ix().re());
        String m = uh.m("/api/ad/union/sdk/material/check/");
        try {
            if (TextUtils.isEmpty(new URL(m).getQuery())) {
                m = m + "?abort_aes=1";
            } else {
                m = m + "&abort_aes=1";
            }
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
        guVar.st(m);
        guVar.l(st2, "check_ad");
        guVar.st(new com.byazt.ng.st() { // from class: com.byazt.hv.c.7
            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                if (ixVar != null) {
                    if (!ixVar.lg()) {
                        stVar.st(false, ixVar.ix() != 0 ? ixVar.ix() : -1L, ixVar.m());
                        return;
                    }
                    boolean z = false;
                    if (ixVar.eb() != null) {
                        try {
                            ix st3 = ix.st(new JSONObject(ixVar.eb()));
                            r0 = st3.st;
                            z = st3.ix;
                        } catch (JSONException e2) {
                            com.byazt.hd.ax.st(e2);
                        }
                    }
                    stVar.st(z, r0, ixVar.m());
                }
            }

            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, IOException iOException) {
                stVar.st(false, 0L, 0L);
            }
        });
    }

    @Override // com.byazt.hv.x
    public void st(JSONObject jSONObject, final com.byazt.ak.ix ixVar) {
        if (ixVar == null) {
            return;
        }
        final long currentTimeMillis = System.currentTimeMillis();
        gu guVar = new gu(com.byazt.xn.eb.st().ix().re());
        String m = uh.m("/api/ad/union/sdk/material/cali/");
        try {
            if (TextUtils.isEmpty(new URL(m).getQuery())) {
                m = m + "?abort_aes=1";
            } else {
                m = m + "&abort_aes=1";
            }
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
        }
        guVar.st(m);
        guVar.l(jSONObject, "checkAndCorrectAd");
        guVar.st(new com.byazt.ng.st() { // from class: com.byazt.hv.c.8
            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar2) {
                long j;
                if (ixVar2 != null) {
                    long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                    if (ixVar2.lg()) {
                        try {
                            Object obj = com.byazt.eb.re.st(ixVar2, "checkAndCorrectAd", false).second;
                            com.byazt.ak.k kVar2 = null;
                            JSONObject jSONObject2 = obj != null ? (JSONObject) obj : null;
                            if (jSONObject2 != null) {
                                try {
                                    kVar2 = com.byazt.ak.k.st(jSONObject2);
                                    j = kVar2 != null ? kVar2.st : -1L;
                                } catch (Exception e2) {
                                    com.byazt.hd.ax.st(e2);
                                }
                                ixVar.st(kVar2, j, currentTimeMillis2);
                                return;
                            }
                            j = -1;
                            ixVar.st(kVar2, j, currentTimeMillis2);
                            return;
                        } catch (Exception unused) {
                        }
                    }
                    ixVar.st(null, ixVar2.ix() != 0 ? ixVar2.ix() : -1L, currentTimeMillis2);
                }
            }

            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, IOException iOException) {
                ixVar.st(null, -1L, 0L);
            }
        });
    }

    @Override // com.byazt.hv.x
    public com.byazt.oq.st st(int i) {
        String dv;
        com.byazt.oq.st stVar = null;
        if (!com.byazt.kl.lg.st()) {
            return null;
        }
        if (i == 2) {
            dv = jf.ix().od();
        } else {
            dv = jf.ix().dv();
        }
        if (TextUtils.isEmpty(dv)) {
            return null;
        }
        com.byazt.rf.l l2 = com.byazt.xn.eb.st().ix().l();
        l2.st(yq.ix(dv));
        com.byazt.kf.ix st2 = l2.st();
        if (st2 != null) {
            try {
                if (st2.lg()) {
                    if (i == 2) {
                        stVar = com.byazt.rk.ix.eb(st2.eb());
                    } else {
                        stVar = com.byazt.oq.st.k(st2.eb());
                    }
                }
            } catch (Exception unused) {
            }
        }
        return stVar;
    }

    @Override // com.byazt.hv.x
    public com.byazt.tmb.k st(final zw zwVar, String str) {
        String str2;
        String str3;
        if (zwVar != null) {
            str2 = zwVar.za();
            str3 = uh.gi(zwVar);
        } else {
            str2 = null;
            str3 = null;
        }
        com.byazt.rf.l l2 = com.byazt.xn.eb.st().ix().l();
        l2.st(HttpConstant.HTTPS + jf.ix().qk() + "/customer/api/app/pkg_info");
        l2.st("convert_id", str2);
        l2.st("package_name", str3);
        l2.st("download_url", com.byazt.nf.dm.ix(str));
        String str4 = str2 + BundleUtil.UNDERLINE_TAG + str3 + BundleUtil.UNDERLINE_TAG + str;
        com.byazt.tmb.k st2 = com.byazt.ln.st.st(str4);
        if (st2 != null) {
            return st2;
        }
        final com.byazt.kf.ix[] ixVarArr = {null};
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        l2.st(new com.byazt.ng.st() { // from class: com.byazt.hv.c.9
            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                ixVarArr[0] = ixVar;
                countDownLatch.countDown();
            }

            @Override // com.byazt.ng.st
            public void st(final com.byazt.rf.k kVar, final IOException iOException) {
                countDownLatch.countDown();
                com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.hv.c.9.1
                    @Override // com.byazt.lvb.st
                    public com.byazt.ir.st st() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        com.byazt.rf.k kVar2 = kVar;
                        if (kVar2 != null) {
                            jSONObject.putOpt("net_extra", kVar2.k());
                        }
                        IOException iOException2 = iOException;
                        if (iOException2 != null) {
                            jSONObject.putOpt("io_error", iOException2.getMessage());
                        }
                        com.byazt.ir.ix<com.byazt.ir.ix> ix2 = com.byazt.ir.ix.ix();
                        zw zwVar2 = zwVar;
                        return ix2.dm(zwVar2 != null ? zwVar2.oe() : "").st("pkg_info_failed").ix(jSONObject.toString());
                    }
                }, "pkg_info_failed");
            }
        });
        try {
            countDownLatch.await(2L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            com.byazt.hd.ax.st(e);
        }
        try {
            com.byazt.kf.ix ixVar = ixVarArr[0];
            if (ixVar != null && ixVar.lg() && !TextUtils.isEmpty(ixVarArr[0].eb()) && new JSONObject(ixVarArr[0].eb()).optInt("code", -1) == 0) {
                com.byazt.tmb.k kVar = new com.byazt.tmb.k(new JSONObject(ixVarArr[0].eb()));
                com.byazt.ln.st.st(str4, kVar);
                return kVar;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Override // com.byazt.hv.x
    public void st(final id idVar, final String str, final String str2, final x.l lVar, final int i, final long j) {
        if (lVar == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            com.byazt.id.mi.ix(new com.byazt.id.lg("get_wlink") { // from class: com.byazt.hv.c.10
                @Override // java.lang.Runnable
                public void run() {
                    c.this.ix(idVar, str, str2, lVar, i, j);
                }
            });
        } else {
            ix(idVar, str, str2, lVar, i, j);
        }
    }

    private JSONObject st(id idVar, String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("adv_id", idVar.l());
            jSONObject.put("site_id", idVar.k());
            jSONObject.put("page_url", str);
            jSONObject.put("log_extra", str2);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    @Override // com.byazt.hv.x
    public void st(String str) {
        k(str);
    }

    @Override // com.byazt.hv.x
    public void st(final JSONObject jSONObject, final x.l<com.byazt.kf.ix> lVar) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            com.byazt.id.mi.st().execute(new Runnable() { // from class: com.byazt.hv.c.14
                @Override // java.lang.Runnable
                public void run() {
                    c.this.ix(jSONObject, (x.l<com.byazt.kf.ix>) lVar);
                }
            });
        } else {
            ix(jSONObject, lVar);
        }
    }

    @Override // com.byazt.hv.x
    public void st(final Function<SparseArray<Object>, Object> function) {
        com.byazt.rf.eb ix2 = com.byazt.xn.eb.st().ix().ix();
        ix2.st(HttpConstant.HTTPS + dm.iy().o() + "/ad_union_qa/sdk/query_config_list");
        ix2.ix("x-pglcypher", "4");
        ix2.ix("x-ad-sdk-version", z.eb);
        ix2.ix("x-plugin-version", "7.4.2.1");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_id", dm.iy().i());
            jSONObject.put("os", "android");
            jSONObject.put("ad_sdk_version", z.eb);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.4.2.1");
        } catch (Throwable unused) {
        }
        byte[] st2 = com.byazt.iv.ax.st(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
        final com.byazt.ze.st ix3 = com.byazt.iv.dw.ix();
        if (ix3 == null) {
            st(function, -4, "armor service init fail");
        } else {
            ix2.st(Mimetypes.MIMETYPE_OCTET_STREAM, ix3.encrypt(st2));
            ix2.st(new com.byazt.ng.st() { // from class: com.byazt.hv.c.15
                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                    Function function2 = function;
                    if (function2 == null || ixVar == null) {
                        c.this.st((Function<SparseArray<Object>, Object>) function2, -1, "response is null");
                        return;
                    }
                    String ix4 = com.byazt.iv.ax.ix((TextUtils.equals(ixVar.k().get(com.alipay.sdk.packet.e.d), Mimetypes.MIMETYPE_OCTET_STREAM) || TextUtils.equals(ixVar.k().get("x-pglcypher"), "4")) ? ix3.decrypt(ixVar.v()) : ixVar.eb().getBytes());
                    if (TextUtils.isEmpty(ix4)) {
                        c.this.st((Function<SparseArray<Object>, Object>) function, -3, "response unGzipStr is null");
                        return;
                    }
                    try {
                        JSONObject jSONObject2 = new JSONObject(ix4);
                        int optInt = jSONObject2.optInt("code", -1);
                        String optString = jSONObject2.optString("message");
                        if (optInt != 0) {
                            c.this.st((Function<SparseArray<Object>, Object>) function, optInt, optString);
                            return;
                        }
                        String optString2 = jSONObject2.optString("data");
                        if (TextUtils.isEmpty(optString2)) {
                            c.this.st((Function<SparseArray<Object>, Object>) function, optInt, "response data is empty");
                        } else {
                            c.this.st((Function<SparseArray<Object>, Object>) function, optString2);
                        }
                    } catch (JSONException unused2) {
                        c.this.st((Function<SparseArray<Object>, Object>) function, -1, "response create json error");
                    }
                }

                @Override // com.byazt.ng.st
                public void st(com.byazt.rf.k kVar, IOException iOException) {
                    c.this.st((Function<SparseArray<Object>, Object>) function, -2, "response onFailure");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Function<SparseArray<Object>, Object> function, String str) {
        if (function != null) {
            function.apply(com.byazt.kz.k.st().st(10000).st(Void.class).st(0, str).ix());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(Function<SparseArray<Object>, Object> function, int i, String str) {
        if (function != null) {
            function.apply(com.byazt.kz.k.st().st(10001).st(Void.class).st(0, Integer.valueOf(i)).st(1, str).ix());
        }
    }

    @Override // com.byazt.hv.x
    public void st(final Map<String, Object> map, final Function<SparseArray<Object>, Object> function) {
        if (map == null || map.size() == 0) {
            return;
        }
        com.byazt.rf.eb ix2 = com.byazt.xn.eb.st().ix().ix();
        ix2.st(HttpConstant.HTTPS + dm.iy().o() + "/ad_union_qa/sdk/get_ad_config");
        ix2.ix("x-pglcypher", "4");
        ix2.ix("x-ad-sdk-version", z.eb);
        ix2.ix("x-plugin-version", "7.4.2.1");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_id", dm.iy().i());
            jSONObject.put("os", "android");
            jSONObject.put("ad_sdk_version", z.eb);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.4.2.1");
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            byte[] st2 = com.byazt.iv.ax.st(jSONObject.toString().getBytes(StandardCharsets.UTF_8));
            final com.byazt.ze.st ix3 = com.byazt.iv.dw.ix();
            if (ix3 == null) {
                st(function, -4, "armor service init fail");
            } else {
                ix2.st(Mimetypes.MIMETYPE_OCTET_STREAM, ix3.encrypt(st2));
                ix2.st(new com.byazt.ng.st() { // from class: com.byazt.hv.c.16
                    @Override // com.byazt.ng.st
                    public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar) {
                        String ix4;
                        int i = -1;
                        if (ixVar == null) {
                            c.this.st((Function<SparseArray<Object>, Object>) function, -1, "response is null");
                            return;
                        }
                        String str = ixVar.k().get(com.alipay.sdk.packet.e.d);
                        String str2 = ixVar.k().get("x-pglcypher");
                        String str3 = "";
                        if (TextUtils.equals(str, Mimetypes.MIMETYPE_OCTET_STREAM) || TextUtils.equals(str2, "4")) {
                            ix4 = com.byazt.iv.ax.ix(ix3.decrypt(ixVar.v()));
                            if (TextUtils.isEmpty(ix4)) {
                                str3 = "data is null";
                            } else {
                                PluginValueSet ix5 = com.byazt.kz.l.ix(function);
                                if (!TextUtils.isEmpty(ix4) && function != null && ix5 != null && TextUtils.equals((CharSequence) ix5.objectValue(0, String.class), "GetAdConfigImpl")) {
                                    dm.iy().st(new dm.k(map, ix4));
                                }
                                i = 0;
                            }
                        } else {
                            try {
                                JSONObject jSONObject2 = new JSONObject(ixVar.eb());
                                i = jSONObject2.optInt("code");
                                String optString = jSONObject2.optString("message");
                                try {
                                    str3 = jSONObject2.optString("data");
                                    PluginValueSet ix6 = com.byazt.kz.l.ix(function);
                                    if (!TextUtils.isEmpty(str3) && function != null && ix6 != null && TextUtils.equals((CharSequence) ix6.objectValue(0, String.class), "GetAdConfigImpl")) {
                                        dm.iy().st(new dm.k(map, str3));
                                    }
                                } catch (JSONException unused) {
                                }
                                String str4 = str3;
                                str3 = optString;
                                ix4 = str4;
                            } catch (JSONException unused2) {
                                ix4 = "";
                            }
                        }
                        if (i == 0) {
                            c.this.st((Function<SparseArray<Object>, Object>) function, ix4);
                        } else {
                            c.this.st((Function<SparseArray<Object>, Object>) function, i, str3);
                        }
                    }

                    @Override // com.byazt.ng.st
                    public void st(com.byazt.rf.k kVar, IOException iOException) {
                        c.this.st((Function<SparseArray<Object>, Object>) function, -2, "response onFailure");
                    }
                });
            }
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
