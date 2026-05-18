package com.byazt.gq;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.nio.charset.Charset;

@com.byazt.od.st(st = {0, 1, 277, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public abstract class gi {
    public static gi st(jf jfVar, String str) {
        Charset charset = com.byazt.jj.l.eb;
        if (jfVar != null) {
            Charset l = jfVar.l();
            if (l == null) {
                jfVar = jf.st(jfVar + "; charset=utf-8");
            } else {
                charset = l;
            }
        }
        return st(jfVar, str.getBytes(charset));
    }

    public long ix() throws IOException {
        return -1L;
    }

    public abstract jf st();

    public abstract void st(com.byazt.iq.k kVar) throws IOException;

    public static gi st(jf jfVar, byte[] bArr) {
        return st(jfVar, bArr, 0, bArr.length);
    }

    public static gi st(final jf jfVar, final byte[] bArr, final int i, final int i2) {
        if (bArr != null) {
            com.byazt.jj.l.st(bArr.length, i, i2);
            return new gi() { // from class: com.byazt.gq.gi.1
                @Override // com.byazt.gq.gi
                public long ix() {
                    return i2;
                }

                @Override // com.byazt.gq.gi
                public jf st() {
                    return jf.this;
                }

                @Override // com.byazt.gq.gi
                public void st(com.byazt.iq.k kVar) throws IOException {
                    kVar.l(bArr, i, i2);
                }
            };
        }
        throw new NullPointerException("content == null");
    }
}
