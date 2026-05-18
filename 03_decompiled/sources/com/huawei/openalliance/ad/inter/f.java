package com.huawei.openalliance.ad.inter;

import android.content.Context;
import com.huawei.hms.ads.jk;
import com.huawei.openalliance.ad.constant.v;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.inter.data.AdEventRecord;
import com.huawei.openalliance.ad.inter.data.AdEventType;
import com.huawei.openalliance.ad.inter.data.MaterialClickInfo;
import com.huawei.openalliance.ad.utils.ag;
import com.huawei.openalliance.ad.utils.z;
import java.util.List;

@com.huawei.openalliance.ad.annotations.b
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class f {
    private static f Code;
    private static final byte[] V = new byte[0];
    private Context I;

    private f(Context context) {
        this.I = context.getApplicationContext();
    }

    @com.huawei.openalliance.ad.annotations.b
    public static f Code(Context context) {
        return V(context);
    }

    private static f V(Context context) {
        f fVar;
        synchronized (V) {
            try {
                if (Code == null) {
                    Code = new f(context);
                }
                fVar = Code;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    private void Code(AdContentData adContentData, Long l, boolean z) {
        if (adContentData == null) {
            return;
        }
        adContentData.I(String.valueOf(z.Code()));
        jk.Code(this.I, adContentData, (String) null, l, Boolean.valueOf(z));
    }

    private void Code(com.huawei.openalliance.ad.inter.data.d dVar, Long l, boolean z) {
        Code(dVar.q(), l, z);
        jk.Code(this.I, dVar.q(), Long.valueOf(Math.min(dVar.j() - dVar.i(), dVar.x())), Integer.valueOf(dVar.y()), (Integer) 7, l, Boolean.valueOf(z));
    }

    @com.huawei.openalliance.ad.annotations.b
    public void Code(List<AdEventRecord> list) {
        com.huawei.openalliance.ad.inter.data.d Code2;
        if (ag.Code(list)) {
            return;
        }
        int size = list.size();
        int i = 0;
        while (i < size) {
            AdEventRecord adEventRecord = list.get(i);
            if (adEventRecord != null && (Code2 = adEventRecord.Code()) != null && Code2.H()) {
                String Z = adEventRecord.Z();
                Long valueOf = Long.valueOf(adEventRecord.B() == null ? z.Code() : adEventRecord.B().longValue());
                boolean z = i >= size + (-1);
                if ("imp".equalsIgnoreCase(Z)) {
                    Code(Code2, valueOf, z);
                } else if (AdEventType.SHOW_START.equalsIgnoreCase(Z)) {
                    Code(Code2.q(), valueOf, z);
                } else if ("click".equalsIgnoreCase(Z)) {
                    MaterialClickInfo materialClickInfo = new MaterialClickInfo();
                    materialClickInfo.B((Integer) 1);
                    jk.Code(this.I, Code2.q(), null, 0, 0, v.D, 12, null, valueOf, Boolean.valueOf(z), materialClickInfo);
                } else if ("intentSuccess".equalsIgnoreCase(Z)) {
                    jk.Code(this.I, Code2.q(), "intentSuccess", (Integer) 1, (Integer) null, valueOf, Boolean.valueOf(z));
                }
            }
            i++;
        }
    }
}
