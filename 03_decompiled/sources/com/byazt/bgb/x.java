package com.byazt.bgb;

import android.util.JsonReader;
import com.byazt.kx.dm;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.cdo.oaps.ad.OapsKey;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import java.io.IOException;

@com.byazt.od.st(st = {0, 1, 10, MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class x {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static com.byazt.kx.dm st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        boolean z;
        boolean z2;
        jsonReader.beginObject();
        dm.st stVar = null;
        com.byazt.fu.dm dmVar = null;
        com.byazt.fu.k kVar = null;
        boolean z3 = false;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            switch (nextName.hashCode()) {
                case 111:
                    if (nextName.equals("o")) {
                        z = false;
                        break;
                    }
                    z = -1;
                    break;
                case 3588:
                    if (nextName.equals(OapsKey.KEY_PAGE_TYPE)) {
                        z = true;
                        break;
                    }
                    z = -1;
                    break;
                case 104433:
                    if (nextName.equals("inv")) {
                        z = 2;
                        break;
                    }
                    z = -1;
                    break;
                case 3357091:
                    if (nextName.equals("mode")) {
                        z = 3;
                        break;
                    }
                    z = -1;
                    break;
                default:
                    z = -1;
                    break;
            }
            switch (z) {
                case false:
                    kVar = k.ix(jsonReader, reVar);
                    break;
                case true:
                    dmVar = k.eb(jsonReader, reVar);
                    break;
                case true:
                    z3 = jsonReader.nextBoolean();
                    break;
                case true:
                    String nextString = jsonReader.nextString();
                    nextString.hashCode();
                    switch (nextString.hashCode()) {
                        case 97:
                            if (nextString.equals("a")) {
                                z2 = false;
                                break;
                            }
                            z2 = -1;
                            break;
                        case 105:
                            if (nextString.equals("i")) {
                                z2 = true;
                                break;
                            }
                            z2 = -1;
                            break;
                        case 110:
                            if (nextString.equals("n")) {
                                z2 = 2;
                                break;
                            }
                            z2 = -1;
                            break;
                        case AdEventType.AD_INIT_FAIL /* 115 */:
                            if (nextString.equals("s")) {
                                z2 = 3;
                                break;
                            }
                            z2 = -1;
                            break;
                        default:
                            z2 = -1;
                            break;
                    }
                    switch (z2) {
                        case false:
                            stVar = dm.st.MASK_MODE_ADD;
                            break;
                        case true:
                            reVar.st("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                            stVar = dm.st.MASK_MODE_INTERSECT;
                            break;
                        case true:
                            stVar = dm.st.MASK_MODE_NONE;
                            break;
                        case true:
                            stVar = dm.st.MASK_MODE_SUBTRACT;
                            break;
                        default:
                            com.byazt.fn.eb.ix("Unknown mask mode " + nextName + ". Defaulting to Add.");
                            stVar = dm.st.MASK_MODE_ADD;
                            break;
                    }
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return new com.byazt.kx.dm(stVar, dmVar, kVar, z3);
    }
}
