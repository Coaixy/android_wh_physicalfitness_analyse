package com.yfanads.android.custom;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.yfanads.ads.R;
import com.yfanads.android.callback.BaseAdapterEvent;
import com.yfanads.android.core.e;
import com.yfanads.android.core.f;
import com.yfanads.android.core.h;
import com.yfanads.android.core.k;
import com.yfanads.android.core.shop.YFShopMallSetting;
import com.yfanads.android.custom.ShopMallCustomAdapter;
import com.yfanads.android.custom.view.AdShopMallHolder;
import com.yfanads.android.custom.view.CustomByDialog;
import com.yfanads.android.custom.view.FloatingIconDialog;
import com.yfanads.android.model.YFAdError;
import com.yfanads.android.model.template.ShopMallTemplateData;
import com.yfanads.android.template.TemplateRes;
import com.yfanads.android.utils.YFAdsConst;
import com.yfanads.android.utils.YFLog;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class ShopMallCustomAdapter extends k {
    private FloatingIconDialog floatingIconDialog;
    private boolean hasClose;
    private CustomByDialog redPocketDialog;
    public YFShopMallSetting setting;

    public ShopMallCustomAdapter(YFShopMallSetting yFShopMallSetting) {
        super(yFShopMallSetting);
        this.setting = yFShopMallSetting;
    }

    private void closeFloatingIconDialog() {
        try {
            FloatingIconDialog floatingIconDialog = this.floatingIconDialog;
            if (floatingIconDialog != null) {
                floatingIconDialog.dismiss();
            }
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.tag);
            sb.append(" closeFloatingIconDialog error ");
            f.a(e, sb);
        }
    }

    private void closeRedPocketDialog() {
        try {
            CustomByDialog customByDialog = this.redPocketDialog;
            if (customByDialog != null) {
                customByDialog.dismiss();
            }
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.tag);
            sb.append(" closeFloatingIconDialog error ");
            f.a(e, sb);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFloatingView$2(Activity activity, View view) {
        e.a(new StringBuilder(), this.tag, "click floating icon by dialog");
        skipToFloatingMallPage(activity, "target");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFloatingView$3(AdShopMallHolder adShopMallHolder, ShopMallTemplateData shopMallTemplateData, Activity activity, View view) {
        YFLog.high(this.tag + "click floating icon close");
        if (System.currentTimeMillis() - adShopMallHolder.getFCloseShowTime() < shopMallTemplateData.getCloseDelay()) {
            e.a(new StringBuilder(), this.tag, "click floating icon close in delay");
            skipToFloatingMallPage(activity, "close");
        } else {
            removeListener();
            closeFloatingIconDialog();
            handleClose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startFloatingView$4(boolean z) {
        if (z) {
            e.a(new StringBuilder(), this.tag, " floating icon dragging");
            FloatingIconDialog floatingIconDialog = this.floatingIconDialog;
            if (floatingIconDialog != null) {
                floatingIconDialog.startDragging();
                return;
            }
            return;
        }
        e.a(new StringBuilder(), this.tag, " floating icon dragging end");
        FloatingIconDialog floatingIconDialog2 = this.floatingIconDialog;
        if (floatingIconDialog2 != null) {
            floatingIconDialog2.stopDragging();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startRedPocketView$0(Activity activity, View view) {
        e.a(new StringBuilder(), this.tag, "click red packet by dialog");
        skipToFloatingMallPage(activity, "target");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startRedPocketView$1(AdShopMallHolder adShopMallHolder, ShopMallTemplateData shopMallTemplateData, Activity activity, View view) {
        YFLog.high(this.tag + "click red packet close");
        if (System.currentTimeMillis() - adShopMallHolder.getFCloseShowTime() < shopMallTemplateData.getCloseDelay()) {
            e.a(new StringBuilder(), this.tag, "click red packet close in delay");
            skipToFloatingMallPage(activity, "close");
        } else {
            removeListener();
            closeRedPocketDialog();
            handleClose();
        }
    }

    private void startFloatingView(final Activity activity, final ShopMallTemplateData shopMallTemplateData) {
        closeFloatingIconDialog();
        FloatingIconDialog build = new FloatingIconDialog.FloatingIconBuilder().setLayoutId(R.layout.yf_shop_floating_icon).setLocationType(shopMallTemplateData.getFloatingLoc()).build();
        this.floatingIconDialog = build;
        build.create(activity);
        this.floatingIconDialog.show();
        final AdShopMallHolder adShopMallHolder = new AdShopMallHolder(shopMallTemplateData.type, this.floatingIconDialog.getDialogView());
        bindData(activity, shopMallTemplateData, adShopMallHolder);
        this.floatingIconDialog.setOnIconClickListener(new FloatingIconDialog.OnIconClickListener() { // from class: com.yfanads.android.custom.ShopMallCustomAdapter.1
            @Override // com.yfanads.android.custom.view.FloatingIconDialog.OnIconClickListener
            public void onIconClick() {
                e.a(new StringBuilder(), ShopMallCustomAdapter.this.tag, "click floating icon by dialog");
                ShopMallCustomAdapter.this.skipToFloatingMallPage(activity, "icon");
            }

            @Override // com.yfanads.android.custom.view.FloatingIconDialog.OnIconClickListener
            public void onLocationType(boolean z) {
                YFLog.high(ShopMallCustomAdapter.this.tag + "floating icon location type " + z);
                adShopMallHolder.updFloatingView(z);
            }
        });
        adShopMallHolder.getTargetView().setOnClickListener(new View.OnClickListener() { // from class: dt0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShopMallCustomAdapter.this.lambda$startFloatingView$2(activity, view);
            }
        });
        adShopMallHolder.getFloatingCloseIV().setOnClickListener(new View.OnClickListener() { // from class: et0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShopMallCustomAdapter.this.lambda$startFloatingView$3(adShopMallHolder, shopMallTemplateData, activity, view);
            }
        });
        adShopMallHolder.updFloatingIconView(getContext(), shopMallTemplateData, new AdShopMallHolder.FloatingCallback() { // from class: ft0
            @Override // com.yfanads.android.custom.view.AdShopMallHolder.FloatingCallback
            public final void draggingResult(boolean z) {
                ShopMallCustomAdapter.this.lambda$startFloatingView$4(z);
            }
        });
        addViewLister(adShopMallHolder.getRootView());
    }

    private void startRedPocketView(final Activity activity, final ShopMallTemplateData shopMallTemplateData) {
        closeRedPocketDialog();
        CustomByDialog build = new CustomByDialog.CustomByDialogBuilder().setLayoutId(R.layout.yf_shop_dialog).build();
        this.redPocketDialog = build;
        build.create(activity);
        this.redPocketDialog.show();
        final AdShopMallHolder adShopMallHolder = new AdShopMallHolder(shopMallTemplateData.type, this.redPocketDialog.getDialogView());
        bindData(activity, shopMallTemplateData, adShopMallHolder);
        adShopMallHolder.getTargetView().setOnClickListener(new View.OnClickListener() { // from class: bt0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShopMallCustomAdapter.this.lambda$startRedPocketView$0(activity, view);
            }
        });
        adShopMallHolder.getFloatingCloseIV().setOnClickListener(new View.OnClickListener() { // from class: ct0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShopMallCustomAdapter.this.lambda$startRedPocketView$1(adShopMallHolder, shopMallTemplateData, activity, view);
            }
        });
        adShopMallHolder.updRedPacketView(getContext(), shopMallTemplateData);
        addViewLister(adShopMallHolder.getRootView());
    }

    public boolean addView(Activity activity) {
        return addView(activity, null, 0);
    }

    public void bindData(Activity activity, ShopMallTemplateData shopMallTemplateData, AdShopMallHolder adShopMallHolder) {
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public void closeAds() {
        super.closeAds();
        try {
            if (this.hasClose) {
                YFLog.debug(this.tag + " closeAds hasClose, return");
                return;
            }
            YFLog.debug(this.tag + " closeAds");
            this.hasClose = true;
            removeListener();
            handleClose();
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.tag);
            sb.append(" closeAds error ");
            f.a(e, sb);
        }
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public void doDestroy() {
        if (this.setting != null) {
            this.setting = null;
        }
        removeListener();
        closeFloatingIconDialog();
    }

    public void doShowAD(Activity activity) {
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public void handleExposure() {
        super.handleExposure();
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public boolean isSupportCache() {
        return true;
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public void setAdsSpotListener(BaseAdapterEvent baseAdapterEvent) {
        super.setAdsSpotListener(baseAdapterEvent);
        if (baseAdapterEvent instanceof YFShopMallSetting) {
            this.setting = (YFShopMallSetting) baseAdapterEvent;
        }
    }

    public void skipToFloatingMallPage(Activity activity, String str) {
        closeFloatingIconDialog();
        closeRedPocketDialog();
    }

    public boolean addView(Activity activity, ViewGroup viewGroup) {
        return addView(activity, viewGroup, 0);
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    /* renamed from: doShowAD */
    public void lambda$showAds$1(Activity activity, ViewGroup viewGroup) {
        handleShowApiInvoke();
        doShowAD(activity);
    }

    public boolean addView(Activity activity, ViewGroup viewGroup, int... iArr) {
        String templateKey = this.sdkSupplier.getTemplateKey(TemplateRes.SHOP_MALL_RED_PACKET);
        if (TextUtils.isEmpty(templateKey)) {
            templateKey = TemplateRes.SHOP_MALL_RED_PACKET;
        }
        YFLog.debug(this.tag + " addView key " + templateKey);
        if (TemplateRes.getTemplate(templateKey) == 0) {
            handleRenderFailed(0, " addView error has no id");
            return false;
        }
        if (activity == null) {
            h.a(new StringBuilder(), this.tag, " addView activity null");
            reportSdk(YFAdsConst.ReportETypeValue.FLOW_FAIL.getValue(), YFAdError.ERROR_SHOP_MALL_SHOW_FAILED, getAType());
            return false;
        }
        if (!activity.isFinishing() && !activity.isDestroyed()) {
            try {
                ShopMallTemplateData shopMallTemplateData = new ShopMallTemplateData(templateKey, this.sdkSupplier.getTemplateConf());
                if (TemplateRes.SHOP_MALL_RED_PACKET.equals(templateKey)) {
                    startRedPocketView(activity, shopMallTemplateData);
                } else if (TemplateRes.SHOP_MALL_FLOATING_ICON.equals(templateKey)) {
                    startFloatingView(activity, shopMallTemplateData);
                }
                handleApiExposure();
                return true;
            } catch (Exception e) {
                reportSdk(YFAdsConst.ReportETypeValue.FLOW_FAIL.getValue(), YFAdError.ERROR_SHOP_MALL_SHOW_FAILED, getAType());
                YFLog.high(this.tag + " addView error " + e.getMessage());
                return true;
            }
        }
        YFLog.error(this.tag + " addView activity is finishing or destroyed " + activity.getLocalClassName());
        reportSdk(YFAdsConst.ReportETypeValue.FLOW_FAIL.getValue(), YFAdError.ERROR_SHOP_MALL_SHOW_FAILED, getAType());
        return false;
    }
}
