package com.byazt.br;

import com.byazt.lf.l;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_MAX_JITTER_BUFFER_DELAY, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ix implements com.byazt.rh.st {
    public static ix st;
    public l.st ix;

    private ix() {
    }

    @Override // com.byazt.rh.st
    public void ix(String str, String str2) {
        l.st stVar = this.ix;
        if (stVar != null) {
            stVar.k(str, str2);
        }
    }

    public void k(String str, String str2) {
        l.st stVar = this.ix;
        if (stVar != null) {
            stVar.ix(str, str2);
        }
    }

    @Override // com.byazt.rh.st
    public void l(String str, String str2) {
        l.st stVar = this.ix;
        if (stVar != null) {
            stVar.eb(str, str2);
        }
    }

    public l.st st() {
        return this.ix;
    }

    public static void st(l.st stVar, boolean z) {
        ix ixVar = new ix();
        st = ixVar;
        if (z) {
            ixVar.ix = new st(stVar);
        } else {
            ixVar.ix = stVar;
        }
    }

    @Override // com.byazt.rh.st
    public void ix(String str, String str2, Throwable th) {
        l.st stVar = this.ix;
        if (stVar != null) {
            stVar.ix(str, str2, th);
        }
    }

    @Override // com.byazt.rh.st
    public void st(String str, String str2) {
        l.st stVar = this.ix;
        if (stVar != null) {
            stVar.l(str, str2);
        }
    }

    @Override // com.byazt.rh.st
    public void st(String str, String str2, Throwable th) {
        l.st stVar = this.ix;
        if (stVar != null) {
            stVar.st(str, str2, th);
        }
    }

    @Override // com.byazt.rh.st
    public void st(String str, Throwable th) {
        l.st stVar = this.ix;
        if (stVar != null) {
            stVar.st(str, th);
        }
    }
}
