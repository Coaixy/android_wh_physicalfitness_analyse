package com.miui.zeus.mimo.sdk;

import android.view.ViewGroup;
import com.miui.zeus.mimo.sdk.ADParams;
import com.miui.zeus.mimo.sdk.ad.template.TemplateAdImpl;
import com.miui.zeus.mimo.sdk.ad.template.TemplateUIController;
import com.miui.zeus.mimo.sdk.base.BaseAd;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class TemplateAd extends BaseAd<TemplateAdImpl> {

    public interface TemplateAdInteractionListener {
        void onAdClick();

        void onAdDismissed();

        void onAdRenderFailed(int i, String str);

        void onAdShow();
    }

    public interface TemplateAdLoadListener {
        void onAdLoadFailed(int i, String str);

        void onAdLoaded();
    }

    public interface TemplateDownLoadListener extends m3 {
        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onDownloadCancel();

        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onDownloadFailed(int i);

        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onDownloadFinished();

        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onDownloadPaused();

        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onDownloadProgressUpdated(int i);

        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onDownloadStarted();

        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onInstallFailed(int i);

        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onInstallStart();

        @Override // com.miui.zeus.mimo.sdk.m3
        /* synthetic */ void onInstallSuccess();
    }

    public TemplateAd() {
        this.mAdImpl = new TemplateAdImpl();
    }

    public void destroy() {
        ((TemplateAdImpl) this.mAdImpl).b();
    }

    @Deprecated
    public void load(String str, TemplateAdLoadListener templateAdLoadListener) {
        ((TemplateAdImpl) this.mAdImpl).a(new ADParams.Builder().setUpId(str).build(), templateAdLoadListener);
    }

    public void loadAd(ADParams aDParams, TemplateAdLoadListener templateAdLoadListener) {
        ((TemplateAdImpl) this.mAdImpl).a(aDParams, templateAdLoadListener);
    }

    public void setDownloadListener(TemplateDownLoadListener templateDownLoadListener) {
        TemplateAdImpl templateAdImpl = (TemplateAdImpl) this.mAdImpl;
        templateAdImpl.d = templateDownLoadListener;
        TemplateUIController templateUIController = templateAdImpl.n;
        if (templateUIController != null) {
            templateUIController.g = templateDownLoadListener;
            c3 c3Var = templateUIController.f;
            if (c3Var != null) {
                c3Var.setDownloadListener(templateDownLoadListener);
            }
        }
    }

    @Deprecated
    public void show(ViewGroup viewGroup, TemplateAdInteractionListener templateAdInteractionListener) {
        ((TemplateAdImpl) this.mAdImpl).a(viewGroup, templateAdInteractionListener);
    }

    public void showAd(ViewGroup viewGroup, TemplateAdInteractionListener templateAdInteractionListener) {
        ((TemplateAdImpl) this.mAdImpl).a(viewGroup, templateAdInteractionListener);
    }
}
