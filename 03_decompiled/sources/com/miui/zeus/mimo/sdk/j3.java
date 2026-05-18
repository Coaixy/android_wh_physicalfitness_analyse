package com.miui.zeus.mimo.sdk;

import android.view.View;
import android.view.ViewGroup;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.ad.template.TemplateUIController;
import com.miui.zeus.mimo.sdk.bean.MimoAdInfo;
import com.miui.zeus.mimo.sdk.common.ViewMeasureHelper;
import com.miui.zeus.mimo.sdk.diagnosis.DiagnosisStep;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;
import com.miui.zeus.mimo.sdk.utils.error.MimoAdError;
import com.miui.zeus.mimo.sdk.view.AdImpressMonitor;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class j3 implements TemplateUIController.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TemplateUIController f6761a;

    public class a implements AdImpressMonitor.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f6762a;
        public final /* synthetic */ c3 b;

        public a(View view, c3 c3Var) {
            this.f6762a = view;
            this.b = c3Var;
        }

        @Override // com.miui.zeus.mimo.sdk.view.AdImpressMonitor.a
        public void onAdShow() {
            int width = this.f6762a.getWidth();
            int height = this.f6762a.getHeight();
            int requestMinWidth = this.b.getRequestMinWidth();
            int requestMinHeight = this.b.getRequestMinHeight();
            if (width < 0 || height < 0 || requestMinWidth < 0 || requestMinHeight < 0) {
                return;
            }
            if (width < requestMinWidth || height < requestMinHeight) {
                j3.this.f6761a.a(MimoAdError.ERROR_3001, h4.a(DiagnosisStep.KEY_EXCEPTION_WHEN_CREATE_AD_VIEW, new Throwable(ijiami_1011.s.s.s.d(new byte[]{84, 5, 17, SignedBytes.MAX_POWER_OF_TWO, 95, 79, 4, 69, 91, 67, Ascii.ETB, 8, 90, Ascii.NAK, 17, 94, 87, 65, 2, 13}, "5a1365"))));
                return;
            }
            this.b.getRootAdView().setVisibility(0);
            TemplateUIController templateUIController = j3.this.f6761a;
            View view = this.f6762a;
            ViewMeasureHelper viewMeasureHelper = new ViewMeasureHelper(templateUIController.f6628a, null, null, null, true, true, false);
            m.b(ijiami_1011.s.s.s.d(new byte[]{55, 83, 85, 65, 93, 87, Ascii.NAK, 0, 103, 121, 116, 9, 13, 66, 74, 94, 93, 90, 4, Ascii.ETB}, "c68116"), ijiami_1011.s.s.s.d(new byte[]{13, 89, 77, 8, 82, 78, 55, 12, 87, 71, 116, Ascii.DC4, 6, 87, 77, 4, 80}, "c69a47"));
            view.setTag(Boolean.TRUE);
            MimoAdInfo mimoAdInfo = templateUIController.b;
            mimoAdInfo.V = true;
            b.a(AdEvent.VIEW, mimoAdInfo, (i6) null, f6.a(templateUIController.c, viewMeasureHelper.f6668a));
            d3 d3Var = templateUIController.h;
            if (d3Var != null) {
                d3Var.onAdShow();
            }
            b.c(templateUIController.d);
        }
    }

    public j3(TemplateUIController templateUIController) {
        this.f6761a = templateUIController;
    }

    public void a(Throwable th) {
        this.f6761a.a(MimoAdError.ERROR_3001, h4.a(DiagnosisStep.KEY_EXCEPTION_WHEN_CREATE_AD_VIEW, th));
    }

    public void a(c3 c3Var) {
        TemplateUIController templateUIController = this.f6761a;
        ViewGroup viewGroup = templateUIController.f6628a;
        if (viewGroup == null || templateUIController.f == null) {
            templateUIController.a(MimoAdError.ERROR_3001, h4.a(DiagnosisStep.KEY_EXCEPTION_WHEN_CREATE_AD_VIEW, new Exception(ijiami_1011.s.s.s.d(new byte[]{15, 117, 94, 90, 77, 3, Ascii.EM, 17, Ascii.DC2, 13, 10, 70, 12, 67, 93, 88, 69, 26, 3, 4, 65, 85, 118, 2, 43, 88, 87, 91, Ascii.EM, 91, 92, 69, 92, 69, 91, 10}, "b6149f"))));
            return;
        }
        templateUIController.f = c3Var;
        viewGroup.removeAllViews();
        View rootAdView = c3Var.getRootAdView();
        this.f6761a.f6628a.addView(rootAdView);
        TemplateUIController templateUIController2 = this.f6761a;
        AdImpressMonitor adImpressMonitor = templateUIController2.j;
        if (adImpressMonitor != null) {
            templateUIController2.i.removeCallbacks(adImpressMonitor);
        }
        AdImpressMonitor adImpressMonitor2 = this.f6761a.j;
        if (adImpressMonitor2 != null) {
            View rootAdView2 = c3Var.getRootAdView();
            adImpressMonitor2.e = new a(rootAdView, c3Var);
            adImpressMonitor2.f = rootAdView2;
            TemplateUIController templateUIController3 = this.f6761a;
            templateUIController3.i.post(templateUIController3.j);
        }
    }
}
