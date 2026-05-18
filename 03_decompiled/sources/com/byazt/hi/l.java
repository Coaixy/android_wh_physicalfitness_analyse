package com.byazt.hi;

import android.os.SystemClock;
import android.text.TextUtils;
import com.byazt.ad.dm;
import com.byazt.ad.lg;
import com.byazt.ad.v;
import com.byazt.hd.ax;
import com.byazt.hv.jf;
import com.byazt.hv.y;
import com.byazt.iv.uh;
import com.byazt.nf.mi;
import com.byazt.o.re;
import com.byazt.qkd.m;
import com.byazt.qkd.t;
import com.byazt.qv.k;
import com.byazt.tmb.zw;
import com.byazt.us.ek;
import com.byazt.us.sl;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 142, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class l {
    public static volatile sl ix;
    public static volatile sl st;

    private static boolean ix(int i) {
        return i == 8 || i == 7;
    }

    private static void k(final re reVar, final sl.st stVar, final zw zwVar) {
        reVar.setConnectTimeOutMills(6000);
        reVar.setReadTimeOutMills(6000);
        reVar.setWriteTimeOutMills(6000);
        if (zwVar != null) {
            if (com.byazt.sqp.st.st(zwVar)) {
                return;
            }
            if (reVar.getPitayaCode() == 400) {
                l(reVar, zwVar);
                return;
            }
            ix(reVar, zwVar);
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        sl.st stVar2 = new sl.st() { // from class: com.byazt.hi.l.3
            @Override // com.byazt.us.sl.st
            public void cancel(ek ekVar, int i) {
                sl.st stVar3 = sl.st.this;
                if (stVar3 != null) {
                    stVar3.onVideoPreloadSuccess(ekVar, i);
                }
                zw zwVar2 = zwVar;
                if (zwVar2 != null) {
                    l.l(reVar, zwVar2);
                }
                ax.st("VideoPreloadUtils", "pit cancel: ", reVar.getFileNameKey());
            }

            @Override // com.byazt.us.sl.st
            public void onVideoPreloadFail(ek ekVar, int i, String str) {
                sl.st stVar3 = sl.st.this;
                if (stVar3 != null) {
                    stVar3.onVideoPreloadFail(ekVar, i, str);
                }
                if (zwVar != null) {
                    l.ix(reVar, zwVar, SystemClock.elapsedRealtime() - elapsedRealtime, i, str);
                }
                ax.st("VideoPreloadUtils", "pit onVideoPreloadFail: ", reVar.getFileNameKey());
            }

            @Override // com.byazt.us.sl.st
            public void onVideoPreloadSuccess(ek ekVar, int i) {
                sl.st stVar3 = sl.st.this;
                if (stVar3 != null) {
                    stVar3.onVideoPreloadSuccess(ekVar, i);
                }
                if (zwVar != null) {
                    l.st(reVar, zwVar, SystemClock.elapsedRealtime() - elapsedRealtime);
                }
                ax.st("VideoPreloadUtils", "pit onVideoPreloadSuccess: ", reVar.getFileNameKey());
            }
        };
        try {
            reVar.getPlayerType();
            ix(reVar).execVideoPreload(jf.getContext(), reVar, stVar2);
        } catch (Exception e) {
            if (stVar != null) {
                ax.st("VideoPreloadUtils", "pit exception onVideoPreloadFail: ", reVar.getFileNameKey());
                stVar.onVideoPreloadFail(reVar, -1, e.getMessage());
            }
            if (zwVar != null) {
                ix(reVar, zwVar, SystemClock.elapsedRealtime() - elapsedRealtime, -1, e.getMessage());
            }
            ax.st(e);
        }
    }

    private static boolean l(re reVar) {
        return true;
    }

    private static boolean st(int i) {
        return i == 3 || i == 4;
    }

    private static sl ix(re reVar) {
        if (reVar.getPlayerType() == 1) {
            if (ix == null) {
                synchronized (l.class) {
                    try {
                        if (ix == null) {
                            ix = ix.st().createVideoPreload();
                        }
                    } finally {
                    }
                }
            }
            return ix;
        }
        if (st == null) {
            synchronized (l.class) {
                try {
                    if (st == null) {
                        st = new com.byazt.e.st();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(final re reVar, final sl.st stVar, final zw zwVar) {
        try {
            final long currentTimeMillis = System.currentTimeMillis();
            int v = zwVar != null ? uh.v(zwVar) : 0;
            boolean st2 = v.st();
            if (!ix(v) || !st2) {
                st(reVar, stVar, zwVar, currentTimeMillis, st2);
                return;
            }
            if (jf.st(10003) == null) {
                st(reVar, stVar, zwVar, currentTimeMillis, st2);
                return;
            }
            com.byazt.ad.l lVar = (com.byazt.ad.l) com.byazt.zx.l.st("pitaya");
            if (lVar == null || !lVar.isPitayaInitSuccess()) {
                st(reVar, -1000, -8, "not init", (JSONObject) null, System.currentTimeMillis() - currentTimeMillis);
                k(reVar, stVar, zwVar);
            } else {
                final JSONObject st3 = new com.byazt.ad.ax().st(reVar);
                lVar.runTask("video_cache", st3, new dm() { // from class: com.byazt.hi.l.2
                    @Override // com.byazt.ad.dm
                    public PluginValueSet st(int i, lg lgVar) {
                        com.byazt.vl.ax.st();
                        com.byazt.vl.ax.st(lgVar == null ? null : lgVar.k(), st3);
                        return l.ix(i, lgVar, reVar, stVar, currentTimeMillis, zwVar);
                    }
                });
            }
        } catch (Exception e) {
            ax.l("pit predict error:" + e.getMessage());
        }
    }

    public static void st(final re reVar, final sl.st stVar) {
        if (reVar == null) {
            ix(null, stVar, null);
            return;
        }
        reVar.getPreloadSize();
        reVar.isPreloadAll();
        final zw st2 = st(reVar);
        if (reVar.getPreloadSize() <= 0 && !reVar.isPreloadAll()) {
            ix(reVar, stVar, st2);
        } else if (mi.st()) {
            mi.st(new com.byazt.id.lg("csj_vPreload") { // from class: com.byazt.hi.l.1
                @Override // java.lang.Runnable
                public void run() {
                    l.l(reVar, stVar, st2);
                }
            });
        } else {
            l(reVar, stVar, st2);
        }
    }

    private static void st(re reVar, sl.st stVar, zw zwVar, long j, boolean z) {
        st(reVar, -1000, z ? -6 : -9, "bridge is null", (JSONObject) null, System.currentTimeMillis() - j);
        k(reVar, stVar, zwVar);
    }

    private static void ix(re reVar, sl.st stVar, zw zwVar) {
        if (stVar != null) {
            stVar.onVideoPreloadSuccess(reVar, -100);
        }
        if (zwVar != null) {
            if (ix(uh.v(zwVar)) || st(uh.v(zwVar))) {
                st(reVar, zwVar, 0L);
            }
        }
    }

    private static void st(re reVar, int i, int i2, String str, JSONObject jSONObject, long j) {
        JSONObject passThroughJson = reVar.getPassThroughJson();
        try {
            passThroughJson.put("pitaya_cache_size", i);
            passThroughJson.put("pitaya_code", i2);
            passThroughJson.put("pitaya_msg", str);
            passThroughJson.put("ext_plugin_code", y.ix());
            passThroughJson.put("package", jSONObject);
            passThroughJson.put("run_task_mills", j);
        } catch (Exception e) {
            e.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static PluginValueSet ix(int i, lg lgVar, re reVar, sl.st stVar, long j, zw zwVar) {
        int i2;
        int i3;
        String str;
        try {
        } catch (Exception e) {
            e.getMessage();
        }
        if (lgVar == null) {
            st(reVar, -1000, -2, "resultModel is null", (JSONObject) null, System.currentTimeMillis() - j);
            k(reVar, stVar, zwVar);
            return null;
        }
        com.byazt.kz.ix l = lgVar.l();
        if (l == null) {
            st(reVar, -1000, -3, "result is null", (JSONObject) null, System.currentTimeMillis() - j);
            k(reVar, stVar, zwVar);
            return null;
        }
        PluginValueSet k = l.k();
        if (k == null) {
            st(reVar, -1000, -4, "value is null", (JSONObject) null, System.currentTimeMillis() - j);
            k(reVar, stVar, zwVar);
            return null;
        }
        JSONObject jSONObject = (JSONObject) k.objectValue(2, JSONObject.class);
        k.stringValue(5);
        JSONObject jSONObject2 = (JSONObject) k.objectValue(3, JSONObject.class);
        JSONObject jSONObject3 = (JSONObject) k.objectValue(4, JSONObject.class);
        if (!l.st() || jSONObject == null) {
            i2 = -1000;
            i3 = -5;
            str = null;
        } else {
            i2 = jSONObject.optInt("pitaya_cache_size", -1);
            int optInt = jSONObject.optInt("pitaya_code", 200);
            str = "success";
            com.byazt.ad.ax.st(reVar, jSONObject, i2, optInt);
            i3 = optInt;
        }
        if (!l.st() && jSONObject3 != null) {
            str = jSONObject3.toString();
        }
        st(reVar, i2, i3, str, jSONObject2, System.currentTimeMillis() - j);
        k(reVar, stVar, zwVar);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(re reVar, zw zwVar) {
        if (l(reVar)) {
            String ix2 = uh.ix(zwVar);
            JSONObject st2 = k.st(reVar, null, -1, reVar.getPlayerType(), zwVar, -1L);
            m mVar = new m(reVar.getUrl(), reVar.getPreloadSize());
            mVar.st(reVar);
            k.k((com.byazt.qkd.ix<m>) new com.byazt.qkd.ix(zwVar, ix2, st2, mVar));
        }
    }

    public static zw st(re reVar) {
        if (reVar == null) {
            return null;
        }
        Object extra = reVar.getExtra("material_meta");
        if (extra instanceof zw) {
            return (zw) extra;
        }
        return null;
    }

    public static void st(re reVar, zw zwVar, long j) {
        if (l(reVar)) {
            String ix2 = uh.ix(zwVar);
            JSONObject st2 = k.st(reVar, null, -1, reVar.getPlayerType(), zwVar, -1L);
            t tVar = new t();
            tVar.st(reVar.getUrl());
            tVar.st(reVar.getPreloadSize());
            tVar.ix(j);
            tVar.st(reVar);
            if (reVar.getSourceType() == 1) {
                tVar.l(1L);
            } else {
                tVar.l(0L);
            }
            k.ix((com.byazt.qkd.ix<t>) new com.byazt.qkd.ix(zwVar, ix2, st2, tVar));
        }
    }

    private static void ix(re reVar, zw zwVar) {
        if (l(reVar)) {
            long videoSize = reVar.isPreloadAll() ? reVar.getVideoSize() : reVar.getPreloadSize();
            String ix2 = uh.ix(zwVar);
            JSONObject st2 = k.st(reVar, null, -1, reVar.getPlayerType(), zwVar, -1L);
            com.byazt.qkd.sl slVar = new com.byazt.qkd.sl(reVar.getUrl(), videoSize);
            slVar.st(reVar);
            k.st((com.byazt.qkd.ix<com.byazt.qkd.sl>) new com.byazt.qkd.ix(zwVar, ix2, st2, slVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(re reVar, zw zwVar, long j, int i, String str) {
        if (l(reVar)) {
            String ix2 = uh.ix(zwVar);
            JSONObject st2 = k.st(reVar, null, -1, reVar.getPlayerType(), zwVar, -1L);
            com.byazt.qkd.v vVar = new com.byazt.qkd.v();
            vVar.st(reVar.getUrl());
            vVar.st(reVar.getPreloadSize());
            vVar.ix(j);
            vVar.st(i);
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            vVar.ix(str);
            vVar.l("");
            vVar.st(reVar);
            k.l((com.byazt.qkd.ix<com.byazt.qkd.v>) new com.byazt.qkd.ix(zwVar, ix2, st2, vVar));
        }
    }
}
