package com.byazt.bgb;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 10, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class l {
    /* JADX WARN: Multi-variable type inference failed */
    private static boolean ix(com.byazt.fu.ix ixVar) {
        if (ixVar != null) {
            return ixVar.ix() && ((Float) ((com.byazt.zja.st) ixVar.l().get(0)).st).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean l(com.byazt.fu.ix ixVar) {
        if (ixVar != null) {
            return ixVar.ix() && ((Float) ((com.byazt.zja.st) ixVar.l().get(0)).st).floatValue() == 0.0f;
        }
        return true;
    }

    public static com.byazt.fu.sl st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        boolean z = jsonReader.peek() == JsonToken.BEGIN_OBJECT;
        if (z) {
            jsonReader.beginObject();
        }
        com.byazt.fu.ix ixVar = null;
        com.byazt.fu.eb ebVar = null;
        com.byazt.fu.t<PointF, PointF> tVar = null;
        com.byazt.fu.mi miVar = null;
        com.byazt.fu.ix ixVar2 = null;
        com.byazt.fu.ix ixVar3 = null;
        com.byazt.fu.k kVar = null;
        com.byazt.fu.ix ixVar4 = null;
        com.byazt.fu.ix ixVar5 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName) {
                case "a":
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.hashCode();
                        if (nextName2.equals("k")) {
                            ebVar = st.st(jsonReader, reVar);
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    continue;
                case "o":
                    kVar = k.ix(jsonReader, reVar);
                    continue;
                case "p":
                    tVar = st.ix(jsonReader, reVar);
                    continue;
                case "r":
                    break;
                case "s":
                    miVar = k.k(jsonReader, reVar);
                    continue;
                case "eo":
                    ixVar5 = k.st(jsonReader, reVar, false);
                    continue;
                case "rz":
                    reVar.st("Lottie doesn't support 3D layers.");
                    break;
                case "sa":
                    ixVar3 = k.st(jsonReader, reVar, false);
                    continue;
                case "sk":
                    ixVar2 = k.st(jsonReader, reVar, false);
                    continue;
                case "so":
                    ixVar4 = k.st(jsonReader, reVar, false);
                    continue;
                default:
                    jsonReader.skipValue();
                    continue;
            }
            com.byazt.fu.ix st = k.st(jsonReader, reVar, false);
            if (st.l().isEmpty()) {
                st.l().add(new com.byazt.zja.st(reVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(reVar.mi())));
            } else if (((com.byazt.zja.st) st.l().get(0)).st == 0) {
                st.l().set(0, new com.byazt.zja.st(reVar, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(reVar.mi())));
            }
            ixVar = st;
        }
        if (z) {
            jsonReader.endObject();
        }
        com.byazt.fu.eb ebVar2 = st(ebVar) ? null : ebVar;
        if (st(tVar)) {
            tVar = null;
        }
        return new com.byazt.fu.sl(ebVar2, tVar, st(miVar) ? null : miVar, st(ixVar) ? null : ixVar, kVar, ixVar4, ixVar5, ix(ixVar2) ? null : ixVar2, l(ixVar3) ? null : ixVar3);
    }

    private static boolean st(com.byazt.fu.eb ebVar) {
        if (ebVar != null) {
            return ebVar.ix() && ebVar.l().get(0).st.equals(0.0f, 0.0f);
        }
        return true;
    }

    private static boolean st(com.byazt.fu.t<PointF, PointF> tVar) {
        if (tVar != null) {
            return !(tVar instanceof com.byazt.fu.lg) && tVar.ix() && tVar.l().get(0).st.equals(0.0f, 0.0f);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean st(com.byazt.fu.ix ixVar) {
        if (ixVar != null) {
            return ixVar.ix() && ((Float) ((com.byazt.zja.st) ixVar.l().get(0)).st).floatValue() == 0.0f;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean st(com.byazt.fu.mi miVar) {
        if (miVar != null) {
            return miVar.ix() && ((com.byazt.zja.k) ((com.byazt.zja.st) miVar.l().get(0)).st).ix(1.0f, 1.0f);
        }
        return true;
    }
}
