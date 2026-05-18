package com.byazt.lsm;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.packet.e;
import com.byazt.cm.ix;
import com.byazt.fcy.l;
import com.byazt.hd.ax;
import com.byazt.np.dm;
import com.byazt.np.m;
import com.byazt.np.mi;
import com.byazt.nt.PluginConstants;
import com.byazt.rf.eb;
import com.byazt.sa.k;
import com.byazt.ys.p;
import com.byazt.ys.qj;
import com.byazt.ys.re;
import com.byazt.ys.t;
import com.byazt.ys.x;
import com.byazt.ys.y;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.cdo.oaps.ad.OapsKey;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.framework.common.BundleUtil;
import com.obs.services.internal.utils.Mimetypes;
import com.tencent.open.SocialConstants;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@com.byazt.od.st(st = {0, 1, 1936, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public static volatile st st;

    /* renamed from: com.byazt.lsm.st$st, reason: collision with other inner class name */
    public interface InterfaceC0210st {
        void st(mi miVar);

        void st(com.byazt.rc.st stVar);
    }

    private JSONObject ix() {
        if (TextUtils.isEmpty(ix.ix().ax())) {
            return null;
        }
        try {
            return new JSONObject(ix.ix().ax());
        } catch (Exception e) {
            ax.st(e);
            return null;
        }
    }

    private void l(JSONObject jSONObject) {
        if (re.st(ix.getContext()) != null) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("latitude", r0.st);
                jSONObject2.put("longitude", r0.ix);
                jSONObject.put(a.H0, jSONObject2);
            } catch (Exception unused) {
            }
        }
    }

    public static int st(int i) {
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return (i == 3 || i == 4 || i == 7 || i == 8) ? 5 : 3;
        }
        return 4;
    }

    private JSONObject ix(com.byazt.wf.ix ixVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            int f = ixVar.f();
            jSONObject.put("id", ixVar.q());
            jSONObject.put("adtype", f);
            jSONObject.put("pos", st(f));
            st(jSONObject, "accepted_size", ixVar.jf(), ixVar.i());
            jSONObject.put("is_support_dpl", ixVar.x());
            int p = ixVar.p();
            int i = 1;
            if (p <= 0) {
                p = 1;
            }
            if (p > 3) {
                p = 3;
            }
            if (f != 7 && f != 8) {
                i = p;
            }
            jSONObject.put(a.O, i);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private String st(Map<String, com.byazt.ag.st> map, Context context, com.byazt.wf.ix ixVar, m mVar, Map<String, Object> map2) {
        if (ixVar != null && mVar != null) {
            if (TextUtils.equals("baidu", mVar.ek())) {
                com.byazt.rq.ix st2 = com.byazt.rq.ix.st(mVar, (com.byazt.xa.st) null);
                com.byazt.ag.st st3 = l.st(st2, ixVar, (com.byazt.ag.ix) null);
                if (st3 == null) {
                    return "";
                }
                try {
                    map.put(String.format("%1$s_%2$s_%3$s", ixVar.st(), ixVar.q(), mVar.f()), st3);
                    return st3.st(context, st2, ixVar);
                } catch (Throwable unused) {
                    return "";
                }
            }
            return com.byazt.de.st.st(map2, mVar.ek());
        }
        com.byazt.orw.ix.ix("serverBiddingRequest", "adSlot is null or waterFallConfig is null can not get server bidding token");
        return "";
    }

    private JSONObject l() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", com.byazt.cm.st.v().sl());
            jSONObject.put("name", com.byazt.cm.st.v().f());
            ix(jSONObject);
            l(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static st st() {
        if (st == null) {
            synchronized (st.class) {
                try {
                    if (st == null) {
                        st = new st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    private void ix(JSONObject jSONObject) {
        try {
            jSONObject.put("package_name", y.st());
            jSONObject.put("version_code", y.ix());
            jSONObject.put("version", y.l());
        } catch (Exception unused) {
        }
    }

    private String ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            com.byazt.bx.st st2 = com.byazt.de.st.st(str);
            if (st2 != null) {
                return st2.l();
            }
            k st3 = com.byazt.de.ix.st().st(str);
            if (st3 == null) {
                return null;
            }
            return st3.ix();
        } catch (Throwable th) {
            ax.st(th);
            com.byazt.orw.ix.k("TTMediationSDK_SDK_Init", "GDT SDK 初始化失败。。 e=" + th.toString());
            return null;
        }
    }

    public void st(Map<String, com.byazt.ag.st> map, Context context, com.byazt.wf.ix ixVar, List<m> list, List<com.byazt.esl.l> list2, com.byazt.np.ix ixVar2, int i, boolean z, final InterfaceC0210st interfaceC0210st) {
        final JSONObject jSONObject = new JSONObject();
        final long currentTimeMillis = System.currentTimeMillis();
        eb ix = com.byazt.fvo.ix.st().ix().ix();
        ix.st(com.byazt.cm.l.l());
        String dm = com.byazt.cm.st.v().dm();
        if (!TextUtils.isEmpty(dm)) {
            ix.ix("X-Tt-Env", dm);
            ix.ix("x-use-ppe", "1");
        }
        ix.ix("User-Agent", com.byazt.esl.ix.st);
        final boolean z2 = !ix.ix().eb();
        if (z2) {
            ix.ix("x-pglcypher", "4");
            ix.st(Mimetypes.MIMETYPE_OCTET_STREAM, y.ix(st(map, context, ixVar, list, list2, ixVar2, i, z, jSONObject, false)));
            if (ix.eb() != null && ix.eb().eb != null) {
                y.st(com.byazt.cm.l.l(), ix.eb().eb, true);
            }
        } else {
            ix.l(st(map, context, ixVar, list, list2, ixVar2, i, z, jSONObject, true));
            if (ix.eb() != null && ix.eb().k != null) {
                y.st(com.byazt.cm.l.l(), ix.eb().k, true);
            }
        }
        ix.st(new com.byazt.ng.st() { // from class: com.byazt.lsm.st.1
            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, com.byazt.kf.ix ixVar3) {
                JSONObject jSONObject2;
                JSONObject jSONObject3;
                if (ixVar3 == null) {
                    com.byazt.orw.ix.k("ServerBiddingHelper", "Server Bidding Request onResponse...response is null");
                    st.this.st(-1, "response is null", interfaceC0210st, z2);
                    return;
                }
                int ix2 = ixVar3.ix();
                if (y.st(ixVar3)) {
                    y.st(com.byazt.cm.l.l(), ixVar3.v(), false);
                    String st2 = y.st(ixVar3.v());
                    if (TextUtils.isEmpty(st2)) {
                        com.byazt.orw.ix.k("ServerBiddingHelper", "Server Bidding Request onResponse...response v4 is empty");
                        st.this.st(ix2, "response is empty", interfaceC0210st, z2);
                        return;
                    }
                    try {
                        st.this.st(new JSONObject(st2), jSONObject, interfaceC0210st, z2, currentTimeMillis);
                        return;
                    } catch (Throwable th) {
                        st.this.st(81014, th.getMessage(), interfaceC0210st, z2);
                        return;
                    }
                }
                if (TextUtils.isEmpty(ixVar3.eb())) {
                    com.byazt.orw.ix.k("ServerBiddingHelper", "Server Bidding Request onResponse...response is empty");
                    st.this.st(ix2, "response is empty", interfaceC0210st, z2);
                    return;
                }
                try {
                    y.st(com.byazt.cm.l.l(), ixVar3.eb(), false);
                    JSONObject jSONObject4 = new JSONObject(ixVar3.eb());
                    int optInt = jSONObject4.optInt("cypher", -1);
                    String optString = jSONObject4.optString("message");
                    if (optInt < 0 || TextUtils.isEmpty(optString)) {
                        int optInt2 = jSONObject4.optInt("status_code", -2);
                        int optInt3 = jSONObject4.optInt("reason", -2);
                        String optString2 = jSONObject4.optString(SocialConstants.PARAM_APP_DESC);
                        com.byazt.orw.ix.k("ServerBiddingHelper", "Server Bidding onResponse error ");
                        st.this.st(optInt2, "reason is " + optInt3 + "，desc is " + optString2, interfaceC0210st, z2);
                        return;
                    }
                    if (optInt == 2) {
                        String st3 = y.st(optString);
                        if (!TextUtils.isEmpty(st3)) {
                            try {
                                jSONObject3 = new JSONObject(st3);
                            } catch (Throwable th2) {
                                com.byazt.orw.ix.st("ServerBiddingHelper", ">>>>> server bidding data error: " + th2.toString());
                            }
                            jSONObject2 = jSONObject3;
                        }
                        jSONObject3 = null;
                        jSONObject2 = jSONObject3;
                    } else {
                        if (optInt == 1) {
                            String ix3 = com.byazt.ys.st.ix(optString, com.byazt.ys.ix.st());
                            if (!TextUtils.isEmpty(ix3)) {
                                try {
                                    jSONObject3 = new JSONObject(ix3);
                                } catch (Throwable th3) {
                                    com.byazt.orw.ix.st("ServerBiddingHelper", "server bidding data error: ", th3);
                                }
                                jSONObject2 = jSONObject3;
                            }
                        } else if (optInt == 0) {
                            jSONObject2 = new JSONObject(optString);
                        }
                        jSONObject3 = null;
                        jSONObject2 = jSONObject3;
                    }
                    st.this.st(jSONObject2, jSONObject, interfaceC0210st, z2, currentTimeMillis);
                } catch (Throwable th4) {
                    st.this.st(81006, th4.getMessage(), interfaceC0210st, z2);
                }
            }

            @Override // com.byazt.ng.st
            public void st(com.byazt.rf.k kVar, IOException iOException) {
                int i2 = iOException instanceof SocketTimeoutException ? 44405 : 44404;
                com.byazt.orw.ix.k("ServerBiddingHelper", "Server Bidding Request onError...errorCode=".concat(String.valueOf(i2)));
                st.this.st(i2, "request fail " + iOException.getMessage(), interfaceC0210st, z2);
            }
        });
    }

    private void st(boolean z, long j) {
        qj.st(z ? "v4Enc_exchange" : "v2Enc_exchange", true, j, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, String str, InterfaceC0210st interfaceC0210st, boolean z) {
        qj.st(z ? "v4Enc_exchange" : "v2Enc_exchange", false, 0L, "code = " + i + "，msg = " + str);
        st(interfaceC0210st, new com.byazt.rc.st(i, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(JSONObject jSONObject, JSONObject jSONObject2, InterfaceC0210st interfaceC0210st, boolean z, long j) {
        String str;
        String str2;
        JSONArray jSONArray;
        String str3;
        String str4;
        dm dmVar;
        JSONObject optJSONObject;
        long currentTimeMillis = System.currentTimeMillis() - j;
        if (jSONObject == null) {
            com.byazt.orw.ix.k("ServerBiddingHelper", "Server Bidding Request onResponse...data is null");
            st(-1, "data is null", interfaceC0210st, z);
            return;
        }
        if (TextUtils.isEmpty(jSONObject.toString())) {
            com.byazt.orw.ix.k("ServerBiddingHelper", "Server Bidding Request onResponse..data.string is null ");
            st(-1, "data.string is null", interfaceC0210st, z);
            return;
        }
        mi miVar = new mi();
        miVar.st(jSONObject2);
        miVar.l(jSONObject.optString("request_id"));
        miVar.eb(jSONObject.optString("server_bidding_extra"));
        miVar.k(jSONObject.optString("server_request_id"));
        dm dmVar2 = new dm();
        JSONObject optJSONObject2 = jSONObject.optJSONObject("winner");
        String str5 = OapsKey.KEY_PRICE;
        if (optJSONObject2 == null) {
            str = "ServerBiddingHelper";
        } else {
            dmVar2.ix(optJSONObject2.optInt("req_bidding_type"));
            dmVar2.l(optJSONObject2.optString(OapsKey.KEY_PRICE));
            dmVar2.k(optJSONObject2.optString("load_price"));
            dmVar2.m(optJSONObject2.optString("adm"));
            dmVar2.eb(optJSONObject2.optString("name"));
            dmVar2.mi(optJSONObject2.optString("app_id"));
            dmVar2.re(optJSONObject2.optString("slot_id"));
            str = "ServerBiddingHelper";
            dmVar2.dm(optJSONObject2.optString("win_callback", null));
            dmVar2.lg(optJSONObject2.optString("fail_callback", null));
            dmVar2.st(optJSONObject2.optInt("pricing_type", 1));
            miVar.st(dmVar2);
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("winners");
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            str2 = str;
        } else {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < optJSONArray.length()) {
                try {
                    dmVar = new dm();
                    optJSONObject = optJSONArray.optJSONObject(i);
                    jSONArray = optJSONArray;
                    try {
                        dmVar.ix(optJSONObject.optInt("req_bidding_type"));
                        dmVar.l(optJSONObject.optString(str5));
                        dmVar.k(optJSONObject.optString("load_price"));
                        dmVar.m(optJSONObject.optString("adm"));
                        dmVar.eb(optJSONObject.optString("name"));
                        dmVar.mi(optJSONObject.optString("app_id"));
                        dmVar.re(optJSONObject.optString("slot_id"));
                        str3 = str5;
                    } catch (Throwable th) {
                        th = th;
                        str3 = str5;
                        str4 = str;
                        com.byazt.orw.ix.st(str4, "new invalid_non_server_bidding_results winners parse error: " + th.toString());
                        i++;
                        str = str4;
                        str5 = str3;
                        optJSONArray = jSONArray;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    jSONArray = optJSONArray;
                }
                try {
                    dmVar.dm(optJSONObject.optString("win_callback", null));
                    dmVar.lg(optJSONObject.optString("fail_callback", null));
                    dmVar.st(optJSONObject.optString("m_aid", null));
                    dmVar.ix(optJSONObject.optString("ad_extra", null));
                    try {
                        dmVar.st(optJSONObject.optInt("pricing_type", 1));
                        arrayList.add(dmVar);
                        str4 = str;
                    } catch (Throwable th3) {
                        th = th3;
                        str4 = str;
                        com.byazt.orw.ix.st(str4, "new invalid_non_server_bidding_results winners parse error: " + th.toString());
                        i++;
                        str = str4;
                        str5 = str3;
                        optJSONArray = jSONArray;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str4 = str;
                    com.byazt.orw.ix.st(str4, "new invalid_non_server_bidding_results winners parse error: " + th.toString());
                    i++;
                    str = str4;
                    str5 = str3;
                    optJSONArray = jSONArray;
                }
                i++;
                str = str4;
                str5 = str3;
                optJSONArray = jSONArray;
            }
            str2 = str;
            miVar.st(arrayList);
        }
        JSONObject optJSONObject3 = jSONObject.optJSONObject("auto_detail");
        if (optJSONObject3 != null) {
            miVar.st(optJSONObject3.optString("est_price"));
            miVar.st(optJSONObject3.optInt("est_price_source"));
            miVar.ix(optJSONObject3.optString("bidding_ecpm"));
        }
        JSONObject optJSONObject4 = jSONObject.optJSONObject("waterfall");
        if (optJSONObject4 != null) {
            mi.st stVar = new mi.st();
            stVar.st(optJSONObject4.optString("version"));
            JSONArray optJSONArray2 = optJSONObject4.optJSONArray("adn_rit_conf");
            ArrayList arrayList2 = new ArrayList();
            if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                    try {
                        JSONObject optJSONObject5 = optJSONArray2.optJSONObject(i2);
                        m mVar = new m();
                        mVar.l(optJSONObject5.optString(MediationConstant.EXTRA_ADN_NAME));
                        mVar.eb(optJSONObject5.optString("adn_slot_id"));
                        arrayList2.add(mVar);
                    } catch (Throwable th5) {
                        com.byazt.orw.ix.st(str2, "new waterfallListJson parse error: " + th5.toString());
                    }
                }
            }
            stVar.st(arrayList2);
            miVar.st(stVar);
        }
        JSONArray optJSONArray3 = jSONObject.optJSONArray("invalid_non_server_bidding_results");
        ArrayList arrayList3 = new ArrayList();
        if (optJSONArray3 != null && optJSONArray3.length() > 0) {
            for (int i3 = 0; i3 < optJSONArray3.length(); i3++) {
                try {
                    JSONObject optJSONObject6 = optJSONArray3.optJSONObject(i3);
                    com.byazt.np.re reVar = new com.byazt.np.re();
                    reVar.st(optJSONObject6.optString("name"));
                    reVar.ix(optJSONObject6.optString("slot_id"));
                    reVar.st(optJSONObject6.optInt("req_bidding_type"));
                    reVar.ix(optJSONObject6.optInt("error_code"));
                    reVar.l(optJSONObject6.optString(a.hnadst));
                    reVar.k(optJSONObject6.optString("level_tag"));
                    arrayList3.add(reVar);
                } catch (Throwable th6) {
                    com.byazt.orw.ix.st(str2, "new invalid_non_server_bidding_results parse error: " + th6.toString());
                }
            }
            miVar.ix(arrayList3);
        }
        st(interfaceC0210st, miVar);
        st(z, currentTimeMillis);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b4 A[Catch: all -> 0x0035, TryCatch #2 {all -> 0x0035, blocks: (B:9:0x000c, B:11:0x0020, B:15:0x002a, B:17:0x0030, B:18:0x0039, B:21:0x00b4, B:23:0x00be, B:25:0x00da, B:27:0x00e0, B:34:0x0047, B:38:0x0063, B:44:0x0074, B:47:0x0090, B:53:0x00a5, B:55:0x00ad, B:56:0x00e6, B:41:0x006d, B:50:0x009e, B:30:0x003f), top: B:8:0x000c, inners: #0, #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e0 A[Catch: all -> 0x0035, TryCatch #2 {all -> 0x0035, blocks: (B:9:0x000c, B:11:0x0020, B:15:0x002a, B:17:0x0030, B:18:0x0039, B:21:0x00b4, B:23:0x00be, B:25:0x00da, B:27:0x00e0, B:34:0x0047, B:38:0x0063, B:44:0x0074, B:47:0x0090, B:53:0x00a5, B:55:0x00ad, B:56:0x00e6, B:41:0x006d, B:50:0x009e, B:30:0x003f), top: B:8:0x000c, inners: #0, #1, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void st(com.byazt.np.mi r5, java.lang.String r6) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.lsm.st.st(com.byazt.np.mi, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d0 A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:9:0x0019, B:11:0x002d, B:15:0x0037, B:17:0x003d, B:18:0x0046, B:22:0x00d0, B:24:0x00da, B:26:0x014f, B:28:0x0155, B:34:0x0054, B:38:0x0070, B:44:0x0081, B:46:0x0099, B:52:0x00ae, B:54:0x00c6, B:55:0x015b, B:41:0x007a, B:31:0x004c, B:49:0x00a7), top: B:8:0x0019, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0155 A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:9:0x0019, B:11:0x002d, B:15:0x0037, B:17:0x003d, B:18:0x0046, B:22:0x00d0, B:24:0x00da, B:26:0x014f, B:28:0x0155, B:34:0x0054, B:38:0x0070, B:44:0x0081, B:46:0x0099, B:52:0x00ae, B:54:0x00c6, B:55:0x015b, B:41:0x007a, B:31:0x004c, B:49:0x00a7), top: B:8:0x0019, inners: #0, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.byazt.np.dm st(org.json.JSONObject r7) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.lsm.st.st(org.json.JSONObject):com.byazt.np.dm");
    }

    public void st(String str, InterfaceC0210st interfaceC0210st) {
        if (!TextUtils.isEmpty(str)) {
            try {
                mi miVar = new mi();
                JSONObject jSONObject = new JSONObject(str);
                JSONArray optJSONArray = jSONObject.optJSONArray("items");
                String optString = jSONObject.optString("m_meta");
                if (optJSONArray != null && optJSONArray.length() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        try {
                            dm st2 = st(optJSONArray.optJSONObject(i));
                            if (st2 != null) {
                                arrayList.add(st2);
                            }
                        } catch (Throwable th) {
                            com.byazt.orw.ix.st("ServerBiddingHelper", "new invalid_non_server_bidding_results winners parse error: " + th.toString());
                        }
                    }
                    miVar.st(arrayList);
                }
                st(miVar, optString);
                st(interfaceC0210st, miVar);
                return;
            } catch (Throwable th2) {
                String th3 = th2.toString();
                com.byazt.orw.ix.k("ServerBiddingHelper", "Server Bidding onResponse throwable ：".concat(String.valueOf(th3)));
                if (TextUtils.isEmpty(th3)) {
                    th3 = com.byazt.rc.st.st(-1);
                }
                st(interfaceC0210st, new com.byazt.rc.st(-1, th3));
                return;
            }
        }
        com.byazt.orw.ix.k("ServerBiddingHelper", "Server Bidding Request onResponse...response is invalid");
        st(interfaceC0210st, new com.byazt.rc.st(-1, "response is invalid"));
    }

    private void st(final InterfaceC0210st interfaceC0210st, final com.byazt.rc.st stVar) {
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.lsm.st.2
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC0210st interfaceC0210st2 = interfaceC0210st;
                if (interfaceC0210st2 != null) {
                    interfaceC0210st2.st(stVar);
                }
            }
        });
    }

    private void st(final InterfaceC0210st interfaceC0210st, final mi miVar) {
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.lsm.st.3
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC0210st interfaceC0210st2 = interfaceC0210st;
                if (interfaceC0210st2 != null) {
                    interfaceC0210st2.st(miVar);
                }
            }
        });
    }

    private JSONObject st(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            ax.st(e);
            return null;
        }
    }

    public String st(Map<String, com.byazt.ag.st> map, Context context, com.byazt.wf.ix ixVar, List<m> list, com.byazt.np.ix ixVar2, int i, boolean z, JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (context == null) {
            return "";
        }
        try {
            jSONObject2 = new JSONObject(st(map, context, ixVar, list, null, ixVar2, i, z, jSONObject, false));
        } catch (Exception e) {
            ax.st(e);
            jSONObject2 = null;
        }
        com.byazt.ze.st re = y.re();
        if (re != null) {
            return re.encryptBody(jSONObject2).toString();
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(25:39|40|(6:41|42|43|44|45|46)|(3:104|105|(28:107|108|109|110|111|112|113|114|115|116|117|118|(1:120)|121|56|57|58|59|(2:61|(1:63))(2:94|(1:96))|64|65|(2:67|(2:(1:70)|71))(2:87|(2:(1:92)|93))|72|73|74|75|(2:77|78)(1:79)|35))|48|49|50|51|52|(1:54)|55|56|57|58|59|(0)(0)|64|65|(0)(0)|72|73|74|75|(0)(0)|35) */
    /* JADX WARN: Can't wrap try/catch for region: R(30:39|40|41|42|43|44|45|46|(3:104|105|(28:107|108|109|110|111|112|113|114|115|116|117|118|(1:120)|121|56|57|58|59|(2:61|(1:63))(2:94|(1:96))|64|65|(2:67|(2:(1:70)|71))(2:87|(2:(1:92)|93))|72|73|74|75|(2:77|78)(1:79)|35))|48|49|50|51|52|(1:54)|55|56|57|58|59|(0)(0)|64|65|(0)(0)|72|73|74|75|(0)(0)|35) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0294, code lost:
    
        r1 = r34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0291, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0292, code lost:
    
        r2 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0430, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x02ff, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:167:0x055e A[Catch: Exception -> 0x04b2, TryCatch #8 {Exception -> 0x04b2, blocks: (B:157:0x04aa, B:158:0x04bf, B:160:0x04f6, B:162:0x04fc, B:163:0x0519, B:167:0x055e, B:169:0x0561, B:171:0x056b, B:172:0x0570, B:174:0x0580, B:175:0x0584, B:177:0x058a, B:179:0x0592, B:181:0x05a4, B:183:0x05b7, B:184:0x05be, B:186:0x05f6, B:187:0x05ff, B:190:0x05ad, B:194:0x0616, B:214:0x0557), top: B:156:0x04aa }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x056b A[Catch: Exception -> 0x04b2, TryCatch #8 {Exception -> 0x04b2, blocks: (B:157:0x04aa, B:158:0x04bf, B:160:0x04f6, B:162:0x04fc, B:163:0x0519, B:167:0x055e, B:169:0x0561, B:171:0x056b, B:172:0x0570, B:174:0x0580, B:175:0x0584, B:177:0x058a, B:179:0x0592, B:181:0x05a4, B:183:0x05b7, B:184:0x05be, B:186:0x05f6, B:187:0x05ff, B:190:0x05ad, B:194:0x0616, B:214:0x0557), top: B:156:0x04aa }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0580 A[Catch: Exception -> 0x04b2, TryCatch #8 {Exception -> 0x04b2, blocks: (B:157:0x04aa, B:158:0x04bf, B:160:0x04f6, B:162:0x04fc, B:163:0x0519, B:167:0x055e, B:169:0x0561, B:171:0x056b, B:172:0x0570, B:174:0x0580, B:175:0x0584, B:177:0x058a, B:179:0x0592, B:181:0x05a4, B:183:0x05b7, B:184:0x05be, B:186:0x05f6, B:187:0x05ff, B:190:0x05ad, B:194:0x0616, B:214:0x0557), top: B:156:0x04aa }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02eb A[Catch: all -> 0x02ff, TryCatch #18 {all -> 0x02ff, blocks: (B:59:0x02e2, B:61:0x02eb, B:63:0x02f5, B:64:0x030c, B:67:0x032b, B:71:0x0340, B:87:0x0396, B:89:0x03a8, B:93:0x03bd, B:96:0x0305), top: B:58:0x02e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x032b A[Catch: all -> 0x02ff, TRY_ENTER, TryCatch #18 {all -> 0x02ff, blocks: (B:59:0x02e2, B:61:0x02eb, B:63:0x02f5, B:64:0x030c, B:67:0x032b, B:71:0x0340, B:87:0x0396, B:89:0x03a8, B:93:0x03bd, B:96:0x0305), top: B:58:0x02e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0477 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0396 A[Catch: all -> 0x02ff, TryCatch #18 {all -> 0x02ff, blocks: (B:59:0x02e2, B:61:0x02eb, B:63:0x02f5, B:64:0x030c, B:67:0x032b, B:71:0x0340, B:87:0x0396, B:89:0x03a8, B:93:0x03bd, B:96:0x0305), top: B:58:0x02e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0301  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String st(java.util.Map<java.lang.String, com.byazt.ag.st> r37, android.content.Context r38, com.byazt.wf.ix r39, java.util.List<com.byazt.np.m> r40, java.util.List<com.byazt.esl.l> r41, com.byazt.np.ix r42, int r43, boolean r44, org.json.JSONObject r45, boolean r46) {
        /*
            Method dump skipped, instructions count: 1615
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.lsm.st.st(java.util.Map, android.content.Context, com.byazt.wf.ix, java.util.List, java.util.List, com.byazt.np.ix, int, boolean, org.json.JSONObject, boolean):java.lang.String");
    }

    private String st(com.byazt.wf.ix ixVar, m mVar) {
        String st2 = ixVar != null ? ixVar.st() : null;
        if (mVar == null) {
            return st2;
        }
        return (st2 + BundleUtil.UNDERLINE_TAG) + mVar.f();
    }

    private String st(JSONObject jSONObject, boolean z, boolean z2) {
        if (!z2) {
            if (jSONObject == null) {
                return null;
            }
            try {
                jSONObject.putOpt("token_type", Integer.valueOf(z ? 1 : 0));
            } catch (Exception unused) {
            }
            return jSONObject.toString();
        }
        JSONObject st2 = y.st(jSONObject);
        if (st2 == null) {
            return null;
        }
        try {
            st2.putOpt("token_type", Integer.valueOf(z ? 1 : 0));
        } catch (Exception unused2) {
        }
        return st2.toString();
    }

    private JSONObject st(com.byazt.wf.ix ixVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("request_id", ixVar.st());
            jSONObject.put("ad_sdk_version", com.byazt.esl.ix.ix());
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, com.byazt.esl.ix.k());
            jSONObject.put("source_type", "app");
            jSONObject.put("app", l());
            JSONObject st2 = p.st(ix.getContext());
            if (st2 != null && ixVar.z() > 0) {
                st2.put("orientation", ixVar.z());
            }
            jSONObject.put(e.n, st2);
            jSONObject.put("ua", com.byazt.esl.ix.st);
            jSONObject.put(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, x.i());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(ix(ixVar));
            jSONObject.put("adslots", jSONArray);
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", currentTimeMillis);
            String str = "";
            if (ixVar.q() != null && ixVar.st() != null) {
                str = String.valueOf(currentTimeMillis).concat(ixVar.q()).concat(ixVar.st());
            }
            jSONObject.put("req_sign", t.st(str));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void st(JSONObject jSONObject, String str, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", i);
            jSONObject2.put("height", i2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }
}
