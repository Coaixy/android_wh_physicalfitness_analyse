package com.huawei.hms.ads;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.huawei.hms.framework.common.BundleUtil;
import com.huawei.openalliance.ad.beans.inner.AnalysisEventReport;
import com.huawei.openalliance.ad.inter.data.AdContentData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class jr extends jv {
    public static final String Code = "1";
    private View F;
    private boolean S;

    public jr(Context context, AdContentData adContentData, View view) {
        super(context, adContentData);
        this.S = false;
        this.F = view;
        if (view == null || view.getAlpha() >= 1.0f) {
            return;
        }
        this.S = true;
    }

    private void Code(Rect rect, String str) {
        AnalysisEventReport analysisEventReport = new AnalysisEventReport();
        analysisEventReport.V(com.huawei.openalliance.ad.beans.inner.a.D);
        analysisEventReport.Z(this.F.getClass().getSimpleName() + BundleUtil.UNDERLINE_TAG + str);
        analysisEventReport.B(String.valueOf(this.F.getAlpha()));
        analysisEventReport.C(String.valueOf(rect.width()));
        analysisEventReport.S(String.valueOf(rect.height()));
        this.B.Code(this.I, analysisEventReport, this.Z);
    }

    @Override // com.huawei.hms.ads.jv
    public boolean Code() {
        if (this.F == null) {
            return false;
        }
        if (this.S) {
            Rect rect = new Rect();
            this.F.getGlobalVisibleRect(rect);
            Code(rect, "1");
            return true;
        }
        jv jvVar = this.C;
        if (jvVar != null) {
            return jvVar.Code();
        }
        return false;
    }
}
