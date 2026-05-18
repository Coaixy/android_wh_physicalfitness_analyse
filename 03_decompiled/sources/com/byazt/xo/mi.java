package com.byazt.xo;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi extends st {
    public boolean dm;
    public String eb;
    public int k;
    public com.byazt.uj.ix lg;
    public long m;
    public int mi;
    public boolean re;
    public int v;

    public mi() {
        this.k = -1;
        this.eb = "unknown";
        this.re = false;
        this.dm = false;
        this.v = -1;
    }

    public boolean dm() {
        return this.dm;
    }

    public String eb() {
        return TextUtils.isEmpty(this.eb) ? "unknown" : this.eb;
    }

    public void ix(int i) {
        this.k = i;
    }

    public int k() {
        return this.k;
    }

    public void l(int i) {
        this.v = i;
    }

    public com.byazt.uj.ix lg() {
        return this.lg;
    }

    public int mi() {
        return this.mi;
    }

    public boolean re() {
        return this.re;
    }

    public void st(String str) {
        this.eb = str;
    }

    public void ix(boolean z) {
        this.dm = z;
    }

    public void k(int i) {
        this.mi = i;
    }

    @Override // com.byazt.xo.st
    public long l() {
        return this.m;
    }

    public void st(boolean z) {
        this.re = z;
    }

    public void st(com.byazt.uj.ix ixVar) {
        this.lg = ixVar;
    }

    @Override // com.byazt.xo.st
    public void st(long j) {
        this.m = j;
    }

    public mi(int i, String str, boolean z) {
        this.re = false;
        this.v = -1;
        this.k = i;
        this.eb = str;
        this.dm = z;
    }
}
