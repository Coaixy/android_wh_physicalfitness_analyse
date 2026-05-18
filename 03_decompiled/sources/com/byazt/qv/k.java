package com.byazt.qv;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.hd.ax;
import com.byazt.iv.uh;
import com.byazt.o.re;
import com.byazt.pw.BaseConstants;
import com.byazt.qkd.dm;
import com.byazt.qkd.e;
import com.byazt.qkd.eb;
import com.byazt.qkd.ek;
import com.byazt.qkd.iy;
import com.byazt.qkd.lg;
import com.byazt.qkd.m;
import com.byazt.qkd.mi;
import com.byazt.qkd.sl;
import com.byazt.qkd.t;
import com.byazt.qkd.v;
import com.byazt.tmb.q;
import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import java.util.Collections;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public static final Map<com.byazt.sy.st, iy> st = Collections.synchronizedMap(new WeakHashMap());

    public static void eb(final com.byazt.sy.st stVar, final iy.st stVar2) {
        l.st().st(new Runnable() { // from class: com.byazt.qv.k.11
            @Override // java.lang.Runnable
            public void run() {
                iy.st stVar3;
                if (com.byazt.sy.st.this == null || (stVar3 = stVar2) == null) {
                    return;
                }
                if (stVar3.sl() <= 0) {
                    ax.st("VideoEventManager", "Cancel log report when buffer count is 0");
                    return;
                }
                iy iyVar = (iy) k.st.get(com.byazt.sy.st.this);
                if (iyVar == null) {
                    return;
                }
                re k = iyVar.k();
                zw eb = iyVar.eb();
                if (k == null || eb == null) {
                    return;
                }
                long k2 = stVar2.k();
                if (k2 <= 0) {
                    return;
                }
                com.byazt.qkd.ax axVar = new com.byazt.qkd.ax();
                axVar.st(stVar2.l());
                axVar.ix(k2);
                axVar.st(stVar2.sl());
                JSONObject st2 = k.st(k, iyVar.ix(), iyVar.l(), k.getPlayerType(), eb, SystemClock.elapsedRealtime() - iyVar.st());
                k.st(st2, k.getExtra("EXTRA_PLAY_ACTION"));
                com.byazt.qkd.ix ixVar = new com.byazt.qkd.ix(eb, uh.ix(eb), st2, axVar);
                ixVar.st(stVar2.t());
                k.ix(ixVar, "play_buffer");
            }
        });
    }

    public static void k(com.byazt.qkd.ix<m> ixVar) {
        ix(ixVar, "load_video_cancel");
    }

    public static void l(com.byazt.qkd.ix<v> ixVar) {
        ix(ixVar, "load_video_error");
    }

    private static boolean eb(com.byazt.qkd.ix ixVar) {
        zw st2;
        com.byazt.cy.ix tf;
        if (ixVar == null || !ixVar.eb() || (st2 = ixVar.st()) == null || (tf = st2.tf()) == null) {
            return false;
        }
        String i = tf.i();
        if (TextUtils.isEmpty(i)) {
            return false;
        }
        try {
            JSONArray jSONArray = new JSONArray(i);
            int length = jSONArray.length();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            for (int i2 = 0; i2 < length; i2++) {
                String optString = jSONArray.getJSONObject(i2).optString("name");
                if ("content_did".equalsIgnoreCase(optString)) {
                    z = true;
                } else if ("content_utmsource".equalsIgnoreCase(optString)) {
                    z2 = true;
                } else if ("content_sdk_version".equalsIgnoreCase(optString)) {
                    z3 = true;
                }
            }
            return z && z2 && z3;
        } catch (JSONException e) {
            e.getMessage();
            return false;
        }
    }

    public static void k(final com.byazt.sy.st stVar, final iy.st stVar2) {
        l.st().st(new Runnable() { // from class: com.byazt.qv.k.10
            @Override // java.lang.Runnable
            public void run() {
                iy.st stVar3;
                com.byazt.sy.st stVar4 = com.byazt.sy.st.this;
                if (stVar4 == null || (stVar3 = stVar2) == null) {
                    return;
                }
                k.eb(stVar4, stVar3);
                iy iyVar = (iy) k.st.get(com.byazt.sy.st.this);
                if (iyVar == null) {
                    return;
                }
                re k = iyVar.k();
                zw eb = iyVar.eb();
                if (k == null || eb == null) {
                    return;
                }
                long ix = stVar2.ix();
                long k2 = stVar2.k();
                if (k2 <= 0) {
                    return;
                }
                mi miVar = new mi();
                miVar.ix(stVar2.l());
                miVar.st(k2);
                miVar.st(stVar2.v());
                JSONObject st2 = k.st(k, iyVar.ix(), iyVar.l(), k.getPlayerType(), eb, SystemClock.elapsedRealtime() - iyVar.st());
                k.st(st2, k.getExtra("EXTRA_PLAY_ACTION"));
                com.byazt.qkd.ix ixVar = new com.byazt.qkd.ix(eb, uh.ix(eb), st2, miVar);
                ixVar.st(stVar2.t());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", ix);
                    jSONObject.put("percent", stVar2.lg());
                    com.byazt.ad.ax.st(ix, eb, k);
                    k.ix(ixVar, k.ix(eb, "feed_over"), jSONObject);
                } catch (JSONException e) {
                    ax.st(e);
                }
                k.st.remove(com.byazt.sy.st.this);
            }
        });
    }

    public static void l(final com.byazt.sy.st stVar, final iy.st stVar2) {
        l.st().st(new Runnable() { // from class: com.byazt.qv.k.8
            @Override // java.lang.Runnable
            public void run() {
                iy iyVar;
                if (com.byazt.sy.st.this == null || stVar2 == null || (iyVar = (iy) k.st.get(com.byazt.sy.st.this)) == null) {
                    return;
                }
                re k = iyVar.k();
                zw eb = iyVar.eb();
                if (k == null || eb == null) {
                    return;
                }
                long ix = stVar2.ix();
                long k2 = stVar2.k();
                com.byazt.qkd.l lVar = new com.byazt.qkd.l();
                lVar.l(stVar2.l());
                lVar.k(k2);
                lVar.ix(stVar2.mi());
                lVar.l(stVar2.dm());
                lVar.ix(com.byazt.nf.m.st(eb.xe()).getCachedSize(k));
                lVar.st(ix);
                lVar.st(stVar2.lg());
                JSONObject st2 = k.st(k, iyVar.ix(), iyVar.l(), k.getPlayerType(), eb, SystemClock.elapsedRealtime() - iyVar.st());
                k.st(st2, k.getExtra("EXTRA_PLAY_START"));
                com.byazt.qkd.ix ixVar = new com.byazt.qkd.ix(eb, uh.ix(eb), st2, lVar);
                ixVar.st(stVar2.t());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", ix);
                    jSONObject.put("percent", stVar2.lg());
                    k.ix(ixVar, "endcard_skip", jSONObject);
                } catch (JSONException e) {
                    ax.st(e);
                }
                l.st().st(new Runnable() { // from class: com.byazt.qv.k.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        k.st.remove(com.byazt.sy.st.this);
                    }
                }, 1000L);
            }
        });
    }

    public static void ix(com.byazt.qkd.ix<t> ixVar) {
        ix(ixVar, "load_video_success");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String k(re reVar) {
        return new File(reVar.getCacheParentDir(), reVar.getFileNameKey()).getAbsolutePath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long l(re reVar) {
        if (reVar == null) {
            return 0L;
        }
        com.byazt.us.mi videoH265 = reVar.isH265() ? reVar.getVideoH265() : reVar.getVideoH264();
        if (videoH265 != null) {
            return Double.valueOf(videoH265.getVideo_duration() * 1000.0d).longValue();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String ix(zw zwVar, String str) {
        if (zwVar == null || !uh.dm(zwVar) || !uh.lg(zwVar)) {
            return str;
        }
        str.hashCode();
        switch (str) {
        }
        return str;
    }

    public static JSONObject st(re reVar, String str, int i, int i2, zw zwVar, long j) {
        com.byazt.us.mi videoH264;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("session_id", str);
            }
            if (i > 0) {
                jSONObject.put("play_type", String.valueOf(i));
            }
            if (com.byazt.nf.v.st(zwVar)) {
                jSONObject.put("is_audio", 1);
            }
            if (reVar != null) {
                if (com.byazt.sqp.st.st(zwVar)) {
                    jSONObject.put("codec", zwVar.iy());
                    videoH264 = null;
                } else if (reVar.isH265()) {
                    videoH264 = reVar.getVideoH265();
                    jSONObject.put("codec", "h265");
                } else {
                    videoH264 = reVar.getVideoH264();
                }
                if (videoH264 != null) {
                    jSONObject.put("video_resolution", videoH264.getResolution());
                    jSONObject.put("video_size", Long.valueOf(videoH264.getSize()));
                    String video_url = videoH264.getVideo_url();
                    jSONObject.put("video_url", video_url);
                    jSONObject.put("is_expired", uh.ax(video_url));
                    jSONObject.put("send_duration", Math.floor(System.currentTimeMillis() - (uh.ek(zwVar) * 1000.0d)));
                    jSONObject.put("start_duration", j);
                    jSONObject.put("player_type", i2);
                    jSONObject.put("play_speed_ratio", videoH264.getPlay_speed_ratio());
                    if (videoH264.getStart() > 0.0d) {
                        jSONObject.put("start", videoH264.getStart());
                    }
                }
            }
            if (zwVar != null) {
                jSONObject.put("dynamic_join_type", zwVar.ik());
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static void ix(final com.byazt.sy.st stVar, final iy.st stVar2) {
        l.st().st(new Runnable() { // from class: com.byazt.qv.k.6
            @Override // java.lang.Runnable
            public void run() {
                iy iyVar;
                if (com.byazt.sy.st.this == null || stVar2 == null || (iyVar = (iy) k.st.get(com.byazt.sy.st.this)) == null) {
                    return;
                }
                re k = iyVar.k();
                zw eb = iyVar.eb();
                if (k == null || eb == null) {
                    return;
                }
                long ix = stVar2.ix();
                long k2 = stVar2.k();
                if (k2 <= 0 || ix <= 0) {
                    return;
                }
                com.byazt.qkd.re reVar = new com.byazt.qkd.re();
                reVar.st(stVar2.l());
                reVar.ix(k2);
                JSONObject st2 = k.st(k, iyVar.ix(), iyVar.l(), k.getPlayerType(), eb, SystemClock.elapsedRealtime() - iyVar.st());
                k.st(st2, k.getExtra("EXTRA_PLAY_ACTION"));
                com.byazt.qkd.ix ixVar = new com.byazt.qkd.ix(eb, uh.ix(eb), st2, reVar);
                ixVar.st(stVar2.t());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", ix);
                    jSONObject.put("percent", stVar2.lg());
                    k.ix(ixVar, "feed_continue", jSONObject);
                } catch (JSONException e) {
                    ax.st(e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(com.byazt.qkd.ix ixVar, String str) {
        ix(ixVar, str, (JSONObject) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(final com.byazt.qkd.ix ixVar, String str, JSONObject jSONObject) {
        if (ixVar == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (ixVar.eb() && !TextUtils.isEmpty(ixVar.ix()) && !eb(ixVar)) {
            String ix = ixVar.ix();
            ix.hashCode();
            switch (ix) {
                case "stream":
                case "embeded_ad":
                case "draw_ad":
                    str = "customer_".concat(String.valueOf(str));
                    break;
            }
        }
        ix.st(str, ixVar.st());
        com.byazt.zc.k.st(ixVar.st(), ixVar.ix(), str, jSONObject, new com.byazt.ao.st() { // from class: com.byazt.qv.k.2
            @Override // com.byazt.ao.st
            public void st(JSONObject jSONObject2) throws JSONException {
                JSONObject l = com.byazt.qkd.ix.this.l();
                if (com.byazt.qkd.ix.this.k() != null) {
                    com.byazt.qkd.ix.this.k().a_(l);
                }
                jSONObject2.put(BaseConstants.EVENT_LABEL_AD_EXTRA_DATA, l.toString());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(final zw zwVar, final re reVar, final iy.st stVar) {
        com.byazt.vl.ax.st().ix(new com.byazt.lvb.st() { // from class: com.byazt.qv.k.3
            @Override // com.byazt.lvb.st
            public com.byazt.ir.st st() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("service_duration", k.l(re.this));
                jSONObject.put("player_duration", stVar.k());
                jSONObject.put("cache_path_type", com.byazt.nf.m.k());
                jSONObject.put("url", re.this.getUrl());
                jSONObject.put("path", k.k(re.this));
                jSONObject.put("player_type", re.this.getPlayerType());
                return com.byazt.ir.ix.ix().st("pangle_video_play_state").st(uh.v(zwVar)).ix(jSONObject.toString());
            }
        }, "pangle_video_play_state");
    }

    public static synchronized re ix(com.byazt.sy.st stVar) {
        synchronized (k.class) {
            if (stVar == null) {
                return null;
            }
            iy iyVar = st.get(stVar);
            if (iyVar == null) {
                return null;
            }
            return iyVar.k();
        }
    }

    public static void st(com.byazt.qkd.ix<sl> ixVar) {
        ix(ixVar, "load_video_start");
    }

    public static int st(zw zwVar, re reVar, long j) {
        int xe = zwVar.xe();
        com.byazt.us.st st2 = com.byazt.nf.m.st(xe);
        if (xe != 0) {
            if (xe == 1) {
                return st2.isVideoCached(reVar) ? 1 : 2;
            }
            return 3;
        }
        boolean isPreloadAll = reVar.isPreloadAll();
        int preloadSize = reVar.getPreloadSize();
        long videoSize = reVar.getVideoSize();
        if (isPreloadAll) {
            preloadSize = (int) videoSize;
        }
        int pitayaCacheSize = reVar.getPitayaCacheSize();
        if (pitayaCacheSize > 0) {
            preloadSize = pitayaCacheSize;
        }
        boolean z = j >= ((long) preloadSize);
        boolean z2 = j >= videoSize;
        if (j == 0) {
            return 2;
        }
        if (z2) {
            return 4;
        }
        return (!z || preloadSize == 0) ? 1 : 5;
    }

    public static String st() {
        return UUID.randomUUID().toString();
    }

    public static void st(final zw zwVar, final com.byazt.sy.st stVar, final re reVar, final boolean z, final String str) {
        l.st().st(new Runnable() { // from class: com.byazt.qv.k.1
            @Override // java.lang.Runnable
            public void run() {
                zw zwVar2 = zw.this;
                if (zwVar2 == null || stVar == null || reVar == null) {
                    return;
                }
                long cachedSize = com.byazt.nf.m.st(zwVar2.xe()).getCachedSize(reVar);
                int st2 = k.st(zw.this, reVar, cachedSize);
                k.st.put(stVar, new iy(SystemClock.elapsedRealtime(), str, st2, reVar, zw.this));
                e eVar = new e();
                if (cachedSize > 0) {
                    eVar.st(cachedSize);
                }
                eVar.st(z);
                com.byazt.ad.ax.st(st2, cachedSize, zw.this, reVar);
                re reVar2 = reVar;
                JSONObject st3 = k.st(reVar2, str, st2, reVar2.getPlayerType(), zw.this, 0L);
                k.st(st3, reVar.getExtra("EXTRA_PLAY_START"));
                com.byazt.qkd.ix ixVar = new com.byazt.qkd.ix(zw.this, uh.ix(zw.this), st3, eVar);
                ixVar.st(reVar.getPlayerType() == -1);
                k.ix(ixVar, "play_start");
            }
        });
    }

    public static void st(final com.byazt.sy.st stVar, final iy.st stVar2) {
        l.st().st(new Runnable() { // from class: com.byazt.qv.k.4
            @Override // java.lang.Runnable
            public void run() {
                iy iyVar;
                if (com.byazt.sy.st.this == null || stVar2 == null || (iyVar = (iy) k.st.get(com.byazt.sy.st.this)) == null) {
                    return;
                }
                re k = iyVar.k();
                zw eb = iyVar.eb();
                if (k == null || eb == null) {
                    return;
                }
                if (!com.byazt.nf.v.st(eb) || q.ix(eb)) {
                    if (!stVar2.t()) {
                        k.ix(eb, k, stVar2);
                    }
                    lg lgVar = new lg();
                    lgVar.ix(stVar2.ax() ? 1 : 0);
                    lgVar.st(stVar2.ek() ? 1 : 0);
                    lgVar.ix(com.byazt.nf.m.st(eb.xe()).getCachedSize(k));
                    long elapsedRealtime = SystemClock.elapsedRealtime() - iyVar.st();
                    lgVar.st(elapsedRealtime);
                    JSONObject st2 = k.st(k, iyVar.ix(), iyVar.l(), k.getPlayerType(), eb, elapsedRealtime);
                    k.st(st2, k.getExtra("EXTRA_PLAY_START"));
                    com.byazt.qkd.ix ixVar = new com.byazt.qkd.ix(eb, uh.ix(eb), st2, lgVar);
                    ixVar.st(stVar2.t());
                    k.ix(ixVar, k.ix(eb, "feed_play"));
                }
            }
        });
    }

    public static String st(com.byazt.sy.st stVar) {
        iy iyVar;
        if (stVar == null || (iyVar = st.get(stVar)) == null) {
            return "empty";
        }
        String ix = iyVar.ix();
        return TextUtils.isEmpty(ix) ? "empty" : ix;
    }

    public static void st(final com.byazt.sy.st stVar, final iy.st stVar2, final int i) {
        l.st().st(new Runnable() { // from class: com.byazt.qv.k.5
            @Override // java.lang.Runnable
            public void run() {
                iy iyVar;
                if (com.byazt.sy.st.this == null || stVar2 == null || (iyVar = (iy) k.st.get(com.byazt.sy.st.this)) == null) {
                    return;
                }
                re k = iyVar.k();
                zw eb = iyVar.eb();
                if (k == null || eb == null) {
                    return;
                }
                long ix = stVar2.ix();
                long k2 = stVar2.k();
                if (k2 <= 0 || ix <= 0) {
                    return;
                }
                dm dmVar = new dm();
                dmVar.st(stVar2.l());
                dmVar.ix(k2);
                dmVar.st(i);
                dmVar.st(stVar2.e());
                JSONObject st2 = k.st(k, iyVar.ix(), iyVar.l(), k.getPlayerType(), eb, SystemClock.elapsedRealtime() - iyVar.st());
                k.st(st2, k.getExtra("EXTRA_PLAY_ACTION"));
                com.byazt.qkd.ix ixVar = new com.byazt.qkd.ix(eb, uh.ix(eb), st2, dmVar);
                ixVar.st(stVar2.t());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", ix);
                    jSONObject.put("percent", stVar2.lg());
                    k.ix(ixVar, "feed_pause", jSONObject);
                } catch (JSONException e) {
                    ax.st(e);
                }
            }
        });
    }

    public static void st(final com.byazt.sy.st stVar, final iy.st stVar2, final String str, final int i, final boolean z) {
        l.st().st(new Runnable() { // from class: com.byazt.qv.k.7
            @Override // java.lang.Runnable
            public void run() {
                iy iyVar;
                if (com.byazt.sy.st.this == null || stVar2 == null || (iyVar = (iy) k.st.get(com.byazt.sy.st.this)) == null) {
                    return;
                }
                re k = iyVar.k();
                zw eb = iyVar.eb();
                if (k == null || eb == null) {
                    return;
                }
                long ix = stVar2.ix();
                long k2 = stVar2.k();
                if (k2 < 0) {
                    return;
                }
                ek ekVar = new ek();
                ekVar.l(stVar2.l());
                ekVar.k(k2);
                ekVar.l(stVar2.eb());
                ekVar.k(stVar2.re());
                ekVar.ix(i);
                ekVar.ix(com.byazt.nf.m.st(eb.xe()).getCachedSize(k));
                ekVar.st(str);
                JSONArray st2 = stVar2.st();
                if (st2 != null) {
                    ekVar.st(st2);
                }
                ekVar.st(ix);
                ekVar.st(stVar2.lg());
                ekVar.st(z);
                JSONObject st3 = k.st(k, iyVar.ix(), iyVar.l(), k.getPlayerType(), eb, SystemClock.elapsedRealtime() - iyVar.st());
                k.st(st3, k.getExtra("EXTRA_PLAY_START"));
                com.byazt.qkd.ix ixVar = new com.byazt.qkd.ix(eb, uh.ix(eb), st3, ekVar);
                ixVar.st(stVar2.t());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", ix);
                    jSONObject.put("percent", stVar2.lg());
                    k.ix(ixVar, "play_error", jSONObject);
                } catch (JSONException e) {
                    ax.st(e);
                }
                l.st().st(new Runnable() { // from class: com.byazt.qv.k.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        k.st.remove(com.byazt.sy.st.this);
                    }
                }, 1000L);
            }
        });
    }

    public static void st(final com.byazt.sy.st stVar, final iy.st stVar2, final Map<String, Object> map, final int i) {
        l.st().st(new Runnable() { // from class: com.byazt.qv.k.9
            @Override // java.lang.Runnable
            public void run() {
                iy iyVar;
                if (com.byazt.sy.st.this == null || stVar2 == null || (iyVar = (iy) k.st.get(com.byazt.sy.st.this)) == null) {
                    return;
                }
                re k = iyVar.k();
                zw eb = iyVar.eb();
                if (k == null || eb == null) {
                    return;
                }
                long ix = stVar2.ix();
                long k2 = stVar2.k();
                if (k2 <= 0) {
                    return;
                }
                eb ebVar = new eb();
                ebVar.ix(stVar2.l());
                ebVar.st(k2);
                ebVar.ix(stVar2.m());
                ebVar.l(stVar2.v());
                ebVar.st(i);
                JSONObject st2 = k.st(k, iyVar.ix(), iyVar.l(), k.getPlayerType(), eb, SystemClock.elapsedRealtime() - iyVar.st());
                k.st(st2, map);
                com.byazt.qkd.ix ixVar = new com.byazt.qkd.ix(eb, uh.ix(eb), st2, ebVar);
                ixVar.st(stVar2.t());
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("duration", ix);
                    jSONObject.put("percent", stVar2.lg());
                    com.byazt.ad.ax.st(ix, eb, k);
                    k.ix(ixVar, k.ix(eb, "feed_break"), jSONObject);
                } catch (JSONException e) {
                    ax.st(e);
                }
                k.st.remove(com.byazt.sy.st.this);
            }
        });
    }

    public static void st(JSONObject jSONObject, Object obj) {
        if (jSONObject == null) {
            return;
        }
        Map map = null;
        try {
            if (obj instanceof Map) {
                map = (Map) obj;
            }
        } catch (Exception unused) {
        }
        if (map != null) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            } catch (JSONException e) {
                ax.st(e);
            }
        }
    }
}
