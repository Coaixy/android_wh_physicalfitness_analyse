package com.byazt.gnl;

import android.content.Context;
import com.byazt.dn.dm;
import com.byazt.dn.m;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.List;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_HARDWARE_DECODE, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    public static volatile eb st;
    public com.byazt.zt.st eb;
    public List<com.byazt.pvb.ix> ix;
    public st k;
    public com.byazt.pvb.l l;
    public com.byazt.xsv.st mi;
    public com.byazt.lib.k re;

    private eb() {
    }

    private void re() {
        ArrayList arrayList = new ArrayList();
        this.ix = arrayList;
        com.byazt.pvb.l lVar = this.l;
        if (lVar != null) {
            arrayList.addAll(lVar.st());
        }
        com.byazt.pvb.k.st(this.ix);
    }

    public static eb st() {
        if (st == null) {
            synchronized (eb.class) {
                try {
                    if (st == null) {
                        st = new eb();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    public com.byazt.xsv.st eb() {
        return this.mi;
    }

    public st ix() {
        return this.k;
    }

    public com.byazt.lib.k k() {
        return this.re;
    }

    public com.byazt.zt.st l() {
        return this.eb;
    }

    public void st(Context context, com.byazt.pvb.l lVar, st stVar) {
        this.l = lVar;
        this.k = stVar;
        re();
    }

    public void st(com.byazt.zt.st stVar) {
        this.eb = stVar;
    }

    public void st(dm dmVar) {
        ArrayList arrayList = new ArrayList(new com.byazt.dn.st().st());
        if (dmVar != null) {
            arrayList.addAll(dmVar.st());
        }
        m.st(arrayList);
    }

    public void st(com.byazt.dn.l lVar) {
        ArrayList arrayList = new ArrayList(new com.byazt.dn.eb().st());
        if (lVar != null) {
            arrayList.addAll(lVar.st());
        }
        com.byazt.dn.k.st(arrayList);
    }

    public void st(com.byazt.lib.k kVar) {
        this.re = kVar;
    }

    public void st(com.byazt.xsv.st stVar) {
        this.mi = stVar;
    }
}
