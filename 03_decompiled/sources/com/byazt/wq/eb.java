package com.byazt.wq;

import com.tencent.smtt.sdk.TbsListener;
import org.json.JSONArray;

@com.byazt.od.st(st = {0, 1, 1736, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class eb {
    public final float[] ix;
    public final int[] l;
    public final String st;

    public eb(String str, JSONArray jSONArray, JSONArray jSONArray2) {
        this.st = str;
        this.ix = new float[jSONArray.length()];
        this.l = new int[jSONArray2.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            this.ix[i] = (float) jSONArray.optDouble(i);
        }
        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
            this.l[i2] = jSONArray2.optInt(i2);
        }
    }

    public int st(float f) {
        int[] iArr;
        int i;
        float[] fArr = this.ix;
        int i2 = -1;
        if (fArr == null || fArr.length == 0 || (iArr = this.l) == null || iArr.length == 0) {
            return -1;
        }
        int length = fArr.length;
        int i3 = 0;
        while (i3 < length) {
            float[] fArr2 = this.ix;
            float f2 = fArr2[i3];
            if (f > f2 && (i = i3 + 1) < length && f <= fArr2[i]) {
                int[] iArr2 = this.l;
                return i3 < iArr2.length ? iArr2[i3] : i2;
            }
            if (i3 == length - 1 && f > f2) {
                i2 = this.l[i3];
            }
            i3++;
        }
        return i2;
    }
}
