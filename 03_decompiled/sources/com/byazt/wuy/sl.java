package com.byazt.wuy;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 56, MediaPlayer.MEDIA_PLAYER_OPTION_SET_TRACK_VOLUME})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class sl {
    public static void st(mi miVar) throws IOException {
        miVar.ix(1835009, 0);
        int readInt = miVar.readInt();
        int readInt2 = miVar.readInt();
        int readInt3 = miVar.readInt();
        miVar.st();
        int readInt4 = miVar.readInt();
        int readInt5 = miVar.readInt();
        miVar.skipBytes(readInt2 * 4);
        if (readInt3 != 0) {
            miVar.skipBytes(readInt3 * 4);
        }
        miVar.skipBytes((readInt5 == 0 ? readInt : readInt5) - readInt4);
        if (readInt5 == 0) {
            return;
        }
        int i = readInt - readInt5;
        miVar.skipBytes(i);
        int i2 = i % 4;
        if (i2 <= 0) {
            return;
        }
        while (true) {
            int i3 = i2 - 1;
            if (i2 <= 0) {
                return;
            }
            miVar.readByte();
            i2 = i3;
        }
    }
}
