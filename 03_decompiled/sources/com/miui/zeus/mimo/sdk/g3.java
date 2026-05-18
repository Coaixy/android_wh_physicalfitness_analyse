package com.miui.zeus.mimo.sdk;

import com.miui.zeus.mimo.sdk.ad.template.TemplateAdWebView;
import com.miui.zeus.mimo.sdk.ad.template.TemplateUIController;
import com.miui.zeus.mimo.sdk.click.ClickAreaType;
import com.miui.zeus.mimo.sdk.click.CommonActionHandler;
import com.miui.zeus.mimo.sdk.track.info.AdEvent;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class g3 implements CommonActionHandler.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClickAreaType f6719a;
    public final /* synthetic */ TemplateAdWebView b;

    public g3(TemplateAdWebView templateAdWebView, ClickAreaType clickAreaType) {
        this.b = templateAdWebView;
        this.f6719a = clickAreaType;
    }

    @Override // com.miui.zeus.mimo.sdk.click.CommonActionHandler.c
    public void a(boolean z) {
        d3 d3Var;
        TemplateAdWebView templateAdWebView = this.b;
        TemplateAdWebView.a(templateAdWebView, AdEvent.CLICK, z ? ClickAreaType.TYPE_CPM_BUTTON : this.f6719a, templateAdWebView.getRootAdView());
        TemplateUIController.a aVar = this.b.c;
        if (aVar != null) {
            TemplateUIController templateUIController = ((j3) aVar).f6761a;
            if (templateUIController.b == null || (d3Var = templateUIController.h) == null) {
                return;
            }
            d3Var.onAdClick();
        }
    }
}
