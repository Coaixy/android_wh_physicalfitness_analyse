package com.yfanads.android.custom;

import android.app.Activity;
import android.view.ViewGroup;
import com.yfanads.android.callback.BaseAdapterEvent;
import com.yfanads.android.core.BaseChanelAdapter;
import com.yfanads.android.core.draw.YFDrawSetting;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class DrawCustomAdapter extends BaseChanelAdapter {
    public YFDrawSetting mDrawSetting;

    public DrawCustomAdapter(YFDrawSetting yFDrawSetting) {
        super(yFDrawSetting);
        this.mDrawSetting = yFDrawSetting;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean addADView(android.view.View r3, android.view.ViewGroup r4) {
        /*
            r2 = this;
            com.yfanads.android.core.draw.YFDrawSetting r0 = r2.mDrawSetting     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L35
            if (r4 == 0) goto L1e
            r4.removeAllViews()     // Catch: java.lang.Throwable -> L17
            if (r3 == 0) goto L19
            android.view.ViewParent r0 = r3.getParent()     // Catch: java.lang.Throwable -> L17
            if (r0 == 0) goto L19
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0     // Catch: java.lang.Throwable -> L17
            r0.removeView(r3)     // Catch: java.lang.Throwable -> L17
            goto L19
        L17:
            r3 = move-exception
            goto L4c
        L19:
            r4.addView(r3)     // Catch: java.lang.Throwable -> L17
            r3 = 1
            goto L50
        L1e:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L17
            r3.<init>()     // Catch: java.lang.Throwable -> L17
            java.lang.String r4 = r2.tag     // Catch: java.lang.Throwable -> L17
            r3.append(r4)     // Catch: java.lang.Throwable -> L17
            java.lang.String r4 = "无法展示广告，原因：未设置广告承载布局，请检查 setAdContainer(ViewGroup adContainer) 方法是否有赋值"
            r3.append(r4)     // Catch: java.lang.Throwable -> L17
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L17
            com.yfanads.android.utils.YFLog.error(r3)     // Catch: java.lang.Throwable -> L17
            goto L4f
        L35:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L17
            r3.<init>()     // Catch: java.lang.Throwable -> L17
            java.lang.String r4 = r2.tag     // Catch: java.lang.Throwable -> L17
            r3.append(r4)     // Catch: java.lang.Throwable -> L17
            java.lang.String r4 = "无法展示广告，原因：内部处理异常，mDrawSetting 为空"
            r3.append(r4)     // Catch: java.lang.Throwable -> L17
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L17
            com.yfanads.android.utils.YFLog.error(r3)     // Catch: java.lang.Throwable -> L17
            goto L4f
        L4c:
            r3.printStackTrace()
        L4f:
            r3 = 0
        L50:
            if (r3 != 0) goto L60
            java.lang.String r4 = "9904"
            r0 = 9904(0x26b0, float:1.3878E-41)
            int r4 = com.yfanads.android.utils.YFUtil.toInt(r4, r0)
            java.lang.String r0 = "添加广告视图操作失败"
            r2.handleRenderFailed(r4, r0)
            goto L6c
        L60:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r0 = r2.tag
            java.lang.String r1 = " ADView has Added"
            com.yfanads.android.core.e.a(r4, r0, r1)
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.custom.DrawCustomAdapter.addADView(android.view.View, android.view.ViewGroup):boolean");
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public void doDestroy() {
        if (this.mDrawSetting != null) {
            this.mDrawSetting = null;
        }
    }

    public void doShowAD(Activity activity) {
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public boolean isSupportCache() {
        return true;
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public boolean isUpdStatus() {
        return false;
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    public void setAdsSpotListener(BaseAdapterEvent baseAdapterEvent) {
        super.setAdsSpotListener(baseAdapterEvent);
        if (baseAdapterEvent instanceof YFDrawSetting) {
            this.mDrawSetting = (YFDrawSetting) baseAdapterEvent;
        }
    }

    @Override // com.yfanads.android.core.BaseChanelAdapter
    /* renamed from: doShowAD */
    public void lambda$showAds$1(Activity activity, ViewGroup viewGroup) {
        handleShowApiInvoke();
        doShowAD(activity);
    }
}
