package com.byazt.bgb;

import android.util.JsonReader;
import com.alipay.sdk.sys.a;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 10, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class eb {
    private static com.byazt.kx.st ix(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        jsonReader.beginObject();
        com.byazt.kx.st stVar = null;
        while (true) {
            boolean z = false;
            while (jsonReader.hasNext()) {
                String nextName = jsonReader.nextName();
                nextName.hashCode();
                if (nextName.equals("v")) {
                    if (z) {
                        stVar = new com.byazt.kx.st(k.st(jsonReader, reVar));
                    } else {
                        jsonReader.skipValue();
                    }
                } else if (!nextName.equals(a.g)) {
                    jsonReader.skipValue();
                } else if (jsonReader.nextInt() == 0) {
                    z = true;
                }
            }
            jsonReader.endObject();
            return stVar;
        }
    }

    public static com.byazt.kx.st st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        com.byazt.kx.st stVar = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (nextName.equals("ef")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    com.byazt.kx.st ix = ix(jsonReader, reVar);
                    if (ix != null) {
                        stVar = ix;
                    }
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        return stVar;
    }
}
