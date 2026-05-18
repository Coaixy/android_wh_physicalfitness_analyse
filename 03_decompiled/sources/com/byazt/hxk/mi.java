package com.byazt.hxk;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DELAY_BUFFERING_UPDATE, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi implements Comparable<mi> {
    public long ix;
    public com.byazt.wf.ix k;
    public boolean l = false;
    public com.byazt.esl.l st;

    public mi(com.byazt.esl.l lVar, long j, com.byazt.wf.ix ixVar) {
        this.st = lVar;
        this.ix = j;
        this.k = ixVar;
    }

    public boolean eb() {
        com.byazt.esl.l lVar = this.st;
        return (lVar == null || this.k == null || lVar.ja() || !this.st.vr(this.k.q())) ? false : true;
    }

    public String ix() {
        com.byazt.esl.l lVar = this.st;
        if (lVar == null) {
            return null;
        }
        return lVar.oy();
    }

    public com.byazt.wf.ix k() {
        return this.k;
    }

    public boolean l() {
        return this.l;
    }

    public boolean mi() {
        com.byazt.esl.l lVar = this.st;
        if (lVar == null) {
            return false;
        }
        return lVar.i();
    }

    public String re() {
        com.byazt.wf.ix ixVar = this.k;
        if (ixVar == null) {
            return null;
        }
        return ixVar.q();
    }

    @Override // java.lang.Comparable
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public int compareTo(mi miVar) {
        return this.st.compareTo(miVar.st);
    }

    public long st() {
        return this.ix;
    }

    public void ix(boolean z) {
        com.byazt.esl.l lVar = this.st;
        if (lVar == null) {
            return;
        }
        lVar.st(z);
    }

    public void st(boolean z) {
        this.l = z;
    }
}
