package com.byazt.wuy;

import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

@com.byazt.od.st(st = {0, 1, 56, 98})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v {
    public static int st(mi miVar) {
        return (int) miVar.st.st().ix();
    }

    public static byte[] st(int i) {
        return new byte[]{(byte) i, (byte) (i >> 8), (byte) (i >> 16), (byte) (i >> 24)};
    }

    public static int st(byte[] bArr, int i, int i2, dm dmVar) {
        if (i < 2130706432) {
            return i;
        }
        int st = dmVar.st(i);
        byte[] st2 = st(st);
        bArr[i2] = st2[0];
        bArr[i2 + 1] = st2[1];
        bArr[i2 + 2] = st2[2];
        bArr[i2 + 3] = st2[3];
        return st;
    }

    public static void st(byte[] bArr, dm dmVar) throws IOException {
        ix ixVar = new ix(bArr, dmVar);
        ixVar.ix(new ByteArrayInputStream(bArr));
        while (ixVar.l() != 1) {
        }
    }

    public static void st(String str, byte[] bArr, dm dmVar) throws Throwable {
        if (!TextUtils.isEmpty(str) && dmVar.st(str)) {
            if (str.equals("AndroidManifest.xml")) {
                st(bArr, dmVar);
                return;
            }
            if ((str.endsWith(".xml") && str.startsWith("res/")) || TextUtils.equals(str, "AndroidManifest.xml")) {
                st(bArr, dmVar);
            } else if (str.equals("resources.arsc")) {
                new st(bArr, dmVar).st();
            }
        }
    }

    public static void st(int i, byte[] bArr, int[] iArr, int i2, HashMap<Integer, Integer> hashMap) {
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = iArr[(i4 * 5) + 1];
            if (hashMap.containsKey(Integer.valueOf(i5))) {
                if (i3 == -1) {
                    i3 = i4;
                }
                int i6 = (i4 * 20) + i;
                hashMap2.put(Integer.valueOf(i4), Arrays.copyOfRange(bArr, i6, i6 + 20));
                Integer num = hashMap.get(Integer.valueOf(i5));
                num.intValue();
                hashMap3.put(num, Integer.valueOf(i4));
            }
        }
        ArrayList arrayList = new ArrayList(hashMap3.keySet());
        Collections.sort(arrayList);
        Iterator it = arrayList.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            Integer num2 = (Integer) hashMap3.get((Integer) it.next());
            num2.intValue();
            byte[] bArr2 = (byte[]) hashMap2.get(num2);
            System.arraycopy(bArr2, 0, bArr, ((i7 + i3) * 20) + i, bArr2.length);
            i7++;
        }
    }
}
