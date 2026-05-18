package com.kwad.components.ad.nativead.monitor;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.ksad.json.annotation.KsJson;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.c;
import com.kwad.sdk.commercial.c.a;
import com.kwad.sdk.commercial.d;
import com.kwad.sdk.service.ServiceProvider;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import java.io.Serializable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class NativeAdMonitor {

    @KsJson
    public static class NativeReportMsg extends a implements Serializable {
        public static final long serialVersionUID = 478072683065430299L;
        public String containerName;
        public String containerType;
        public int height;
        public int state;
        public int width;

        public static NativeReportMsg obtain() {
            return new NativeReportMsg();
        }

        public NativeReportMsg setContainerName(String str) {
            this.containerName = str;
            return this;
        }

        public NativeReportMsg setContainerType(String str) {
            this.containerType = str;
            return this;
        }

        public NativeReportMsg setHeight(int i) {
            this.height = i;
            return this;
        }

        public NativeReportMsg setState(int i) {
            this.state = i;
            return this;
        }

        public NativeReportMsg setWidth(int i) {
            this.width = i;
            return this;
        }
    }

    public static void a(ViewGroup viewGroup, int i) {
        int height;
        int width;
        String str = "";
        if (viewGroup != null) {
            try {
                str = viewGroup.getClass().getName();
                height = viewGroup.getHeight();
                width = viewGroup.getWidth();
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
                return;
            }
        } else {
            height = 0;
            width = 0;
        }
        if (viewGroup instanceof FrameLayout) {
            a("frameLayout", str, i, height, width);
            return;
        }
        if (viewGroup instanceof LinearLayout) {
            a("linearLayout", str, i, height, width);
        } else if (viewGroup instanceof RelativeLayout) {
            a("relativeLayout", str, i, height, width);
        } else {
            a("unknown", str, i, height, width);
        }
    }

    private static void c(a aVar) {
        try {
            c.d(d.Ij().dm(ILoggerReporter.Category.APM_LOG).g(0.01d).P("ad_sdk_native_container_monitor", CommonConstant.ReqAccessTokenParam.STATE_LABEL).b(BusinessType.AD_NATIVE).A(aVar).a(com.kwai.adclient.kscommerciallogger.model.a.btr));
        } catch (Exception e) {
            com.kwad.sdk.core.d.c.e("reportNativeContainerLog", e.toString());
        }
    }

    public static void fA() {
        c(NativeReportMsg.obtain().setState(7));
    }

    public static void fz() {
        c(NativeReportMsg.obtain().setState(6));
    }

    private static void a(String str, String str2, int i, int i2, int i3) {
        c(NativeReportMsg.obtain().setContainerType(str).setContainerName(str2).setState(i).setHeight(i2).setWidth(i3));
    }
}
