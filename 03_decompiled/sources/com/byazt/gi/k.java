package com.byazt.gi;

import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;

@com.byazt.od.st(st = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class k extends re {
    public k(Context context, com.byazt.cu.st stVar, com.byazt.ul.eb ebVar) {
        super(context, stVar, ebVar);
    }

    @Override // com.byazt.gi.re
    public byte ix() {
        return (byte) 1;
    }

    @Override // com.byazt.gi.re
    public byte l() {
        return (byte) 0;
    }

    @Override // com.byazt.gi.re, com.byazt.gi.ix
    public String st() {
        com.byazt.ul.re ix = ((re) this).ix.ix();
        if (ix != null) {
            return ix.st();
        }
        return null;
    }

    public static String ix(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    public static String l(String str) {
        return "ALTER TABLE " + str + " ADD COLUMN encrypt INTEGER default 0";
    }

    @Override // com.byazt.gi.re, com.byazt.vv.st
    public boolean st(com.byazt.ul.ix ixVar) {
        return com.byazt.bw.st.st(ixVar);
    }
}
