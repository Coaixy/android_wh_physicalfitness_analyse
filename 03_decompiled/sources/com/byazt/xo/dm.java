package com.byazt.xo;

import com.byazt.tmb.zw;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class dm extends st {
    public boolean ax;
    public com.byazt.uj.ix e;
    public boolean ek;
    public long f;
    public String iy;
    public com.byazt.tp.ix k;
    public long lg;
    public long m;
    public com.byazt.kf.ix re;
    public Map<String, String> sl;
    public String t;
    public long v;
    public boolean eb = false;
    public boolean mi = false;
    public boolean dm = false;
    public AtomicBoolean q = new AtomicBoolean(false);

    public dm(zw zwVar, boolean z) {
        this.ix = zwVar;
        this.ax = z;
    }

    public long ax() {
        return this.f;
    }

    public long dm() {
        return this.v;
    }

    public boolean eb() {
        return this.eb;
    }

    public boolean ek() {
        return this.q.get();
    }

    @Override // com.byazt.xo.st
    public zw ix() {
        return this.ix;
    }

    public com.byazt.tp.ix k() {
        return this.k;
    }

    public void l(long j) {
        this.m = j;
    }

    public Map<String, String> lg() {
        return this.sl;
    }

    public boolean m() {
        return this.dm;
    }

    public long mi() {
        return this.lg;
    }

    public boolean re() {
        return this.mi;
    }

    public com.byazt.uj.ix sl() {
        return this.e;
    }

    @Override // com.byazt.xo.st
    public int st() {
        return this.st;
    }

    public String t() {
        return this.iy;
    }

    public boolean v() {
        return this.ax;
    }

    public void eb(long j) {
        this.f = j;
    }

    public void ix(boolean z) {
        this.mi = z;
    }

    public void k(long j) {
        this.v = j;
    }

    public void l(boolean z) {
        this.dm = z;
    }

    @Override // com.byazt.xo.st
    public void st(int i) {
        this.st = i;
    }

    public void eb(boolean z) {
        this.q.set(z);
    }

    public void ix(long j) {
        this.lg = j;
    }

    public void k(boolean z) {
        this.ek = z;
    }

    @Override // com.byazt.xo.st
    public void st(zw zwVar) {
        this.ix = zwVar;
    }

    public void ix(String str) {
        this.iy = str;
    }

    public void st(boolean z) {
        this.eb = z;
    }

    public void st(com.byazt.kf.ix ixVar) {
        this.re = ixVar;
    }

    public void st(Map<String, String> map) {
        this.sl = map;
    }

    public void st(String str) {
        this.t = str;
    }

    public dm(com.byazt.tp.ix ixVar, zw zwVar, boolean z) {
        this.k = ixVar;
        this.ix = zwVar;
        this.ax = z;
    }

    public void st(com.byazt.uj.ix ixVar) {
        this.e = ixVar;
    }
}
