package com.byazt.lx;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEIDA_PLAYER_OPTION_NATIVE_RENDER_ROTATION_ADAPT, 185})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ek {
    public byte[] eb;
    public String ix;
    public String k;
    public m l;
    public st re;
    public String st;

    public enum st {
        STRING_TYPE,
        BYTE_ARRAY_TYPE,
        FILE_TYPE
    }

    public ek() {
    }

    public String ix() {
        return this.ix;
    }

    public String st() {
        return this.st;
    }

    public ek(m mVar, String str, st stVar) {
        this.l = mVar;
        this.k = str;
        this.re = stVar;
    }

    public static ek st(m mVar, String str) {
        return new ek(mVar, str, st.STRING_TYPE);
    }

    public static ek st(m mVar, byte[] bArr) {
        return new ek(mVar, bArr, st.BYTE_ARRAY_TYPE);
    }

    public static ek st(m mVar, byte[] bArr, String str, String str2) {
        return new ek(mVar, bArr, str, str2, st.FILE_TYPE);
    }

    public ek(m mVar, byte[] bArr, String str, String str2, st stVar) {
        this.l = mVar;
        this.eb = bArr;
        this.ix = str;
        this.st = str2;
        this.re = stVar;
    }

    public ek(m mVar, byte[] bArr, st stVar) {
        this.l = mVar;
        this.eb = bArr;
        this.re = stVar;
    }
}
