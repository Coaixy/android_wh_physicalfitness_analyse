package com.byazt.lv;

import android.hardware.SensorManager;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 982, 18})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class l {
    public static float[] st(List<Float> list, List<Float> list2, List<Float> list3, List<Float> list4, List<Float> list5, List<Float> list6) {
        int i = 3;
        int min = Math.min(list.size(), list4.size());
        float f = 0.0f;
        char c = 0;
        float f2 = 0.0f;
        float f3 = 0.0f;
        int i2 = 0;
        while (i2 < min) {
            Float f4 = list.get(i2);
            Float f5 = list2.get(i2);
            Float f6 = list3.get(i2);
            Float f7 = list4.get(i2);
            Float f8 = list5.get(i2);
            Float f9 = list6.get(i2);
            if (f4 == null || f5 == null || f6 == null || f7 == null || f8 == null || f9 == null) {
                break;
            }
            float floatValue = f4.floatValue();
            float floatValue2 = f5.floatValue();
            float floatValue3 = f6.floatValue();
            float[] fArr = new float[i];
            fArr[c] = floatValue;
            fArr[1] = floatValue2;
            fArr[2] = floatValue3;
            float floatValue4 = f7.floatValue();
            float floatValue5 = f8.floatValue();
            float floatValue6 = f9.floatValue();
            float[] fArr2 = new float[i];
            fArr2[c] = floatValue4;
            fArr2[1] = floatValue5;
            fArr2[2] = floatValue6;
            float[] fArr3 = new float[9];
            SensorManager.getRotationMatrix(fArr3, null, fArr, fArr2);
            SensorManager.getOrientation(fArr3, new float[i]);
            f += (((float) Math.toDegrees(r14[c])) + 360.0f) % 360.0f;
            f2 += (((float) Math.toDegrees(r14[1])) + 360.0f) % 360.0f;
            f3 += (((float) Math.toDegrees(r14[2])) + 360.0f) % 360.0f;
            i2++;
            min = min;
            i = 3;
            c = 0;
        }
        int i3 = min;
        float f10 = f2;
        if (i3 == 0) {
            return new float[]{0.0f, 0.0f, 0.0f};
        }
        float f11 = i3;
        return new float[]{f / f11, f10 / f11, f3 / f11};
    }

    @NonNull
    public static int[][] st(List<JSONObject> list, long j, long j2) throws JSONException {
        int size = list.size();
        double[] dArr = new double[size];
        double[] dArr2 = new double[size];
        double[] dArr3 = new double[size];
        for (int i = 0; i < size; i++) {
            JSONArray optJSONArray = list.get(i).optJSONArray("val");
            if (optJSONArray != null && optJSONArray.length() == 3) {
                dArr[i] = optJSONArray.getDouble(0);
                dArr2[i] = optJSONArray.getDouble(1);
                dArr3[i] = optJSONArray.getDouble(2);
            }
        }
        return new int[][]{st(dArr, j), st(dArr2, j2), st(dArr3, j2)};
    }

    @NonNull
    public static int[] st(double[] dArr, long j) {
        if (j > 0 && j <= 360) {
            int[] iArr = new int[(int) (360 / j)];
            for (double d : dArr) {
                int i = (int) (d / j);
                iArr[i] = iArr[i] + 1;
            }
            return iArr;
        }
        return new int[0];
    }

    @NonNull
    public static int[] st(LinkedList<JSONObject> linkedList, int i) {
        int[] iArr = new int[i];
        if (linkedList != null && !linkedList.isEmpty()) {
            int optLong = (int) (((linkedList.get(linkedList.size() - 1).optLong("t", 0L) / 1000) / 60) / 60);
            Iterator<JSONObject> it = linkedList.iterator();
            while (it.hasNext()) {
                int optLong2 = optLong - ((int) (((it.next().optLong("t", 0L) / 1000) / 60) / 60));
                if (optLong2 >= 0 && optLong2 < i) {
                    iArr[optLong2] = iArr[optLong2] + 1;
                }
            }
        }
        return iArr;
    }
}
