package com.byazt.eex;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.vmi.re;
import com.byazt.ys.x;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 831, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k {
    public static volatile st ix;
    public static volatile st l;
    public static Context st;

    @com.byazt.od.st(st = {0, 1, 831, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME})
    public static class st {
        public final long dm;
        public final int eb;
        public final long k;
        public final String l;
        public Map<String, Object> m;
        public final JSONObject mi;
        public final int re;
        public final Handler st;
        public volatile boolean ix = false;
        public int lg = 0;

        public st(String str, long j, long j2, int i, int i2, JSONObject jSONObject, Map<String, Object> map) {
            this.dm = j == -1 ? System.currentTimeMillis() : j;
            this.l = str;
            this.k = j2;
            this.eb = i;
            this.re = i2;
            this.mi = jSONObject;
            this.m = map;
            this.st = new Handler(Looper.getMainLooper());
        }

        public static /* synthetic */ int ix(st stVar) {
            int i = stVar.lg;
            stVar.lg = i + 1;
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void st() {
            this.st.postDelayed(new Runnable() { // from class: com.byazt.eex.k.st.1
                @Override // java.lang.Runnable
                public void run() {
                    st.ix(st.this);
                    if (st.this.lg >= 5 || k.st()) {
                        st.this.st(1);
                        return;
                    }
                    com.byazt.orw.ix.st("TMe", "--==-- 重试一次 eventType:" + st.this.l + ", 重试次数：" + st.this.lg);
                    st.this.st();
                }
            }, 500L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:19:0x008c  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x00a0 A[Catch: all -> 0x003e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x003e, blocks: (B:3:0x0001, B:9:0x000e, B:11:0x0012, B:12:0x0064, B:23:0x008f, B:24:0x00a0, B:27:0x0075, B:30:0x007f, B:35:0x0043), top: B:2:0x0001 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public synchronized void st(int r10) {
            /*
                r9 = this;
                monitor-enter(r9)
                android.os.Handler r0 = r9.st     // Catch: java.lang.Throwable -> L3e
                r1 = 0
                r0.removeCallbacksAndMessages(r1)     // Catch: java.lang.Throwable -> L3e
                boolean r0 = r9.ix     // Catch: java.lang.Throwable -> L3e
                if (r0 == 0) goto Ld
                monitor-exit(r9)
                return
            Ld:
                r0 = 1
                r9.ix = r0     // Catch: java.lang.Throwable -> L3e
                if (r10 != r0) goto L40
                java.lang.String r10 = "TMe"
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = "--==-- 最终上报：eventType:"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = r9.l     // Catch: java.lang.Throwable -> L3e
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = ", 重试次数："
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                int r2 = r9.lg     // Catch: java.lang.Throwable -> L3e
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = ", did: "
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = com.byazt.eex.k.k()     // Catch: java.lang.Throwable -> L3e
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L3e
                com.byazt.orw.ix.st(r10, r1)     // Catch: java.lang.Throwable -> L3e
                goto L64
            L3e:
                r10 = move-exception
                goto La7
            L40:
                r1 = 2
                if (r10 != r1) goto L64
                java.lang.String r10 = "TMe"
                java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = "--==-- 最终上报：eventType:"
                r1.<init>(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = r9.l     // Catch: java.lang.Throwable -> L3e
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = ", 从applog回调中上报, did: "
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r2 = com.byazt.eex.k.k()     // Catch: java.lang.Throwable -> L3e
                r1.append(r2)     // Catch: java.lang.Throwable -> L3e
                java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L3e
                com.byazt.orw.ix.st(r10, r1)     // Catch: java.lang.Throwable -> L3e
            L64:
                java.lang.String r10 = r9.l     // Catch: java.lang.Throwable -> L3e
                int r1 = r10.hashCode()     // Catch: java.lang.Throwable -> L3e
                r2 = -834688111(0xffffffffce3fab91, float:-8.03923E8)
                if (r1 == r2) goto L7f
                r2 = 270071285(0x1018f5f5, float:3.0166193E-29)
                if (r1 == r2) goto L75
                goto L89
            L75:
                java.lang.String r1 = "sdk_init"
                boolean r10 = r10.equals(r1)     // Catch: java.lang.Throwable -> L3e
                if (r10 == 0) goto L89
                r10 = 0
                goto L8a
            L7f:
                java.lang.String r1 = "sdk_init_end"
                boolean r10 = r10.equals(r1)     // Catch: java.lang.Throwable -> L3e
                if (r10 == 0) goto L89
                r10 = r0
                goto L8a
            L89:
                r10 = -1
            L8a:
                if (r10 == 0) goto La0
                if (r10 == r0) goto L8f
                goto L9e
            L8f:
                long r1 = r9.k     // Catch: java.lang.Throwable -> L3e
                int r3 = r9.eb     // Catch: java.lang.Throwable -> L3e
                int r4 = r9.re     // Catch: java.lang.Throwable -> L3e
                long r5 = r9.dm     // Catch: java.lang.Throwable -> L3e
                org.json.JSONObject r7 = r9.mi     // Catch: java.lang.Throwable -> L3e
                java.util.Map<java.lang.String, java.lang.Object> r8 = r9.m     // Catch: java.lang.Throwable -> L3e
                com.byazt.eex.k.st(r1, r3, r4, r5, r7, r8)     // Catch: java.lang.Throwable -> L3e
            L9e:
                monitor-exit(r9)
                return
            La0:
                long r0 = r9.dm     // Catch: java.lang.Throwable -> L3e
                com.byazt.eex.k.ix(r0)     // Catch: java.lang.Throwable -> L3e
                monitor-exit(r9)
                return
            La7:
                monitor-exit(r9)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.byazt.eex.k.st.st(int):void");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String eb() {
        return x.st();
    }

    public static void ix() {
        new com.byazt.kb.ix(1).st(new Runnable() { // from class: com.byazt.eex.k.1
            @Override // java.lang.Runnable
            public void run() {
                re.l();
            }
        });
    }

    public static void l() {
        new com.byazt.kb.ix(2).st(new Runnable() { // from class: com.byazt.eex.k.2
            @Override // java.lang.Runnable
            public void run() {
                re.st();
            }
        });
    }

    public static void st(Context context) {
        st = context;
    }

    public static void ix(final long j) {
        new com.byazt.kb.ix(4).st(new Runnable() { // from class: com.byazt.eex.k.3
            @Override // java.lang.Runnable
            public void run() {
                re.st(j);
            }
        });
    }

    public static void st(long j) {
        st stVar = new st("sdk_init", j, 0L, 0, 0, null, null);
        ix = stVar;
        stVar.st();
    }

    public static void st(long j, int i, int i2, JSONObject jSONObject, Map<String, Object> map) {
        st stVar = new st("sdk_init_end", -1L, j, i, i2, jSONObject, map);
        l = stVar;
        stVar.st();
    }

    public static boolean st() {
        return !TextUtils.isEmpty(x.st());
    }

    public static void st(final long j, final int i, final int i2, final long j2, final JSONObject jSONObject, final Map<String, Object> map) {
        new com.byazt.kb.ix(8).st(new Runnable() { // from class: com.byazt.eex.k.4
            @Override // java.lang.Runnable
            public void run() {
                re.st(j, i, i2, j2, jSONObject, (Map<String, Object>) map);
            }
        });
    }

    public static void st(final boolean z) {
        new com.byazt.kb.ix(16).st(new Runnable() { // from class: com.byazt.eex.k.5
            @Override // java.lang.Runnable
            public void run() {
                re.st(z);
            }
        });
    }

    public static void st(final int i, final int i2, final long j, final boolean z, final boolean z2, final JSONObject jSONObject, final long j2, final JSONObject jSONObject2) {
        new com.byazt.kb.ix(32).st(new Runnable() { // from class: com.byazt.eex.k.6
            @Override // java.lang.Runnable
            public void run() {
                re.st(i, i2, j, z, z2, jSONObject, j2, jSONObject2);
            }
        });
    }
}
