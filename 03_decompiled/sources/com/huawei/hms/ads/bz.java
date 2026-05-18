package com.huawei.hms.ads;

import com.huawei.openalliance.ad.inter.data.AdContentData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class bz {
    private static final String Code = "H5DslUtils";

    private static List<Integer> Code(List<Integer> list, List<Integer> list2) {
        if (com.huawei.openalliance.ad.utils.ag.Code(list) || com.huawei.openalliance.ad.utils.ag.Code(list2)) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : list) {
            Iterator<Integer> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().intValue() == num.intValue()) {
                    arrayList.add(num);
                    break;
                }
            }
        }
        return arrayList;
    }

    public static void Code(String str, AdContentData adContentData) {
        String str2;
        List<Integer> q;
        int i;
        if (adContentData == null) {
            return;
        }
        try {
            str2 = new JSONObject(str).optString("type");
        } catch (Throwable unused) {
            fh.I(Code, "get action type error");
            str2 = "";
        }
        if (com.huawei.openalliance.ad.utils.bc.Code(str2)) {
            return;
        }
        q = adContentData.q();
        str2.hashCode();
        switch (str2) {
            case "AG":
                fh.V(Code, "open ag");
                q = Code(q, (List<Integer>) Arrays.asList(2, 8, 9));
                break;
            case "APP":
                fh.V(Code, "open app");
                i = 3;
                q = Collections.singletonList(Integer.valueOf(i));
                break;
            case "WEB":
                fh.V(Code, "open web");
                i = 4;
                q = Collections.singletonList(Integer.valueOf(i));
                break;
            default:
                fh.V(Code, "illegal type, do nothing");
                break;
        }
        adContentData.B(q);
    }
}
