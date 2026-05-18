package com.byazt.vp;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.cft.sl;
import com.byazt.esl.l;
import com.byazt.nt.PluginConstants;
import com.byazt.rf.eb;
import com.byazt.rf.k;
import com.byazt.ys.ax;
import com.byazt.ys.qj;
import com.byazt.ys.x;
import com.byazt.ys.y;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.google.android.exoplayer2.ExoPlayer;
import com.obs.services.internal.utils.Mimetypes;
import com.tencent.open.SocialConstants;
import com.umeng.socialize.common.SocializeConstants;
import com.xiaomi.onetrack.g.b;
import com.zjwh.android_wh_physicalfitness.common.BasePayActivity;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_STALL_THRESHOLD, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public l ax;
    public String e;
    public long ek;
    public ix f;
    public int ix;
    public int l;
    public com.byazt.ucq.st mi;
    public com.byazt.wf.ix t;
    public boolean k = false;
    public boolean eb = false;
    public long re = -1;
    public boolean dm = false;
    public boolean lg = false;
    public boolean m = true;
    public int v = -1;
    public String sl = "";
    public AtomicInteger st = new AtomicInteger(1);
    public final com.byazt.ucq.st iy = new com.byazt.ucq.st() { // from class: com.byazt.vp.st.1
        @Override // com.byazt.ucq.st
        public float ix() {
            if (st.this.t != null) {
                return st.this.t.dw();
            }
            return 0.0f;
        }

        @Override // com.byazt.ucq.st
        @DungeonFlag
        public Map<String, Object> k() {
            HashMap hashMap = new HashMap();
            hashMap.put(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY, Boolean.TRUE);
            hashMap.put("transId", st.this.e);
            hashMap.put("reason", 0);
            hashMap.put("gromoreExtra", (st.this.t == null || st.this.t.y() == null) ? "" : st.this.t.y().get("gromoreExtra"));
            hashMap.put("errorCode", Integer.valueOf(st.this.v));
            hashMap.put(MediationConstant.KEY_ERROR_MSG, st.this.sl);
            com.byazt.rc.l st = ax.st(st.this.t, st.this.ax, true);
            hashMap.put(MediationConstant.KEY_ADN_NAME, st != null ? st.sl() : "");
            hashMap.put("ecpm", st != null ? st.t() : "");
            return hashMap;
        }

        @Override // com.byazt.ucq.st
        public String l() {
            return st.this.t != null ? st.this.t.c() : "";
        }

        @Override // com.byazt.ucq.st
        public boolean st() {
            return false;
        }
    };

    public interface ix {
        void st(com.byazt.ucq.st stVar);
    }

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_STALL_THRESHOLD, 230})
    /* renamed from: com.byazt.vp.st$st, reason: collision with other inner class name */
    public class RunnableC0297st implements Runnable {
        public final int ix;

        public RunnableC0297st(int i) {
            this.ix = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (st.this.mi != null || st.this.lg || !st.this.m || st.this.k || st.this.eb) {
                return;
            }
            com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide reward verify 进行第" + this.ix + "次重试请求");
            st.this.mi();
        }
    }

    public st(String str) {
        com.byazt.np.ix st;
        com.byazt.og.l ix2 = com.byazt.cm.ix.ix();
        if (ix2 != null && (st = ix2.st(str, 7, 101)) != null) {
            this.ix = st.zw();
            this.l = st.gu();
        }
        if (this.ix < 0) {
            this.ix = b.b;
        }
    }

    private Object dm() {
        Map<String, Object> z;
        l lVar = this.ax;
        if (lVar == null || (z = lVar.z()) == null || !z.containsKey("rs_info")) {
            return null;
        }
        return z.get("rs_info");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    public void mi() {
        eb ix2 = com.byazt.fvo.ix.st().ix().ix();
        ix2.st(com.byazt.cm.l.k());
        final long currentTimeMillis = System.currentTimeMillis();
        String dm = com.byazt.cm.st.v().dm();
        if (!TextUtils.isEmpty(dm)) {
            ix2.ix("X-Tt-Env", dm);
            ix2.ix("x-use-ppe", "1");
        }
        ix2.ix("User-Agent", com.byazt.esl.ix.st);
        final boolean z = !com.byazt.cm.ix.ix().l();
        if (z) {
            ix2.ix("x-pglcypher", "4");
            ix2.st(Mimetypes.MIMETYPE_OCTET_STREAM, y.ix(st(true)));
        } else {
            ix2.l(st(false));
        }
        ix2.st(new com.byazt.ng.st() { // from class: com.byazt.vp.st.8
            @Override // com.byazt.ng.st
            public void st(k kVar, final com.byazt.kf.ix ixVar) {
                com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.vp.st.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass8 anonymousClass8 = AnonymousClass8.this;
                        st.this.st(ixVar, z, currentTimeMillis);
                    }
                });
            }

            @Override // com.byazt.ng.st
            public void st(k kVar, final IOException iOException) {
                com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.vp.st.8.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify http error: " + iOException.toString());
                        st.this.st(-2, "request error" + iOException.getMessage(), z);
                    }
                });
            }
        });
    }

    private void re() {
        com.byazt.orw.ix.ix("GROMORE_SS_REWARD_VERIFY", "startPreRequest:CSJ代码位没有开启show强校验，执行15s逻辑->startPreRequest");
        com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- showListen回调进来，开始计时");
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.vp.st.7
            @Override // java.lang.Runnable
            public void run() {
                if (st.this.re != -1 || st.this.k || st.this.eb) {
                    com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- showListen计时到时间，已经destroy，或者skip，或者比complete/verify回调还晚，直接return");
                    return;
                }
                com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- showListen计时到时间，发起请求");
                st.this.mi();
                com.byazt.orw.eb.st(st.this.new RunnableC0297st(1), 3000L);
                com.byazt.orw.eb.st(st.this.new RunnableC0297st(2), 6000L);
                com.byazt.orw.eb.st(st.this.new RunnableC0297st(3), 9000L);
            }
        }, this.ix);
    }

    public void eb() {
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.vp.st.5
            @Override // java.lang.Runnable
            public void run() {
                if (st.this.k) {
                    com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- complete回调进来，已经destroy, 直接return");
                    return;
                }
                if (st.this.mi != null || st.this.lg) {
                    StringBuilder sb = new StringBuilder("--==-- complete回调进来，已经有响应(");
                    sb.append(st.this.mi != null);
                    sb.append(")或已经给出开发者回调(");
                    sb.append(st.this.lg);
                    sb.append("), 直接return");
                    com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", sb.toString());
                    return;
                }
                if (st.this.k() && !st.this.dm) {
                    com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- complete回调进来，若CSJ代码位开启show强校验，穿山甲未回调onRewardArrived给M客户端，则M客户端不会主动调用M服务端激励回调，且M客户端直接回调媒体客户端false");
                    if (st.this.f == null || st.this.lg) {
                        return;
                    }
                    com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调兜底进来，给开发者verify回调");
                    st.this.lg = true;
                    st.this.f.st(new com.byazt.ucq.st() { // from class: com.byazt.vp.st.5.1
                        @Override // com.byazt.ucq.st
                        public float ix() {
                            if (st.this.t != null) {
                                return st.this.t.dw();
                            }
                            return 0.0f;
                        }

                        @Override // com.byazt.ucq.st
                        @DungeonFlag
                        public Map<String, Object> k() {
                            HashMap hashMap = new HashMap();
                            hashMap.put(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY, Boolean.FALSE);
                            hashMap.put("transId", st.this.e);
                            hashMap.put("reason", 0);
                            hashMap.put("gromoreExtra", (st.this.t == null || st.this.t.y() == null) ? "" : st.this.t.y().get("gromoreExtra"));
                            hashMap.put("errorCode", -10003);
                            hashMap.put(MediationConstant.KEY_ERROR_MSG, "视频播放完成 ，但ADN 未回调rewardVerify结果");
                            com.byazt.rc.l st = ax.st(st.this.t, st.this.ax, true);
                            hashMap.put(MediationConstant.KEY_ADN_NAME, st != null ? st.sl() : "");
                            hashMap.put("ecpm", st != null ? st.t() : "");
                            return hashMap;
                        }

                        @Override // com.byazt.ucq.st
                        public String l() {
                            return st.this.t != null ? st.this.t.c() : "";
                        }

                        @Override // com.byazt.ucq.st
                        public boolean st() {
                            return false;
                        }
                    });
                    return;
                }
                if (st.this.re == -1) {
                    com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- complete回调进来，先进来发起请求");
                    st.this.re = SystemClock.elapsedRealtime();
                    if (st.this.m) {
                        st.this.mi();
                        return;
                    } else {
                        com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- complete回调进来准备请求，但是不能重试");
                        return;
                    }
                }
                if (SystemClock.elapsedRealtime() - st.this.re > ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                    com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- complete回调进来，后进来但大于2s，发起请求");
                    if (st.this.m) {
                        st.this.mi();
                    } else {
                        com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- complete回调进来准备请求，但是不能重试");
                    }
                }
            }
        });
    }

    public void ix() {
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.vp.st.2
            @Override // java.lang.Runnable
            public void run() {
                st.this.eb = true;
            }
        });
    }

    public boolean k() {
        l lVar = this.ax;
        if (lVar != null && lVar.z() != null) {
            Map<String, Object> z = this.ax.z();
            if (!st(z.get("isPangle"))) {
                return false;
            }
            Object obj = z.get("isRDEnable");
            if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public void l() {
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.vp.st.3
            @Override // java.lang.Runnable
            public void run() {
                st.this.k = true;
            }
        });
    }

    public boolean st() {
        boolean z = this.l == 1;
        com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- 判断是否开启了M服务端激励验证： ".concat(String.valueOf(z)));
        return z;
    }

    public void st(com.byazt.wf.ix ixVar, l lVar) {
        this.ek = System.currentTimeMillis();
        this.t = ixVar;
        this.ax = lVar;
        if (k()) {
            com.byazt.orw.ix.ix("GROMORE_SS_REWARD_VERIFY", "onAdnAdShow:开启了show强校验，先不进行15s逻辑->startPreRequest");
        } else {
            re();
        }
    }

    public boolean st(Object obj) {
        if (MediationConstant.ADN_PANGLE.equals(this.ax.ds())) {
            return true;
        }
        return (obj instanceof Boolean) && ((Boolean) obj).booleanValue();
    }

    public void st(com.byazt.ucq.st stVar, l lVar) {
        if (k() && stVar != null && !stVar.st()) {
            HashMap hashMap = new HashMap();
            hashMap.put("errorCode", Integer.valueOf(BasePayActivity.PAY_STATUS_UNKNOWN));
            hashMap.put(MediationConstant.KEY_ERROR_MSG, "ADN 回调 rewardVerify:false");
            com.byazt.ucq.st st = sl.st(this.t, stVar, lVar, hashMap);
            ix ixVar = this.f;
            if (ixVar == null || this.lg) {
                return;
            }
            this.lg = true;
            ixVar.st(st);
            return;
        }
        com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.vp.st.4
            @Override // java.lang.Runnable
            public void run() {
                if (st.this.k) {
                    com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来，已经destroy, 直接return");
                    return;
                }
                st.this.dm = true;
                if (st.this.mi != null) {
                    if (st.this.f == null || st.this.lg) {
                        return;
                    }
                    com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来，已经有结果，直接给开发者回调");
                    st.this.lg = true;
                    st.this.f.st(st.this.mi);
                    return;
                }
                if (st.this.re == -1) {
                    com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来，先进来发起请求");
                    st.this.re = SystemClock.elapsedRealtime();
                    if (st.this.m) {
                        st.this.mi();
                    } else {
                        com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来准备请求，但是不能重试");
                    }
                } else if (SystemClock.elapsedRealtime() - st.this.re > ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                    com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来，后进来但大于2s，发起请求");
                    if (st.this.m) {
                        st.this.mi();
                    } else {
                        com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来准备请求，但是不能重试");
                    }
                }
                com.byazt.orw.eb.st(new Runnable() { // from class: com.byazt.vp.st.4.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (st.this.k) {
                            com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调兜底进来，已经destroy了, 直接return");
                        } else {
                            if (st.this.f == null || st.this.lg) {
                                return;
                            }
                            com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调兜底进来，给开发者verify回调");
                            st.this.lg = true;
                            st.this.f.st(st.this.mi != null ? st.this.mi : st.this.iy);
                        }
                    }
                }, 3000L);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    public void st(com.byazt.kf.ix ixVar, boolean z, long j) {
        if (this.k) {
            return;
        }
        if (ixVar == null) {
            com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify netResponse is null");
            st(-1, "response is null", z);
            return;
        }
        int ix2 = ixVar.ix();
        if (y.st(ixVar)) {
            String st = y.st(ixVar.v());
            if (TextUtils.isEmpty(st)) {
                com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify data v4 is null");
                st(ix2, "data is empty", z);
                return;
            }
            try {
                this.v = 20000;
                st(new JSONObject(st), z, j);
                return;
            } catch (Throwable th) {
                com.byazt.hd.ax.st(th);
                this.v = 1;
                st(-1, th.getMessage(), z);
                return;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject(ixVar.eb());
            int optInt = jSONObject.optInt("cypher", -1);
            String optString = jSONObject.optString("message");
            this.v = jSONObject.optInt("code");
            this.sl = jSONObject.optString(SocialConstants.PARAM_APP_DESC);
            int i = this.v;
            if (i == 50001) {
                this.m = true;
                com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify code: 50001，请求媒体服务端失败，需要重试");
                st(this.v, this.sl, z);
                return;
            }
            if (i != 0 && i != 20000) {
                this.m = false;
                com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify code: " + this.v + ", msg: " + this.sl + "，不能再重试");
                st(this.v, this.sl, z);
                return;
            }
            if (optInt < 0 || TextUtils.isEmpty(optString)) {
                com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify cypher error or message is null");
                st(ix2, "message is null", z);
                return;
            }
            JSONObject jSONObject2 = null;
            if (optInt == 2) {
                String st2 = y.st(optString);
                if (!TextUtils.isEmpty(st2)) {
                    jSONObject2 = new JSONObject(st2);
                }
            } else if (optInt == 1) {
                String ix3 = com.byazt.ys.st.ix(optString, com.byazt.ys.ix.st());
                if (!TextUtils.isEmpty(ix3)) {
                    jSONObject2 = new JSONObject(ix3);
                }
            } else if (optInt == 0) {
                jSONObject2 = new JSONObject(optString);
            }
            st(jSONObject2, z, j);
        } catch (Throwable th2) {
            st(-1, th2.getMessage(), z);
        }
    }

    @DungeonFlag
    private void st(JSONObject jSONObject, boolean z, long j) {
        long currentTimeMillis = System.currentTimeMillis() - j;
        if (jSONObject == null) {
            com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify data is null");
            st(-1, "data is null", z);
            return;
        }
        com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- data: " + jSONObject.toString());
        final boolean optBoolean = jSONObject.optBoolean("is_verify");
        final int optInt = jSONObject.optInt("reason");
        final String optString = jSONObject.optString(MediationConstant.REWARD_NAME);
        final int optInt2 = jSONObject.optInt(MediationConstant.REWARD_AMOUNT);
        this.mi = new com.byazt.ucq.st() { // from class: com.byazt.vp.st.6
            @Override // com.byazt.ucq.st
            public float ix() {
                return optInt2;
            }

            @Override // com.byazt.ucq.st
            @DungeonFlag
            public Map<String, Object> k() {
                HashMap hashMap = new HashMap();
                hashMap.put(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY, Boolean.TRUE);
                hashMap.put("transId", st.this.e);
                hashMap.put("reason", Integer.valueOf(optInt));
                hashMap.put("gromoreExtra", (st.this.t == null || st.this.t.y() == null) ? "" : st.this.t.y().get("gromoreExtra"));
                hashMap.put("errorCode", Integer.valueOf(st.this.v));
                hashMap.put(MediationConstant.KEY_ERROR_MSG, st.this.sl);
                com.byazt.rc.l st = ax.st(st.this.t, st.this.ax, true);
                hashMap.put(MediationConstant.KEY_ADN_NAME, st != null ? st.sl() : "");
                hashMap.put("ecpm", st != null ? st.t() : "");
                return hashMap;
            }

            @Override // com.byazt.ucq.st
            public String l() {
                return optString;
            }

            @Override // com.byazt.ucq.st
            public boolean st() {
                return optBoolean;
            }
        };
        if (this.dm && this.f != null && !this.lg) {
            com.byazt.orw.ix.st("GROMORE_SS_REWARD_VERIFY", "--==-- verify接口请求回来，给开发者verify回调");
            this.lg = true;
            this.f.st(this.mi);
        }
        st(z, currentTimeMillis);
    }

    private void st(boolean z, long j) {
        qj.st(z ? "v4Enc_reward" : "v2Enc_reward", true, j, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void st(int i, String str, boolean z) {
        qj.st(z ? "v4Enc_reward" : "v2Enc_reward", false, 0L, "code = " + i + "，msg = " + str);
    }

    @DungeonFlag
    private String st(boolean z) {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_version", com.byazt.esl.ix.ix());
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, com.byazt.esl.ix.k());
            jSONObject.put(com.alipay.sdk.cons.b.b, com.byazt.esl.ix.st);
            jSONObject.put("try_value", this.st.getAndIncrement());
            jSONObject.put("network", x.eb());
            jSONObject.put("play_start_ts", this.ek);
            jSONObject.put("play_end_ts", System.currentTimeMillis());
            com.byazt.wf.ix ixVar = this.t;
            jSONObject.put(SocializeConstants.TENCENT_UID, ixVar != null ? ixVar.qj() : "");
            if (TextUtils.isEmpty(this.e)) {
                str = UUID.randomUUID().toString();
                this.e = str;
            } else {
                str = this.e;
            }
            jSONObject.put("trans_id", str);
            com.byazt.wf.ix ixVar2 = this.t;
            jSONObject.put("link_id", ixVar2 != null ? ixVar2.st() : "");
            com.byazt.wf.ix ixVar3 = this.t;
            jSONObject.put(MediationConstant.KEY_GM_PRIME_RIT, ixVar3 != null ? ixVar3.q() : "");
            l lVar = this.ax;
            jSONObject.put("adn_rit", lVar != null ? lVar.oy() : "");
            com.byazt.wf.ix ixVar4 = this.t;
            jSONObject.put(MediationConstant.REWARD_NAME, ixVar4 != null ? ixVar4.c() : "");
            com.byazt.wf.ix ixVar5 = this.t;
            jSONObject.put(MediationConstant.REWARD_AMOUNT, ixVar5 != null ? ixVar5.dw() : 0);
            jSONObject.putOpt("rs_info", dm());
            com.byazt.wf.ix ixVar6 = this.t;
            jSONObject.put("media_extra", (ixVar6 == null || ixVar6.y() == null) ? "" : this.t.y().get("gromoreExtra"));
            com.byazt.wf.ix ixVar7 = this.t;
            if (ixVar7 != null && ixVar7.g() != null) {
                jSONObject.put("scenario_id", this.t.g());
            }
            com.byazt.rc.l st = ax.st(this.t, this.ax, true);
            jSONObject.put(MediationConstant.EXTRA_ADN_NAME, st != null ? st.sl() : "");
            jSONObject.put("ecpm", st != null ? st.t() : "");
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        if (z) {
            return jSONObject.toString();
        }
        return y.st(jSONObject).toString();
    }

    public void st(ix ixVar) {
        this.f = ixVar;
    }
}
