package com.byazt.bgb;

import android.graphics.Color;
import android.graphics.Rect;
import android.util.JsonReader;
import com.alipay.sdk.sys.a;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.byazt.gj.dm;
import com.bykv.vk.component.ttvideo.LiveConfigKey;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@com.byazt.od.st(st = {0, 1, 10, 171})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class i {

    @com.byazt.od.st(st = {0, 1, 10, 728})
    /* renamed from: com.byazt.bgb.i$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] st;

        static {
            int[] iArr = new int[dm.ix.values().length];
            st = iArr;
            try {
                iArr[dm.ix.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                st[dm.ix.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static com.byazt.gj.dm st(com.byazt.ya.re reVar) {
        Rect k = reVar.k();
        return new com.byazt.gj.dm(Collections.emptyList(), reVar, "__container", -1L, dm.st.PRE_COMP, -1L, null, Collections.emptyList(), new com.byazt.fu.sl(), 0, 0, 0, 0.0f, 0.0f, k.width(), k.height(), null, null, Collections.emptyList(), dm.ix.NONE, null, false, null, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static com.byazt.gj.dm st(JsonReader jsonReader, com.byazt.ya.re reVar) throws IOException {
        ArrayList arrayList;
        String str;
        int i = 2;
        int i2 = 1;
        dm.ix ixVar = dm.ix.NONE;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        jsonReader.beginObject();
        long j = 0;
        boolean z = false;
        Float valueOf = Float.valueOf(0.0f);
        Float valueOf2 = Float.valueOf(1.0f);
        dm.ix ixVar2 = ixVar;
        com.byazt.fu.sl slVar = null;
        com.byazt.fu.m mVar = null;
        com.byazt.fu.v vVar = null;
        com.byazt.fu.ix ixVar3 = null;
        com.byazt.kx.st stVar = null;
        m mVar2 = null;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        boolean z2 = false;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        long j2 = -1;
        float f5 = 1.0f;
        dm.st stVar2 = null;
        String str2 = null;
        float f6 = 0.0f;
        String str3 = "UNSET";
        String str4 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.hashCode();
            int i6 = -1;
            switch (nextName.hashCode()) {
                case -995424086:
                    if (nextName.equals("parent")) {
                        i6 = z ? 1 : 0;
                        break;
                    }
                    break;
                case -903568142:
                    if (nextName.equals("shapes")) {
                        i6 = i2;
                        break;
                    }
                    break;
                case 104:
                    if (nextName.equals("h")) {
                        i6 = i;
                        break;
                    }
                    break;
                case 116:
                    if (nextName.equals("t")) {
                        i6 = 3;
                        break;
                    }
                    break;
                case AdEventType.AD_MINI_APP /* 119 */:
                    if (nextName.equals(IAdInterListener.AdReqParam.WIDTH)) {
                        i6 = 4;
                        break;
                    }
                    break;
                case 3177:
                    if (nextName.equals("cl")) {
                        i6 = 5;
                        break;
                    }
                    break;
                case 3233:
                    if (nextName.equals("ef")) {
                        i6 = 6;
                        break;
                    }
                    break;
                case 3324:
                    if (nextName.equals(LiveConfigKey.HIGH)) {
                        i6 = 7;
                        break;
                    }
                    break;
                case 3367:
                    if (nextName.equals(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP)) {
                        i6 = 8;
                        break;
                    }
                    break;
                case 3432:
                    if (nextName.equals(MediationConstant.ADN_KS)) {
                        i6 = 9;
                        break;
                    }
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        i6 = 10;
                        break;
                    }
                    break;
                case 3553:
                    if (nextName.equals("op")) {
                        i6 = 11;
                        break;
                    }
                    break;
                case 3664:
                    if (nextName.equals(com.igexin.push.g.q.e)) {
                        i6 = 12;
                        break;
                    }
                    break;
                case 3669:
                    if (nextName.equals("sh")) {
                        i6 = 13;
                        break;
                    }
                    break;
                case 3679:
                    if (nextName.equals("sr")) {
                        i6 = 14;
                        break;
                    }
                    break;
                case 3681:
                    if (nextName.equals("st")) {
                        i6 = 15;
                        break;
                    }
                    break;
                case 3684:
                    if (nextName.equals("sw")) {
                        i6 = 16;
                        break;
                    }
                    break;
                case 3705:
                    if (nextName.equals("tm")) {
                        i6 = 17;
                        break;
                    }
                    break;
                case 3712:
                    if (nextName.equals(TtmlNode.TAG_TT)) {
                        i6 = 18;
                        break;
                    }
                    break;
                case 3717:
                    if (nextName.equals(a.g)) {
                        i6 = 19;
                        break;
                    }
                    break;
                case 104415:
                    if (nextName.equals("ind")) {
                        i6 = 20;
                        break;
                    }
                    break;
                case 108390670:
                    if (nextName.equals("refId")) {
                        i6 = 21;
                        break;
                    }
                    break;
                case 1441620890:
                    if (nextName.equals("masksProperties")) {
                        i6 = 22;
                        break;
                    }
                    break;
            }
            switch (i6) {
                case 0:
                    j2 = jsonReader.nextInt();
                    i = 2;
                    i2 = 1;
                    z = false;
                    break;
                case 1:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        com.byazt.kx.l st = dm.st(jsonReader, reVar);
                        if (st != null) {
                            arrayList3.add(st);
                        }
                    }
                    jsonReader.endArray();
                    i = 2;
                    i2 = 1;
                    z = false;
                    break;
                case 2:
                    f3 = (float) (jsonReader.nextDouble() * com.byazt.fn.lg.st());
                    i = 2;
                    i2 = 1;
                    z = false;
                    break;
                case 3:
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        String nextName2 = jsonReader.nextName();
                        nextName2.hashCode();
                        if (nextName2.equals("a")) {
                            jsonReader.beginArray();
                            if (jsonReader.hasNext()) {
                                vVar = ix.st(jsonReader, reVar);
                            }
                            while (jsonReader.hasNext()) {
                                jsonReader.skipValue();
                            }
                            jsonReader.endArray();
                        } else if (!nextName2.equals(com.kuaishou.weapon.p0.t.t)) {
                            jsonReader.skipValue();
                        } else {
                            mVar = k.re(jsonReader, reVar);
                        }
                    }
                    jsonReader.endObject();
                    i = 2;
                    i2 = 1;
                    z = false;
                    break;
                case 4:
                    f2 = (float) (jsonReader.nextDouble() * com.byazt.fn.lg.st());
                    i = 2;
                    i2 = 1;
                    z = false;
                    break;
                case 5:
                    str4 = jsonReader.nextString();
                    i = 2;
                    i2 = 1;
                    break;
                case 6:
                    jsonReader.beginArray();
                    ArrayList arrayList4 = new ArrayList();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        while (jsonReader.hasNext()) {
                            String nextName3 = jsonReader.nextName();
                            nextName3.hashCode();
                            if (!nextName3.equals("nm")) {
                                if (!nextName3.equals(a.g)) {
                                    jsonReader.skipValue();
                                } else {
                                    int nextInt = jsonReader.nextInt();
                                    if (nextInt == 29) {
                                        stVar = eb.st(jsonReader, reVar);
                                    } else if (nextInt == 25) {
                                        mVar2 = new v().st(jsonReader, reVar);
                                    }
                                }
                            } else {
                                arrayList4.add(jsonReader.nextString());
                            }
                        }
                        jsonReader.endObject();
                    }
                    jsonReader.endArray();
                    reVar.st("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: ".concat(String.valueOf(arrayList4)));
                    i = 2;
                    i2 = 1;
                    break;
                case 7:
                    z2 = jsonReader.nextBoolean();
                    i = 2;
                    i2 = 1;
                    break;
                case 8:
                    f6 = (float) jsonReader.nextDouble();
                    i = 2;
                    i2 = 1;
                    break;
                case 9:
                    slVar = l.st(jsonReader, reVar);
                    i = 2;
                    i2 = 1;
                    break;
                case 10:
                    str3 = jsonReader.nextString();
                    i = 2;
                    i2 = 1;
                    break;
                case 11:
                    f4 = (float) jsonReader.nextDouble();
                    i = 2;
                    i2 = 1;
                    break;
                case 12:
                    i5 = Color.parseColor(jsonReader.nextString());
                    i = 2;
                    i2 = 1;
                    break;
                case 13:
                    i4 = (int) (jsonReader.nextInt() * com.byazt.fn.lg.st());
                    i = 2;
                    i2 = 1;
                    break;
                case 14:
                    f5 = (float) jsonReader.nextDouble();
                    i = 2;
                    i2 = 1;
                    break;
                case 15:
                    f = (float) jsonReader.nextDouble();
                    i = 2;
                    i2 = 1;
                    break;
                case 16:
                    i3 = (int) (jsonReader.nextInt() * com.byazt.fn.lg.st());
                    break;
                case 17:
                    ixVar3 = k.st(jsonReader, reVar, z);
                    break;
                case 18:
                    int nextInt2 = jsonReader.nextInt();
                    if (nextInt2 >= dm.ix.values().length) {
                        reVar.st("Unsupported matte type: ".concat(String.valueOf(nextInt2)));
                        i = 2;
                        i2 = 1;
                        z = false;
                        break;
                    } else {
                        ixVar2 = dm.ix.values()[nextInt2];
                        int i7 = AnonymousClass1.st[ixVar2.ordinal()];
                        if (i7 == i2) {
                            reVar.st("Unsupported matte type: Luma");
                        } else if (i7 == i) {
                            reVar.st("Unsupported matte type: Luma Inverted");
                        }
                        reVar.st(i2);
                        break;
                    }
                case 19:
                    int nextInt3 = jsonReader.nextInt();
                    stVar2 = dm.st.UNKNOWN;
                    if (nextInt3 >= stVar2.ordinal()) {
                        break;
                    } else {
                        stVar2 = dm.st.values()[nextInt3];
                        break;
                    }
                case 20:
                    j = jsonReader.nextInt();
                    break;
                case 21:
                    str2 = jsonReader.nextString();
                    break;
                case 22:
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        arrayList2.add(x.st(jsonReader, reVar));
                    }
                    reVar.st(arrayList2.size());
                    jsonReader.endArray();
                    i = 2;
                    i2 = 1;
                    z = false;
                    break;
                default:
                    jsonReader.skipValue();
                    i = 2;
                    i2 = 1;
                    z = false;
                    break;
            }
        }
        jsonReader.endObject();
        ArrayList arrayList5 = new ArrayList();
        if (f6 > 0.0f) {
            arrayList = arrayList2;
            str = str4;
            arrayList5.add(new com.byazt.zja.st(reVar, valueOf, valueOf, null, 0.0f, Float.valueOf(f6)));
        } else {
            arrayList = arrayList2;
            str = str4;
        }
        if (f4 <= 0.0f) {
            f4 = reVar.mi();
        }
        arrayList5.add(new com.byazt.zja.st(reVar, valueOf2, valueOf2, null, f6, Float.valueOf(f4)));
        arrayList5.add(new com.byazt.zja.st(reVar, valueOf, valueOf, null, f4, Float.valueOf(Float.MAX_VALUE)));
        if (str3.endsWith(".ai") || "ai".equals(str)) {
            reVar.st("Convert your Illustrator layers to shape layers.");
        }
        return new com.byazt.gj.dm(arrayList3, reVar, str3, j, stVar2, j2, str2, arrayList, slVar, i3, i4, i5, f5, f, f2, f3, mVar, vVar, arrayList5, ixVar2, ixVar3, z2, stVar, mVar2);
    }
}
