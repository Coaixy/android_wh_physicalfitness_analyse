package com.byazt.bgb;

import android.util.JsonReader;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 10, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class v {
    public com.byazt.fu.ix eb;
    public com.byazt.fu.ix ix;
    public com.byazt.fu.ix k;
    public com.byazt.fu.ix l;
    public com.byazt.fu.st st;

    private void ix(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        jsonReader.beginObject();
        String str = "";
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (nextName.equals("v")) {
                str.hashCode();
                switch (str) {
                    case "Distance":
                        this.k = k.st(jsonReader, reVar);
                        break;
                    case "Opacity":
                        this.ix = k.st(jsonReader, reVar, false);
                        break;
                    case "Direction":
                        this.l = k.st(jsonReader, reVar, false);
                        break;
                    case "Shadow Color":
                        this.st = k.mi(jsonReader, reVar);
                        break;
                    case "Softness":
                        this.eb = k.st(jsonReader, reVar);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else if (nextName.equals("nm")) {
                str = jsonReader.nextString();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    public m st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        com.byazt.fu.ix ixVar;
        com.byazt.fu.ix ixVar2;
        com.byazt.fu.ix ixVar3;
        com.byazt.fu.ix ixVar4;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            if (nextName.equals("ef")) {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    ix(jsonReader, reVar);
                }
                jsonReader.endArray();
            } else {
                jsonReader.skipValue();
            }
        }
        com.byazt.fu.st stVar = this.st;
        if (stVar == null || (ixVar = this.ix) == null || (ixVar2 = this.l) == null || (ixVar3 = this.k) == null || (ixVar4 = this.eb) == null) {
            return null;
        }
        return new m(stVar, ixVar, ixVar2, ixVar3, ixVar4);
    }
}
