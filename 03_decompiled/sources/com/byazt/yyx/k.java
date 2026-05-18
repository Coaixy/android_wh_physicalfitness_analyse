package com.byazt.yyx;

import android.os.Handler;
import androidx.annotation.NonNull;
import com.byazt.yon.DownloadInfo;
import com.byazt.yyx.eb;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CMAF_MPD_SOCKET_CONNECT_TIME, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public com.byazt.bgu.eb ix;
    public Handler st;
    public AtomicBoolean l = new AtomicBoolean(false);
    public AtomicBoolean k = new AtomicBoolean(false);

    public k(Handler handler) {
        this.st = handler;
    }

    public static long ix() {
        if (sl.t() != null) {
            return sl.t().st();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long k() {
        return com.byazt.cvx.t.ix(0L);
    }

    private void ix(com.byazt.js.ix ixVar, JSONObject jSONObject, long j, long j2) {
        ixVar.sl("1");
        com.byazt.bgu.lg.st().st(ixVar);
        try {
            jSONObject.putOpt("quite_clean_size", Long.valueOf(j2 - j));
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        com.byazt.lt.st.st().st("cleanspace_download_after_quite_clean", jSONObject, ixVar);
    }

    public void st(com.byazt.bgu.eb ebVar) {
        this.ix = ebVar;
    }

    public boolean st() {
        return this.k.get();
    }

    public void st(boolean z) {
        this.k.set(z);
    }

    public void st(final int i, final long j, long j2, final eb.st stVar) {
        this.k.set(false);
        if (stVar == null) {
            return;
        }
        if (com.byazt.cvx.eb.re(i) && com.byazt.cvx.eb.eb(i)) {
            long l = com.byazt.cvx.eb.l(i);
            this.l.set(false);
            final String downloadUrl = this.ix.ix.getDownloadUrl();
            com.byazt.js.ix ix = com.byazt.bgu.re.st().ix(downloadUrl);
            if (ix == null) {
                com.byazt.bgu.eb ebVar = this.ix;
                ix = new com.byazt.js.ix(ebVar.ix, ebVar.l, ebVar.k, 0);
                com.byazt.bgu.re.st().st(ix);
            }
            final com.byazt.js.ix ixVar = ix;
            ixVar.eb(false);
            if (sl.t() != null) {
                sl.t();
                ixVar.ix();
            }
            com.byazt.nwc.k.st().st(ixVar.st());
            boolean k = com.byazt.cvx.eb.k(i);
            if (j2 > 0) {
                st(i, downloadUrl, j2, ixVar, j, stVar);
            } else if (k) {
                st(downloadUrl, ixVar, new eb.ix() { // from class: com.byazt.yyx.k.1
                    @Override // com.byazt.yyx.eb.ix
                    public void st(long j3) {
                        k.this.st(i, downloadUrl, j3, ixVar, j, stVar);
                    }
                });
            } else {
                l = 0;
            }
            this.st.postDelayed(new Runnable() { // from class: com.byazt.yyx.k.2
                @Override // java.lang.Runnable
                public void run() {
                    if (k.this.l.get()) {
                        return;
                    }
                    k.this.l.set(true);
                    stVar.st();
                }
            }, l);
            return;
        }
        stVar.st();
    }

    private void st(String str, com.byazt.js.ix ixVar, final eb.ix ixVar2) {
        if (ixVar2 == null) {
            return;
        }
        com.byazt.si.ix.st(str, new com.byazt.bk.m() { // from class: com.byazt.yyx.k.3
            @Override // com.byazt.bk.m
            public void st(Map<String, String> map) {
                if (k.this.l.get()) {
                    return;
                }
                k.this.l.set(true);
                long st = k.this.st(map);
                if (st > 0) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("apk_size", Long.valueOf(st));
                        jSONObject.putOpt("available_space", Long.valueOf(k.k()));
                    } catch (JSONException e) {
                        com.byazt.hd.ax.st(e);
                    }
                }
                ixVar2.st(st);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long st(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            try {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if ("content-length".equalsIgnoreCase(key)) {
                        return Long.parseLong(value);
                    }
                }
            } catch (Exception e) {
                com.byazt.hd.ax.st(e);
            }
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void st(int r18, java.lang.String r19, long r20, final com.byazt.js.ix r22, long r23, final com.byazt.yyx.eb.st r25) {
        /*
            r17 = this;
            r8 = r17
            r1 = r20
            r9 = r22
            r10 = r25
            java.util.concurrent.atomic.AtomicBoolean r0 = r8.l
            r11 = 1
            r0.set(r11)
            r3 = 0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L8b
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            java.lang.String r0 = "apk_size"
            java.lang.Long r3 = java.lang.Long.valueOf(r20)     // Catch: org.json.JSONException -> L23
            r12.putOpt(r0, r3)     // Catch: org.json.JSONException -> L23
            goto L27
        L23:
            r0 = move-exception
            com.byazt.hd.ax.st(r0)
        L27:
            double r3 = com.byazt.cvx.eb.st(r18)
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 + r5
            double r0 = (double) r1
            double r3 = r3 * r0
            java.lang.Double r0 = java.lang.Double.valueOf(r3)
            long r0 = r0.longValue()
            long r2 = com.byazt.cvx.eb.ix(r18)
            long r0 = r0 + r2
            long r13 = r0 - r23
            long r15 = k()
            int r0 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r0 >= 0) goto L8b
            r1 = r17
            r2 = r22
            r3 = r12
            r4 = r13
            r6 = r15
            r1.st(r2, r3, r4, r6)
            st(r22)
            long r6 = k()
            int r0 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            if (r0 >= 0) goto L82
            r9.k(r11)
            java.lang.String r0 = r22.st()
            com.byazt.nwc.k r1 = com.byazt.nwc.k.st()
            com.byazt.yyx.k$4 r2 = new com.byazt.yyx.k$4
            r2.<init>()
            r1.st(r0, r2)
            r1 = r17
            r2 = r18
            r3 = r22
            r4 = r19
            r5 = r13
            boolean r0 = r1.st(r2, r3, r4, r5)
            if (r0 == 0) goto L8c
            r9.eb(r11)
            goto L8c
        L82:
            r1 = r17
            r2 = r22
            r3 = r12
            r4 = r15
            r1.ix(r2, r3, r4, r6)
        L8b:
            r0 = 0
        L8c:
            if (r0 != 0) goto L98
            android.os.Handler r0 = r8.st
            com.byazt.yyx.k$5 r1 = new com.byazt.yyx.k$5
            r1.<init>()
            r0.post(r1)
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.yyx.k.st(int, java.lang.String, long, com.byazt.js.ix, long, com.byazt.yyx.eb$st):void");
    }

    private boolean st(int i, @NonNull com.byazt.js.ix ixVar, String str, long j) {
        if (!com.byazt.cvx.eb.re(i)) {
            return false;
        }
        if (sl.t() != null) {
            return sl.t().st(i, str, true, j);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("show_dialog_result", 3);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        com.byazt.lt.st.st().st("cleanspace_window_show", jSONObject, ixVar);
        return false;
    }

    public static boolean st(final DownloadInfo downloadInfo, long j) {
        int id = downloadInfo.getId();
        boolean z = false;
        if (!com.byazt.cvx.eb.re(id)) {
            return false;
        }
        if (sl.t() != null && (z = sl.t().st(id, downloadInfo.getUrl(), false, j))) {
            com.byazt.nwc.k.st().st(downloadInfo.getUrl(), new com.byazt.nwc.eb() { // from class: com.byazt.yyx.k.6
            });
        }
        return z;
    }

    public static JSONObject st(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("clean_space_install_params", str);
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        return jSONObject;
    }

    public static void st(int i) {
        if (com.byazt.cvx.eb.re(i) && sl.t() != null && sl.t().ix()) {
            sl.t();
        }
    }

    private static void st(com.byazt.js.ix ixVar) {
        long k = k();
        if (sl.t() != null) {
            sl.t();
        }
        com.byazt.nwc.l.st();
        com.byazt.nwc.l.ix();
        if (com.byazt.cvx.eb.mi(ixVar.q())) {
            com.byazt.nwc.l.st(sl.getContext());
        }
        long k2 = k();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("quite_clean_size", Long.valueOf(k2 - k));
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        com.byazt.lt.st.st().st("clean_quite_finish", jSONObject, ixVar);
    }

    private void st(com.byazt.js.ix ixVar, JSONObject jSONObject, long j, long j2) {
        try {
            jSONObject.putOpt("available_space", Long.valueOf(j2));
            jSONObject.putOpt("apk_download_need_size", Long.valueOf(j));
        } catch (JSONException e) {
            com.byazt.hd.ax.st(e);
        }
        com.byazt.lt.st.st().st("clean_space_no_enough_for_download", jSONObject, ixVar);
    }
}
