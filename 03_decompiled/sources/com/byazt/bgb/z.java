package com.byazt.bgb;

import android.graphics.PointF;
import android.util.JsonReader;
import com.byazt.kx.m;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 10, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_PERFER_VIDEO})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class z {
    public static com.byazt.kx.m st(JsonReader jsonReader, com.byazt.ya.re reVar, int i) throws IOException {
        boolean z = false;
        boolean z2 = i == 3;
        String str = null;
        m.st stVar = null;
        com.byazt.fu.ix ixVar = null;
        com.byazt.fu.t<PointF, PointF> tVar = null;
        com.byazt.fu.ix ixVar2 = null;
        com.byazt.fu.ix ixVar3 = null;
        com.byazt.fu.ix ixVar4 = null;
        com.byazt.fu.ix ixVar5 = null;
        com.byazt.fu.ix ixVar6 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "d":
                    if (jsonReader.nextInt() != 3) {
                        z2 = false;
                        break;
                    } else {
                        z2 = true;
                        break;
                    }
                case "p":
                    tVar = st.ix(jsonReader, reVar);
                    break;
                case "r":
                    ixVar2 = k.st(jsonReader, reVar, false);
                    break;
                case "hd":
                    z = jsonReader.nextBoolean();
                    break;
                case "ir":
                    ixVar3 = k.st(jsonReader, reVar);
                    break;
                case "is":
                    ixVar5 = k.st(jsonReader, reVar, false);
                    break;
                case "nm":
                    str = jsonReader.nextString();
                    break;
                case "or":
                    ixVar4 = k.st(jsonReader, reVar);
                    break;
                case "os":
                    ixVar6 = k.st(jsonReader, reVar, false);
                    break;
                case "pt":
                    ixVar = k.st(jsonReader, reVar, false);
                    break;
                case "sy":
                    stVar = m.st.st(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.byazt.kx.m(str, stVar, ixVar, tVar, ixVar2, ixVar3, ixVar4, ixVar5, ixVar6, z, z2);
    }
}
