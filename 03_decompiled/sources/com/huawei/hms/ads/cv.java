package com.huawei.hms.ads;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.hihonor.android.util.HwNotchSizeUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class cv extends cs {
    private static final String B = "true";
    private static final String C = "156";
    private static final String I = "HnDeviceImpl";
    private static final byte[] S = new byte[0];
    private static da Z;

    private cv(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String F() {
        String V = V("msc.build.platform.version");
        this.V.V(V);
        return V;
    }

    private static da I(Context context) {
        da daVar;
        synchronized (S) {
            try {
                if (Z == null) {
                    Z = new cv(context);
                }
                daVar = Z;
            } catch (Throwable th) {
                throw th;
            }
        }
        return daVar;
    }

    public static da V(Context context) {
        return I(context);
    }

    @Override // com.huawei.hms.ads.cr, com.huawei.hms.ads.da
    public boolean B() {
        return !TextUtils.isEmpty(Z());
    }

    @Override // com.huawei.hms.ads.cr, com.huawei.hms.ads.da
    public String C() {
        return com.huawei.openalliance.ad.utils.bg.Code(com.huawei.openalliance.ad.utils.n.V);
    }

    @Override // com.huawei.hms.ads.cr, com.huawei.hms.ads.da
    public int Code(View view) {
        StringBuilder sb;
        try {
            if (!HwNotchSizeUtil.hasNotchInScreen()) {
                return 0;
            }
            int[] notchSize = HwNotchSizeUtil.getNotchSize();
            if (notchSize.length >= 2) {
                return notchSize[1];
            }
            return 0;
        } catch (Exception e) {
            e = e;
            sb = new StringBuilder();
            sb.append("getNotchHeight error:");
            sb.append(e.getClass().getSimpleName());
            fh.I(I, sb.toString());
            return 0;
        } catch (Throwable th) {
            e = th;
            sb = new StringBuilder();
            sb.append("getNotchHeight error:");
            sb.append(e.getClass().getSimpleName());
            fh.I(I, sb.toString());
            return 0;
        }
    }

    @Override // com.huawei.hms.ads.cr, com.huawei.hms.ads.da
    public boolean S() {
        return "true".equalsIgnoreCase(com.huawei.openalliance.ad.utils.bg.Code("msc.pure_mode.enable"));
    }

    @Override // com.huawei.hms.ads.cr, com.huawei.hms.ads.da
    public String Z() {
        String C2 = this.V.C();
        if (TextUtils.isEmpty(C2)) {
            C2 = F();
        } else {
            com.huawei.openalliance.ad.utils.i.I(new Runnable() { // from class: com.huawei.hms.ads.cv.1
                @Override // java.lang.Runnable
                public void run() {
                    cv.this.F();
                }
            });
        }
        if (TextUtils.equals(com.huawei.openalliance.ad.constant.x.bg, C2)) {
            return null;
        }
        return C2;
    }

    private String V(String str) {
        String Code = com.huawei.openalliance.ad.utils.bg.Code(str);
        return Code == null ? com.huawei.openalliance.ad.constant.x.bg : Code;
    }

    @Override // com.huawei.hms.ads.cr, com.huawei.hms.ads.da
    public boolean Code() {
        return C.equals(com.huawei.openalliance.ad.utils.bg.Code("msc.config.optb"));
    }
}
