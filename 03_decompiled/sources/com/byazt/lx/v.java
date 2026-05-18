package com.byazt.lx;

import com.byazt.gq.qj;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEIDA_PLAYER_OPTION_NATIVE_RENDER_ROTATION_ADAPT, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v {
    public long eb;
    public long ix;
    public long k;
    public long l;
    public long mi;
    public long re;
    public long st;

    public v() {
        this.st = System.currentTimeMillis();
    }

    public void ix() {
        this.k = System.currentTimeMillis();
    }

    public void k() {
        this.ix = System.currentTimeMillis();
    }

    public void l() {
        this.eb = System.currentTimeMillis();
    }

    public void st() {
        this.l = System.currentTimeMillis();
    }

    public void ix(long j) {
        this.mi = j;
    }

    public void st(long j) {
        this.re = j;
    }

    public v(Object obj) {
        this.st = System.currentTimeMillis();
        try {
            if (obj instanceof qj) {
                qj qjVar = (qj) obj;
                this.st = qjVar.k();
                this.ix = qjVar.m();
                this.l = qjVar.eb();
                this.k = qjVar.re();
                this.eb = qjVar.mi();
                this.re = qjVar.dm();
                this.mi = qjVar.lg();
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
    }
}
