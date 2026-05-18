package com.byazt.tmb;

import android.text.TextUtils;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.tencent.smtt.sdk.TbsListener;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 167, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm {
    public static final l dm = new l(null);
    public static l eb;
    public static l ix;
    public static l k;
    public static l l;
    public static l mi;
    public static l re;
    public static l st;

    @com.byazt.od.st(st = {0, 1, 167, 889})
    public static class ix {
        public JSONObject ix;
        public int l;
        public com.byazt.cy.ix st;

        @com.byazt.od.st(st = {0, 1, 167, 846})
        public static class st {
            public JSONObject ix;
            public int l;
            public com.byazt.cy.ix st;

            public st st(com.byazt.cy.ix ixVar) {
                this.st = ixVar;
                return this;
            }

            public st st(JSONObject jSONObject) {
                this.ix = jSONObject;
                return this;
            }

            public st st(zw zwVar) {
                if (zwVar != null) {
                    this.ix = zwVar.cb();
                }
                return this;
            }

            public st st(int i) {
                this.l = i;
                return this;
            }

            public ix st() {
                return new ix(this);
            }
        }

        public JSONObject ix() {
            return this.ix;
        }

        public int l() {
            return this.l;
        }

        public com.byazt.cy.ix st() {
            return this.st;
        }

        private ix(st stVar) {
            this.st = stVar.st;
            this.ix = stVar.ix;
            this.l = stVar.l;
        }
    }

    @com.byazt.od.st(st = {0, 1, 167, 1768})
    public static class k {
        public int eb;
        public int ix;
        public int k;
        public int l;
        public LinkedHashMap<Integer, Integer> re;
        public int st;

        public k(JSONObject jSONObject) {
            if (jSONObject != null) {
                this.st = jSONObject.optInt("device_score_threshold", 0);
                this.ix = jSONObject.optInt("net_type_threshold", 0);
                this.l = jSONObject.optInt("base_score", 60);
                this.k = jSONObject.optInt("score_threshold", 60);
                this.eb = jSONObject.optInt("backup_score_threshold", 0);
                LinkedHashMap<Integer, Integer> linkedHashMap = new LinkedHashMap<>();
                JSONArray optJSONArray = jSONObject.optJSONArray("last_cache_score");
                if (optJSONArray != null && optJSONArray.length() > 0) {
                    for (int i = 0; i < optJSONArray.length(); i++) {
                        JSONArray optJSONArray2 = optJSONArray.optJSONArray(i);
                        int optInt = optJSONArray2.optInt(0);
                        int optInt2 = optJSONArray2.optInt(1);
                        if (optInt > 0) {
                            linkedHashMap.put(Integer.valueOf(optInt), Integer.valueOf(optInt2));
                        }
                    }
                }
                this.re = linkedHashMap;
            }
        }

        public int eb() {
            return this.eb;
        }

        public int ix() {
            return this.st;
        }

        public int k() {
            return this.k;
        }

        public int l() {
            return this.ix;
        }

        public int mi() {
            return this.l;
        }

        public LinkedHashMap<Integer, Integer> re() {
            return this.re;
        }

        public JSONObject st() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("device_score_threshold", this.st);
                jSONObject.put("net_type_threshold", this.ix);
                jSONObject.put("base_score", this.l);
                jSONObject.put("score_threshold", this.k);
                jSONObject.put("backup_score_threshold", this.eb);
                JSONArray jSONArray = new JSONArray();
                LinkedHashMap<Integer, Integer> linkedHashMap = this.re;
                if (linkedHashMap != null && !linkedHashMap.isEmpty()) {
                    for (Integer num : this.re.keySet()) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(num);
                        jSONArray2.put(this.re.get(num));
                        jSONArray.put(jSONArray2);
                    }
                }
                jSONObject.put("last_cache_score", jSONArray);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    @com.byazt.od.st(st = {0, 1, 167, 1766})
    public static class l {
        public int ax;
        public int dm;
        public double e;
        public int eb;
        public boolean ek;
        public int ix;
        public int k;
        public int l;
        public k lg;
        public st m;
        public int mi;
        public boolean re;
        public int sl;
        public int st;
        public int t;
        public int v;

        public l(JSONObject jSONObject) {
            this.st = 1;
            this.ix = 1;
            this.l = -1;
            this.k = 0;
            this.eb = 10000;
            this.re = false;
            this.mi = -1;
            this.dm = 0;
            this.v = 1;
            this.sl = 0;
            this.t = 0;
            this.ax = 0;
            this.ek = true;
            this.e = 0.0d;
            if (jSONObject != null) {
                this.st = jSONObject.optInt("get_type", 1);
                this.ix = jSONObject.optInt("max_count", 1);
                this.l = jSONObject.optInt(PushConstants.STRATEGY_TYPE, -1);
                this.k = jSONObject.optInt("store_type", 0);
                this.eb = jSONObject.optInt("online_timeout", 10000);
                this.re = jSONObject.optBoolean("enable", false);
                this.mi = jSONObject.optInt(com.hihonor.adsdk.base.g.j.e.a.hnadsd, -1);
                this.dm = jSONObject.optInt("trans_cache", 0);
                this.v = jSONObject.optInt("ad_count_max", 1);
                this.sl = jSONObject.optInt("libra_group", 0);
                this.t = jSONObject.optInt("record_interval_minute", 0);
                this.ax = jSONObject.optInt("record_cache_minute", 0);
                this.lg = new k(jSONObject.optJSONObject("score_config"));
                this.m = new st(jSONObject.optJSONObject("control_el"));
                this.ek = jSONObject.optBoolean("is_filter_version", true);
                this.e = jSONObject.optDouble("cache_available_percent", 0.0d);
            }
        }

        public int ax() {
            return this.t;
        }

        public boolean dm() {
            return this.ek;
        }

        public double e() {
            double d = this.e;
            if (d >= 0.0d && d <= 1.0d) {
                return d;
            }
            return 0.0d;
        }

        public int eb() {
            return this.k;
        }

        public int ek() {
            return this.ax;
        }

        public int ix() {
            return this.st;
        }

        public int k() {
            return this.l;
        }

        public int l() {
            if (this.ix <= 0) {
                this.ix = 1;
            }
            return this.ix;
        }

        public int lg() {
            return this.mi;
        }

        public int m() {
            return this.dm;
        }

        public boolean mi() {
            return this.re;
        }

        public int re() {
            return this.eb;
        }

        public int sl() {
            return Math.max(this.v, 1);
        }

        public int t() {
            return this.sl;
        }

        public k v() {
            return this.lg;
        }

        public String st() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("get_type", this.st);
                jSONObject.put("max_count", this.ix);
                jSONObject.put(PushConstants.STRATEGY_TYPE, this.l);
                jSONObject.put("store_type", this.k);
                jSONObject.put("online_timeout", this.eb);
                jSONObject.put("enable", this.re);
                jSONObject.put("is_filter_version", this.ek);
                jSONObject.put(com.hihonor.adsdk.base.g.j.e.a.hnadsd, this.mi);
                jSONObject.put("trans_cache", this.dm);
                jSONObject.put("score_config", this.lg.st());
                jSONObject.put("control_el", this.m.st());
                jSONObject.put("ad_count_max", this.v);
                jSONObject.put("libra_group", this.sl);
                jSONObject.put("record_interval_minute", this.t);
                jSONObject.put("record_cache_minute", this.ax);
                jSONObject.put("cache_available_percent", this.e);
            } catch (Exception unused) {
            }
            return jSONObject.toString();
        }

        public boolean st(String str, ix ixVar) {
            if (this.m == null) {
                return false;
            }
            System.currentTimeMillis();
            boolean st = this.m.st(str, ixVar);
            System.currentTimeMillis();
            return st;
        }
    }

    @com.byazt.od.st(st = {0, 1, 167, 109})
    public static class st {
        public String dm;
        public String eb;
        public String ix;
        public String k;
        public String l;
        public String lg;
        public String mi;
        public String re;
        public JSONObject st;

        public st(JSONObject jSONObject) {
            this.st = jSONObject;
            if (jSONObject != null) {
                this.ix = jSONObject.optString("mix_ad");
                this.l = jSONObject.optString("disable_trans_cache");
                this.k = jSONObject.optString("delete_on_load");
                this.eb = jSONObject.optString("load_only_online");
                this.re = jSONObject.optString("forbid_save_cache");
                this.dm = jSONObject.optString("forbid_read_cache");
                this.mi = jSONObject.optString("forbid_realtime_use_cache");
                this.lg = jSONObject.optString("forbid_preload");
            }
        }

        private boolean ix(String str, ix ixVar) {
            String str2;
            str.hashCode();
            String str3 = null;
            switch (str) {
                case "delete_on_load":
                    str2 = this.k;
                    break;
                case "mix_ad":
                    if (!TextUtils.isEmpty(this.ix)) {
                        str2 = this.ix;
                        break;
                    } else {
                        str2 = "${(meta.group_info.group_id != null) || (meta.insert_ad_control == 1) || (meta.refresh_ad_control == 1) || (meta.force_refresh_ad_control == 1) || (meta.refresh_control == 1) || (meta.web_refresh_control == 1)}";
                        break;
                    }
                case "disable_trans_cache":
                    str2 = this.l;
                    break;
                case "forbid_save_cache":
                    str2 = this.re;
                    break;
                case "forbid_realtime_use_cache":
                    str2 = this.mi;
                    break;
                case "load_only_online":
                    str2 = this.eb;
                    break;
                case "forbid_preload":
                    str2 = this.lg;
                    break;
                case "forbid_read_cache":
                    str2 = this.dm;
                    break;
                default:
                    str2 = null;
                    break;
            }
            if (TextUtils.isEmpty(str2)) {
                return false;
            }
            try {
                JSONObject st = st(ixVar);
                str3 = com.byazt.zt.ix.st(str2, st);
                com.byazt.hd.ax.k("cache_tag", "EL数据源 " + str + " 表达式：" + str2 + " 结果：" + str3 + " 数据源：" + st);
            } catch (Exception unused) {
                com.byazt.hd.ax.k("cache_tag", "EL数据源 " + str + "执行异常");
            }
            return TextUtils.equals(str3, "true");
        }

        public JSONObject st() {
            return this.st;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x005d A[Catch: JSONException -> 0x0087, TryCatch #0 {JSONException -> 0x0087, blocks: (B:6:0x0018, B:10:0x003a, B:13:0x004c, B:15:0x005d, B:17:0x008b, B:18:0x0090, B:20:0x009c, B:21:0x00a0, B:23:0x00a6, B:24:0x00ab), top: B:5:0x0018 }] */
        /* JADX WARN: Removed duplicated region for block: B:17:0x008b A[Catch: JSONException -> 0x0087, TryCatch #0 {JSONException -> 0x0087, blocks: (B:6:0x0018, B:10:0x003a, B:13:0x004c, B:15:0x005d, B:17:0x008b, B:18:0x0090, B:20:0x009c, B:21:0x00a0, B:23:0x00a6, B:24:0x00ab), top: B:5:0x0018 }] */
        /* JADX WARN: Removed duplicated region for block: B:20:0x009c A[Catch: JSONException -> 0x0087, TryCatch #0 {JSONException -> 0x0087, blocks: (B:6:0x0018, B:10:0x003a, B:13:0x004c, B:15:0x005d, B:17:0x008b, B:18:0x0090, B:20:0x009c, B:21:0x00a0, B:23:0x00a6, B:24:0x00ab), top: B:5:0x0018 }] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x00a6 A[Catch: JSONException -> 0x0087, TryCatch #0 {JSONException -> 0x0087, blocks: (B:6:0x0018, B:10:0x003a, B:13:0x004c, B:15:0x005d, B:17:0x008b, B:18:0x0090, B:20:0x009c, B:21:0x00a0, B:23:0x00a6, B:24:0x00ab), top: B:5:0x0018 }] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private org.json.JSONObject st(com.byazt.tmb.dm.ix r11) {
            /*
                r10 = this;
                r0 = 0
                if (r11 == 0) goto L10
                com.byazt.cy.ix r1 = r11.st()
                org.json.JSONObject r2 = r11.ix()
                int r11 = r11.l()
                goto L13
            L10:
                r1 = 0
                r11 = r0
                r2 = r1
            L13:
                org.json.JSONObject r3 = new org.json.JSONObject
                r3.<init>()
                org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> L87
                r4.<init>()     // Catch: org.json.JSONException -> L87
                java.lang.String r5 = "os"
                java.lang.String r6 = "android"
                r4.put(r5, r6)     // Catch: org.json.JSONException -> L87
                java.lang.String r5 = com.byazt.hv.z.eb     // Catch: org.json.JSONException -> L87
                boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: org.json.JSONException -> L87
                java.lang.String r7 = ""
                java.lang.String r8 = "\\."
                if (r6 != 0) goto L39
                java.lang.String r5 = r5.replaceAll(r8, r7)     // Catch: java.lang.Throwable -> L39
                int r5 = java.lang.Integer.parseInt(r5)     // Catch: java.lang.Throwable -> L39
                goto L3a
            L39:
                r5 = r0
            L3a:
                java.lang.String r6 = "7.4.2.1"
                boolean r9 = android.text.TextUtils.isEmpty(r6)     // Catch: org.json.JSONException -> L87
                if (r9 != 0) goto L4b
                java.lang.String r6 = r6.replaceAll(r8, r7)     // Catch: java.lang.Throwable -> L4b
                int r6 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.Throwable -> L4b
                goto L4c
            L4b:
                r6 = r0
            L4c:
                java.lang.String r7 = "sdk_version"
                r4.put(r7, r5)     // Catch: org.json.JSONException -> L87
                java.lang.String r5 = "plugin_version"
                r4.put(r5, r6)     // Catch: org.json.JSONException -> L87
                java.lang.String r5 = "device"
                r3.put(r5, r4)     // Catch: org.json.JSONException -> L87
                if (r1 == 0) goto L89
                org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> L87
                r4.<init>()     // Catch: org.json.JSONException -> L87
                java.lang.String r5 = "adType"
                int r6 = r1.g()     // Catch: org.json.JSONException -> L87
                r4.put(r5, r6)     // Catch: org.json.JSONException -> L87
                java.lang.String r5 = "adCount"
                int r6 = r1.sl()     // Catch: org.json.JSONException -> L87
                r4.put(r5, r6)     // Catch: org.json.JSONException -> L87
                java.lang.String r5 = "userData"
                java.lang.String r6 = r1.i()     // Catch: org.json.JSONException -> L87
                org.json.JSONObject r6 = com.byazt.nf.lg.st(r6)     // Catch: org.json.JSONException -> L87
                r4.put(r5, r6)     // Catch: org.json.JSONException -> L87
                java.lang.String r5 = "adSlot"
                r3.put(r5, r4)     // Catch: org.json.JSONException -> L87
                goto L89
            L87:
                r11 = move-exception
                goto Lb1
            L89:
                if (r2 == 0) goto L90
                java.lang.String r4 = "meta"
                r3.put(r4, r2)     // Catch: org.json.JSONException -> L87
            L90:
                org.json.JSONObject r2 = new org.json.JSONObject     // Catch: org.json.JSONException -> L87
                r2.<init>()     // Catch: org.json.JSONException -> L87
                java.lang.String r4 = "last_net_code"
                r2.put(r4, r11)     // Catch: org.json.JSONException -> L87
                if (r1 == 0) goto La0
                int r0 = r1.g()     // Catch: org.json.JSONException -> L87
            La0:
                org.json.JSONObject r11 = com.byazt.ve.l.st(r0)     // Catch: org.json.JSONException -> L87
                if (r11 == 0) goto Lab
                java.lang.String r0 = "ca_interval_info"
                r2.put(r0, r11)     // Catch: org.json.JSONException -> L87
            Lab:
                java.lang.String r11 = "state"
                r3.put(r11, r2)     // Catch: org.json.JSONException -> L87
                return r3
            Lb1:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                r0.<init>(r11)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.byazt.tmb.dm.st.st(com.byazt.tmb.dm$ix):org.json.JSONObject");
        }

        public boolean st(String str, ix ixVar) {
            return ix(str, ixVar);
        }
    }

    private static l eb() {
        l lVar = eb;
        return lVar == null ? new l(new JSONObject()) : lVar;
    }

    public static void ix(com.byazt.yk.l lVar) {
        l lVar2 = st;
        if (lVar2 != null) {
            lVar.put("cache_strategy_reward", lVar2.st());
        }
        l lVar3 = ix;
        if (lVar3 != null) {
            lVar.put("cache_strategy_full", lVar3.st());
        }
        l lVar4 = k;
        if (lVar4 != null) {
            lVar.put("cache_strategy_banner", lVar4.st());
        }
        l lVar5 = eb;
        if (lVar5 != null) {
            lVar.put("cache_strategy_feed", lVar5.st());
        }
        l lVar6 = re;
        if (lVar6 != null) {
            lVar.put("cache_strategy_draw", lVar6.st());
        }
        l lVar7 = mi;
        if (lVar7 != null) {
            lVar.put("cache_strategy_stream", lVar7.st());
        }
        if (l != null) {
            com.byazt.eb.k.st().ix("cache_strategy_splash", l.st());
        }
    }

    private static l k() {
        l lVar = k;
        return lVar == null ? new l(new JSONObject()) : lVar;
    }

    private static l l() {
        l lVar = ix;
        return lVar == null ? new l(new JSONObject()) : lVar;
    }

    private static l mi() {
        l lVar = mi;
        return lVar == null ? new l(new JSONObject()) : lVar;
    }

    private static l re() {
        l lVar = re;
        return lVar == null ? new l(new JSONObject()) : lVar;
    }

    public static void st(com.byazt.yk.l lVar) {
        try {
            st = new l(new JSONObject(lVar.get("cache_strategy_reward", "")));
        } catch (JSONException unused) {
        }
        try {
            ix = new l(new JSONObject(lVar.get("cache_strategy_full", "")));
        } catch (JSONException unused2) {
        }
        try {
            k = new l(new JSONObject(lVar.get("cache_strategy_banner", "")));
        } catch (JSONException unused3) {
        }
        try {
            eb = new l(new JSONObject(lVar.get("cache_strategy_feed", "")));
        } catch (JSONException unused4) {
        }
        try {
            re = new l(new JSONObject(lVar.get("cache_strategy_draw", "")));
        } catch (JSONException unused5) {
        }
        try {
            mi = new l(new JSONObject(lVar.get("cache_strategy_stream", "")));
        } catch (JSONException unused6) {
        }
        try {
            com.byazt.ve.l.st();
        } catch (Exception unused7) {
        }
    }

    public static void st(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("app_common_config");
        if (optJSONObject != null) {
            try {
                JSONObject optJSONObject2 = optJSONObject.optJSONObject("cache_strategy_reward");
                if (optJSONObject2 != null) {
                    st = new l(optJSONObject2);
                    com.byazt.be.eb.ix(7);
                }
            } catch (Exception unused) {
            }
            try {
                JSONObject optJSONObject3 = optJSONObject.optJSONObject("cache_strategy_full");
                if (optJSONObject3 != null) {
                    ix = new l(optJSONObject3);
                    com.byazt.be.eb.ix(8);
                }
            } catch (Exception unused2) {
            }
            try {
                JSONObject optJSONObject4 = optJSONObject.optJSONObject("cache_strategy_banner");
                if (optJSONObject4 != null) {
                    k = new l(optJSONObject4);
                    com.byazt.be.eb.ix(1);
                }
            } catch (Exception unused3) {
            }
            try {
                JSONObject optJSONObject5 = optJSONObject.optJSONObject("cache_strategy_feed");
                if (optJSONObject5 != null) {
                    eb = new l(optJSONObject5);
                    com.byazt.be.eb.ix(5);
                }
            } catch (Exception unused4) {
            }
            try {
                JSONObject optJSONObject6 = optJSONObject.optJSONObject("cache_strategy_draw");
                if (optJSONObject6 != null) {
                    re = new l(optJSONObject6);
                    com.byazt.be.eb.ix(9);
                }
            } catch (Exception unused5) {
            }
            try {
                JSONObject optJSONObject7 = optJSONObject.optJSONObject("cache_strategy_splash");
                if (optJSONObject7 != null) {
                    l = new l(optJSONObject7);
                    com.byazt.be.eb.ix(3);
                }
            } catch (Exception unused6) {
            }
            try {
                JSONObject optJSONObject8 = optJSONObject.optJSONObject("cache_strategy_stream");
                if (optJSONObject8 != null) {
                    mi = new l(optJSONObject8);
                    com.byazt.be.eb.ix(6);
                }
            } catch (Exception unused7) {
            }
        }
    }

    private static l ix() {
        l lVar = st;
        return lVar == null ? new l(new JSONObject()) : lVar;
    }

    public static l st() {
        if (l == null) {
            String l2 = com.byazt.eb.k.st().l("cache_strategy_splash", (String) null);
            try {
                if (TextUtils.isEmpty(l2)) {
                    l lVar = new l(new JSONObject());
                    l = lVar;
                    lVar.k = 0;
                } else {
                    l = new l(new JSONObject(l2));
                }
            } catch (JSONException unused) {
            }
        }
        return l;
    }

    public static l st(int i) {
        switch (i) {
            case 1:
                return k();
            case 2:
            default:
                return dm;
            case 3:
            case 4:
                return st();
            case 5:
                return eb();
            case 6:
                return mi();
            case 7:
                return ix();
            case 8:
                return l();
            case 9:
                return re();
        }
    }
}
