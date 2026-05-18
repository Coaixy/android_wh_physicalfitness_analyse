package com.byazt.bgb;

import android.util.JsonReader;
import com.byazt.kx.q;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 10, 220})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class uh {
    public static com.byazt.kx.q st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        String str = null;
        q.st stVar = null;
        com.byazt.fu.ix ixVar = null;
        com.byazt.fu.ix ixVar2 = null;
        com.byazt.fu.ix ixVar3 = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "e":
                    ixVar2 = k.st(jsonReader, reVar, false);
                    break;
                case "m":
                    stVar = q.st.st(jsonReader.nextInt());
                    break;
                case "o":
                    ixVar3 = k.st(jsonReader, reVar, false);
                    break;
                case "s":
                    ixVar = k.st(jsonReader, reVar, false);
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
        return new com.byazt.kx.q(str, stVar, ixVar, ixVar2, ixVar3, z);
    }
}
