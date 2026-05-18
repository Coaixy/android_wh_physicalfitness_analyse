package com.byazt.yw;

import android.os.Bundle;
import android.text.TextUtils;
import com.byazt.gk.lg;
import com.byazt.oeb.m;
import com.byazt.oeb.t;
import com.byazt.oyg.dm;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.heytap.mcssdk.constant.a;
import com.umeng.analytics.pro.w;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

@com.byazt.od.st(st = {0, 1, 1598, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public static st ek;
    public static final AtomicLong re = new AtomicLong(1000);
    public com.byazt.oyg.re ax;
    public int dm;
    public String eb;
    public final lg ix;
    public dm k;
    public dm l;
    public long lg = -1;
    public volatile boolean m;
    public long mi;
    public int sl;
    public final com.byazt.gk.dm st;
    public String t;
    public long v;

    @com.byazt.od.st(st = {0, 1, 1598, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_UNRELIABLE})
    public static class st extends com.byazt.oyg.lg {
        private st() {
        }
    }

    public mi(lg lgVar, com.byazt.gk.dm dmVar) {
        this.ix = lgVar;
        this.st = dmVar;
    }

    public static st eb() {
        if (ek == null) {
            ek = new st();
        }
        ek.ix = System.currentTimeMillis();
        return ek;
    }

    public static long k() {
        return re.incrementAndGet();
    }

    public boolean ix() {
        return this.m;
    }

    public boolean l() {
        return ix() && this.v == 0;
    }

    public String st() {
        return this.eb;
    }

    public void ix(com.byazt.oyg.st stVar) {
        if (stVar != null) {
            if (this.st.i()) {
                stVar.dm = com.byazt.un.st.eb();
            }
            stVar.re = com.byazt.un.st.v();
            stVar.mi = com.byazt.un.st.m();
            stVar.k = this.eb;
            stVar.l = k();
        }
    }

    public synchronized Bundle st(long j, long j2) {
        Bundle bundle;
        if (this.st.re() && l()) {
            long j3 = this.mi;
            if (j3 > 0 && j - j3 > j2) {
                bundle = new Bundle();
                bundle.putInt("session_no", this.sl);
                int i = this.dm + 1;
                this.dm = i;
                bundle.putInt("send_times", i);
                bundle.putLong("current_duration", (j - this.mi) / 1000);
                bundle.putString(w.f11310a, com.byazt.oyg.st.ix(this.lg));
                this.mi = j;
            }
        }
        bundle = null;
        return bundle;
    }

    private synchronized void st(com.byazt.oyg.st stVar, ArrayList<com.byazt.oyg.st> arrayList, boolean z) {
        try {
            long j = stVar instanceof st ? -1L : stVar.ix;
            this.eb = UUID.randomUUID().toString();
            re.set(1000L);
            this.lg = j;
            this.m = z;
            this.v = 0L;
            this.mi = 0L;
            if (m.ix) {
                m.st("startSession, " + this.eb + ", hadUi:" + z + " data:" + stVar, null);
            }
            if (z) {
                Calendar calendar = Calendar.getInstance();
                StringBuilder sb = new StringBuilder();
                sb.append(calendar.get(1));
                sb.append(calendar.get(2));
                sb.append(calendar.get(5));
                String sb2 = sb.toString();
                if (TextUtils.isEmpty(this.t)) {
                    this.t = this.st.l();
                    this.sl = this.st.k();
                }
                if (!sb2.equals(this.t)) {
                    this.t = sb2;
                    this.sl = 1;
                } else {
                    this.sl++;
                }
                this.st.st(sb2, this.sl);
                this.dm = 0;
                this.mi = stVar.ix;
            }
            if (j != -1) {
                com.byazt.oyg.re reVar = new com.byazt.oyg.re(false);
                reVar.k = this.eb;
                reVar.l = k();
                reVar.ix = this.lg;
                reVar.ax = !this.m;
                reVar.t = this.ix.l();
                reVar.sl = this.ix.ix();
                reVar.re = com.byazt.un.st.v();
                reVar.mi = com.byazt.un.st.m();
                if (this.st.i()) {
                    reVar.dm = com.byazt.un.st.eb();
                }
                arrayList.add(reVar);
                this.ax = reVar;
                if (m.ix) {
                    m.st("gen launch, " + reVar.k + ", hadUi:" + z, null);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static boolean st(com.byazt.oyg.st stVar) {
        if (stVar instanceof dm) {
            return ((dm) stVar).m();
        }
        return false;
    }

    public boolean st(com.byazt.oyg.st stVar, ArrayList<com.byazt.oyg.st> arrayList) {
        boolean z = stVar instanceof dm;
        boolean st2 = st(stVar);
        boolean z2 = true;
        if (this.lg == -1) {
            st(stVar, arrayList, st(stVar));
        } else if (!this.m && st2) {
            st(stVar, arrayList, true);
        } else {
            long j = this.v;
            if (j == 0 || stVar.ix <= j + this.st.x()) {
                if (this.lg > stVar.ix + a.n) {
                    st(stVar, arrayList, st2);
                } else {
                    z2 = false;
                }
            } else if (!t.ix() && t.st()) {
                st(stVar, arrayList, st2);
            }
        }
        if (z) {
            dm dmVar = (dm) stVar;
            if (dmVar.m()) {
                this.v = 0L;
                arrayList.add(stVar);
                if (TextUtils.isEmpty(dmVar.t)) {
                    dm dmVar2 = this.k;
                    if (dmVar2 != null && (dmVar.ix - dmVar2.ix) - dmVar2.sl < 500) {
                        dmVar.t = dmVar2.ax;
                    } else {
                        dm dmVar3 = this.l;
                        if (dmVar3 != null && (dmVar.ix - dmVar3.ix) - dmVar3.sl < 500) {
                            dmVar.t = dmVar3.ax;
                        }
                    }
                }
            } else {
                Bundle st3 = st(stVar.ix, 0L);
                if (st3 != null) {
                    com.byazt.un.st.st("play_session", st3);
                }
                this.v = dmVar.ix;
                arrayList.add(stVar);
                if (dmVar.v()) {
                    this.l = dmVar;
                } else {
                    this.k = dmVar;
                    this.l = null;
                }
            }
        } else if (!(stVar instanceof st)) {
            arrayList.add(stVar);
        }
        ix(stVar);
        return z2;
    }
}
