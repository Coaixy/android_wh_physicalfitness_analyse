package com.byazt.bgb;

import android.graphics.PointF;
import android.util.JsonReader;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 10, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_PROCESSOR_ADDR})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class gi implements tp<PointF> {
    public static final gi st = new gi();

    private gi() {
    }

    @Override // com.byazt.bgb.tp
    /* renamed from: st, reason: merged with bridge method [inline-methods] */
    public PointF ix(JsonReader jsonReader, float f) throws IOException {
        return q.ix(jsonReader, f);
    }
}
