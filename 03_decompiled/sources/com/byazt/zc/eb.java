package com.byazt.zc;

import android.os.SystemClock;
import com.byazt.tmb.zw;
import com.byazt.vl.ax;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CURRENT_DOWNLOAD_INDEX, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public zw dm;
    public long eb;
    public long k;
    public long l;
    public String lg;
    public long mi;
    public long re;
    public int st;
    public AtomicBoolean ix = new AtomicBoolean(false);
    public AtomicLong m = new AtomicLong(0);
    public AtomicInteger v = new AtomicInteger(0);
    public AtomicLong sl = new AtomicLong(0);
    public volatile boolean t = false;

    public eb(zw zwVar, String str) {
        this.dm = zwVar;
        this.lg = str;
    }

    private void eb(long j) {
        if (this.mi <= 0) {
            this.mi = j;
        }
    }

    private void ix(long j) {
        if (this.k <= 0) {
            this.k = j;
        }
    }

    private void k(long j) {
        if (this.re <= 0) {
            this.re = j;
        }
    }

    private boolean l(int i) {
        return i == 56 || i == 51 || i == 52 || i == 57 || i == 55 || i == 53 || i == 54;
    }

    public void st(boolean z) {
        this.t = z;
    }

    private void l(long j) {
        if (this.eb <= 0) {
            this.eb = j;
        }
    }

    public boolean st() {
        return this.t;
    }

    private void ix(int i) {
        this.v.set(i);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime == 0) {
            ax.st().st(this.dm, "currentElapsedRealTime");
        }
        switch (i) {
            case 11:
                this.m.set(elapsedRealtime);
                this.sl.set(elapsedRealtime);
                break;
            case 12:
                if (this.sl.get() != 0) {
                    this.m.set(elapsedRealtime);
                    break;
                }
                break;
            case 13:
                if (this.sl.get() != 0) {
                    st(elapsedRealtime, i);
                    break;
                }
                break;
            case 15:
                if (this.m.get() != 0 && this.v.get() != 14) {
                    st(elapsedRealtime, i);
                    break;
                }
                break;
        }
    }

    private boolean k(int i) {
        return !this.t && l(i);
    }

    private void st(long j) {
        if (this.l <= 0) {
            this.l = j;
        }
    }

    public void st(int i) {
        if (k(i)) {
            return;
        }
        int i2 = this.v.get();
        StringBuilder sb = new StringBuilder("index:");
        int i3 = this.st + 1;
        this.st = i3;
        sb.append(i3);
        sb.append(" lifeScene:");
        sb.append(i2);
        sb.append(" scene:");
        sb.append(i);
        sb.append(" showTs:");
        sb.append(this.sl);
        com.byazt.hd.ax.st("xgc_ad", sb.toString());
        if (i2 != 13 && i2 != 15 && this.sl.get() != 0) {
            st(SystemClock.elapsedRealtime(), i);
        } else if (i2 == 14) {
            ax.st().st(this.dm, "attach");
        } else {
            com.byazt.hd.ax.st("ast", "no need report");
        }
    }

    private void st(long j, int i) {
        k.st(String.valueOf(j - (this.m.get() == 0 ? this.sl : this.m).get()), this.dm, this.lg, i, ix());
        this.m.set(0L);
    }

    public Map<String, Long> ix() {
        HashMap hashMap = new HashMap();
        try {
            long j = this.l;
            if (j > 0) {
                hashMap.put("show_start", Long.valueOf(j));
                long j2 = this.k;
                if (j2 > 0) {
                    hashMap.put("show_firstQuartile", Long.valueOf(j2));
                    long j3 = this.eb;
                    if (j3 > 0) {
                        hashMap.put("show_mid", Long.valueOf(j3));
                        long j4 = this.re;
                        if (j4 > 0) {
                            hashMap.put("show_thirdQuartile", Long.valueOf(j4));
                            long j5 = this.mi;
                            if (j5 > 0) {
                                hashMap.put("show_full", Long.valueOf(j5));
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return hashMap;
    }

    public void st(float f, int i) {
        if (k(i)) {
            return;
        }
        st(f);
        ix(i);
    }

    public void st(float f) {
        long currentTimeMillis = System.currentTimeMillis();
        if (f >= 1.0f) {
            st(currentTimeMillis);
            ix(currentTimeMillis);
            l(currentTimeMillis);
            k(currentTimeMillis);
            eb(currentTimeMillis);
            return;
        }
        double d = f;
        if (d >= 0.75d) {
            st(currentTimeMillis);
            ix(currentTimeMillis);
            l(currentTimeMillis);
            k(currentTimeMillis);
            return;
        }
        if (d >= 0.5d) {
            st(currentTimeMillis);
            ix(currentTimeMillis);
            l(currentTimeMillis);
        } else if (d >= 0.25d) {
            st(currentTimeMillis);
            ix(currentTimeMillis);
        } else if (f > 0.0f) {
            st(currentTimeMillis);
        }
    }
}
