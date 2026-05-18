package com.byazt.hv;

import android.os.Bundle;
import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 26, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class gi implements Function {
    public static volatile gi st;

    private gi() {
    }

    public static gi st() {
        if (st == null) {
            synchronized (gi.class) {
                try {
                    if (st == null) {
                        st = new gi();
                    }
                } finally {
                }
            }
        }
        return st;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        if (!(obj instanceof SparseArray)) {
            return null;
        }
        SparseArray sparseArray = (SparseArray) obj;
        if (((Integer) sparseArray.get(-99999987)).intValue() != 1) {
            return null;
        }
        Bundle bundle = (Bundle) sparseArray.get(0);
        com.byazt.ze.eb ebVar = (com.byazt.ze.eb) com.byazt.zx.l.st("boost");
        if (ebVar != null) {
            return ebVar.getInitialInstance(bundle);
        }
        return null;
    }
}
