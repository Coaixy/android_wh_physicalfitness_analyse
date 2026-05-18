package com.yfanads.android.libs.thirdpart.lottie.parser;

import android.util.JsonReader;
import com.amap.api.col.p0003nsl.nt;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.hihonor.adsdk.base.mediation.comm.adevent.AdEventType;
import com.kuaishou.weapon.p0.t;
import com.yfanads.android.libs.thirdpart.lottie.LottieComposition;
import com.yfanads.android.libs.thirdpart.lottie.model.animatable.AnimatableFloatValue;
import com.yfanads.android.libs.thirdpart.lottie.model.animatable.AnimatableGradientColorValue;
import com.yfanads.android.libs.thirdpart.lottie.model.animatable.AnimatableIntegerValue;
import com.yfanads.android.libs.thirdpart.lottie.model.animatable.AnimatablePointValue;
import com.yfanads.android.libs.thirdpart.lottie.model.content.GradientStroke;
import com.yfanads.android.libs.thirdpart.lottie.model.content.GradientType;
import com.yfanads.android.libs.thirdpart.lottie.model.content.ShapeStroke;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
class GradientStrokeParser {
    private GradientStrokeParser() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static GradientStroke parse(JsonReader jsonReader, LottieComposition lottieComposition) {
        int i;
        String str;
        String str2 = t.t;
        int i2 = 1;
        ArrayList arrayList = new ArrayList();
        float f = 0.0f;
        String str3 = null;
        GradientType gradientType = null;
        AnimatableGradientColorValue animatableGradientColorValue = null;
        AnimatableIntegerValue animatableIntegerValue = null;
        AnimatablePointValue animatablePointValue = null;
        AnimatablePointValue animatablePointValue2 = null;
        AnimatableFloatValue animatableFloatValue = null;
        ShapeStroke.LineCapType lineCapType = null;
        ShapeStroke.LineJoinType lineJoinType = null;
        AnimatableFloatValue animatableFloatValue2 = null;
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName.getClass();
            switch (nextName.hashCode()) {
                case 100:
                    if (nextName.equals(str2)) {
                        i = 0;
                        break;
                    }
                    i = -1;
                    break;
                case 101:
                    if (nextName.equals(nt.h)) {
                        i = i2;
                        break;
                    }
                    i = -1;
                    break;
                case 103:
                    if (nextName.equals("g")) {
                        i = 2;
                        break;
                    }
                    i = -1;
                    break;
                case 111:
                    if (nextName.equals("o")) {
                        i = 3;
                        break;
                    }
                    i = -1;
                    break;
                case AdEventType.AD_INIT_FAIL /* 115 */:
                    if (nextName.equals("s")) {
                        i = 4;
                        break;
                    }
                    i = -1;
                    break;
                case 116:
                    if (nextName.equals("t")) {
                        i = 5;
                        break;
                    }
                    i = -1;
                    break;
                case AdEventType.AD_MINI_APP /* 119 */:
                    if (nextName.equals(IAdInterListener.AdReqParam.WIDTH)) {
                        i = 6;
                        break;
                    }
                    i = -1;
                    break;
                case 3447:
                    if (nextName.equals("lc")) {
                        i = 7;
                        break;
                    }
                    i = -1;
                    break;
                case 3454:
                    if (nextName.equals("lj")) {
                        i = 8;
                        break;
                    }
                    i = -1;
                    break;
                case 3487:
                    if (nextName.equals("ml")) {
                        i = 9;
                        break;
                    }
                    i = -1;
                    break;
                case 3519:
                    if (nextName.equals("nm")) {
                        i = 10;
                        break;
                    }
                    i = -1;
                    break;
                default:
                    i = -1;
                    break;
            }
            switch (i) {
                case 0:
                    str = str2;
                    jsonReader.beginArray();
                    while (jsonReader.hasNext()) {
                        jsonReader.beginObject();
                        AnimatableFloatValue animatableFloatValue3 = null;
                        String str4 = null;
                        while (jsonReader.hasNext()) {
                            String nextName2 = jsonReader.nextName();
                            nextName2.getClass();
                            if (nextName2.equals("n")) {
                                str4 = jsonReader.nextString();
                            } else if (nextName2.equals("v")) {
                                animatableFloatValue3 = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                            } else {
                                jsonReader.skipValue();
                            }
                        }
                        jsonReader.endObject();
                        if (str4.equals("o")) {
                            animatableFloatValue2 = animatableFloatValue3;
                        } else if (str4.equals(str) || str4.equals("g")) {
                            arrayList.add(animatableFloatValue3);
                        }
                    }
                    jsonReader.endArray();
                    if (arrayList.size() == 1) {
                        arrayList.add((AnimatableFloatValue) arrayList.get(0));
                    }
                    i2 = 1;
                    break;
                case 1:
                    str = str2;
                    animatablePointValue2 = AnimatableValueParser.parsePoint(jsonReader, lottieComposition);
                    break;
                case 2:
                    str = str2;
                    jsonReader.beginObject();
                    int i3 = -1;
                    while (jsonReader.hasNext()) {
                        String nextName3 = jsonReader.nextName();
                        nextName3.getClass();
                        if (nextName3.equals("k")) {
                            animatableGradientColorValue = AnimatableValueParser.parseGradientColor(jsonReader, lottieComposition, i3);
                        } else if (nextName3.equals("p")) {
                            i3 = jsonReader.nextInt();
                        } else {
                            jsonReader.skipValue();
                        }
                    }
                    jsonReader.endObject();
                    break;
                case 3:
                    animatableIntegerValue = AnimatableValueParser.parseInteger(jsonReader, lottieComposition);
                    continue;
                case 4:
                    animatablePointValue = AnimatableValueParser.parsePoint(jsonReader, lottieComposition);
                    continue;
                case 5:
                    str = str2;
                    if (jsonReader.nextInt() != i2) {
                        gradientType = GradientType.Radial;
                        break;
                    } else {
                        gradientType = GradientType.Linear;
                        break;
                    }
                case 6:
                    animatableFloatValue = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                    continue;
                case 7:
                    str = str2;
                    lineCapType = ShapeStroke.LineCapType.values()[jsonReader.nextInt() - i2];
                    break;
                case 8:
                    str = str2;
                    lineJoinType = ShapeStroke.LineJoinType.values()[jsonReader.nextInt() - i2];
                    break;
                case 9:
                    str = str2;
                    f = (float) jsonReader.nextDouble();
                    break;
                case 10:
                    str3 = jsonReader.nextString();
                    continue;
                default:
                    jsonReader.skipValue();
                    continue;
            }
            str2 = str;
        }
        return new GradientStroke(str3, gradientType, animatableGradientColorValue, animatableIntegerValue, animatablePointValue, animatablePointValue2, animatableFloatValue, lineCapType, lineJoinType, f, arrayList, animatableFloatValue2);
    }
}
