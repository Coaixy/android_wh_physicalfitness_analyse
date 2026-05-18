package com.huawei.hms.ads;

import android.content.Context;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ks {
    private static final String Code = "ks";

    public static kr Code(Context context, AdContentData adContentData, Map<String, String> map) {
        if (context == null || adContentData == null || map == null) {
            return new km();
        }
        List<kr> Code2 = Code(context, adContentData, map, adContentData.q());
        if (com.huawei.openalliance.ad.utils.ag.Code(Code2)) {
            return new km();
        }
        kr krVar = null;
        for (kr krVar2 : Code2) {
            if (krVar != null) {
                krVar.Code(krVar2);
            }
            krVar = krVar2;
        }
        return Code2.get(0);
    }

    private static List<kr> Code(Context context, AdContentData adContentData, Map<String, String> map, List<Integer> list) {
        if (com.huawei.openalliance.ad.utils.ag.Code(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size() + 1);
        Code(context, adContentData, arrayList);
        kr krVar = null;
        for (Integer num : list) {
            switch (num.intValue()) {
                case 0:
                    krVar = new km();
                    break;
                case 1:
                    krVar = new kl(context, adContentData, false, map);
                    break;
                case 2:
                    krVar = new kk(context, adContentData, map);
                    break;
                case 3:
                    krVar = new kb(context, adContentData);
                    break;
                case 4:
                    krVar = new kl(context, adContentData, true, map);
                    break;
                case 5:
                    krVar = new ko(context, adContentData);
                    break;
                case 6:
                    krVar = new kd(context, adContentData);
                    break;
                case 7:
                    krVar = new kc(context, adContentData);
                    break;
                case 8:
                    krVar = new kn(context, adContentData);
                    break;
                case 9:
                    krVar = new kq(context, adContentData);
                    break;
                case 10:
                default:
                    fh.I(Code, "unsupport action:" + num);
                    krVar = null;
                    break;
                case 11:
                    krVar = new ki(context, adContentData);
                    break;
                case 12:
                    krVar = new kf(context, adContentData);
                    break;
                case 13:
                    if (kt.Code(context)) {
                        krVar = new kp(context, adContentData);
                        break;
                    }
                    break;
                case 14:
                    krVar = new kg(context, adContentData, true, map);
                    break;
            }
            if (krVar != null) {
                krVar.I(num.intValue());
                arrayList.add(krVar);
            }
        }
        return arrayList;
    }

    private static void Code(Context context, AdContentData adContentData, List<kr> list) {
        String str = Code;
        fh.V(str, "start add agent action");
        if (adContentData == null || adContentData.S() == null || !com.huawei.openalliance.ad.utils.g.Code(context, adContentData.S().p())) {
            return;
        }
        list.add(new ka(context, adContentData));
        fh.Code(str, "in decouple add agent action success");
    }
}
