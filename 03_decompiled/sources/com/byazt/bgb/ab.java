package com.byazt.bgb;

import android.graphics.PointF;
import android.util.JsonReader;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 10, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class ab {
    public static com.byazt.kx.v st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        String str = null;
        com.byazt.fu.t<PointF, PointF> tVar = null;
        com.byazt.fu.re reVar2 = null;
        com.byazt.fu.ix ixVar = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "p":
                    tVar = st.ix(jsonReader, reVar);
                    break;
                case "r":
                    ixVar = k.st(jsonReader, reVar);
                    break;
                case "s":
                    reVar2 = k.l(jsonReader, reVar);
                    break;
                case "hd":
                    z = jsonReader.nextBoolean();
                    break;
                case "nm":
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.byazt.kx.v(str, tVar, reVar2, ixVar, z);
    }
}
