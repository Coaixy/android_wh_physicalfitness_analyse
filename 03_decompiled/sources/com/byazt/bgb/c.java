package com.byazt.bgb;

import android.util.JsonReader;
import com.byazt.kx.lg;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 10, 169})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class c {
    public static com.byazt.kx.lg st(JsonReader jsonReader) throws IOException {
        String str = null;
        lg.st stVar = null;
        boolean z = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "hd":
                    z = jsonReader.nextBoolean();
                    break;
                case "mm":
                    stVar = lg.st.st(jsonReader.nextInt());
                    break;
                case "nm":
                    str = jsonReader.nextString();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        return new com.byazt.kx.lg(str, stVar, z);
    }
}
