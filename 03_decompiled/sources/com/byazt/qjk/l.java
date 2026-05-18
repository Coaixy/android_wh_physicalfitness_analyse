package com.byazt.qjk;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_IS_AUDIO_EFFECT_ENABLED, 18})
@Deprecated
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l implements DownloadEventConfig {
    public boolean ax;
    public String dm;
    public String e;
    public String eb;
    public boolean ek;
    public boolean ix;
    public String iy;
    public String k;
    public String l;
    public String lg;
    public String m;
    public String mi;
    public String re;
    public Object sl;
    public String st;
    public boolean t;
    public String v;

    @com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_IS_AUDIO_EFFECT_ENABLED, TbsListener.ErrorCode.INCR_UPDATE_FAIL})
    public static final class st {
        public boolean ax;
        public String dm;
        public String e;
        public String eb;
        public boolean ek;
        public boolean ix;
        public String iy;
        public String k;
        public String l;
        public String lg;
        public String m;
        public String mi;
        public String re;
        public Object sl;
        public String st;
        public boolean t;
        public String v;

        public l st() {
            return new l(this);
        }
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public String getClickButtonTag() {
        return this.st;
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public String getClickContinueLabel() {
        return this.re;
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public String getClickInstallLabel() {
        return this.mi;
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public String getClickItemTag() {
        return null;
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public String getClickLabel() {
        return this.l;
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public String getClickPauseLabel() {
        return this.eb;
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public String getClickStartLabel() {
        return this.k;
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public int getDownloadScene() {
        return 0;
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public Object getExtraEventObject() {
        return this.sl;
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public JSONObject getExtraJson() {
        return null;
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public JSONObject getParamsJson() {
        return null;
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public String getRefer() {
        return this.iy;
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public String getStorageDenyLabel() {
        return this.m;
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public boolean isEnableClickEvent() {
        return this.ix;
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public boolean isEnableV3Event() {
        return this.t;
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public void setDownloadScene(int i) {
    }

    @Override // com.byazt.qjk.DownloadEventConfig
    public void setRefer(String str) {
    }

    public l() {
    }

    private l(st stVar) {
        this.st = stVar.st;
        this.ix = stVar.ix;
        this.l = stVar.l;
        this.k = stVar.k;
        this.eb = stVar.eb;
        this.re = stVar.re;
        this.mi = stVar.mi;
        this.dm = stVar.dm;
        this.lg = stVar.lg;
        this.m = stVar.m;
        this.v = stVar.v;
        this.sl = stVar.sl;
        this.t = stVar.t;
        this.ax = stVar.ax;
        this.ek = stVar.ek;
        this.e = stVar.e;
        this.iy = stVar.iy;
    }
}
