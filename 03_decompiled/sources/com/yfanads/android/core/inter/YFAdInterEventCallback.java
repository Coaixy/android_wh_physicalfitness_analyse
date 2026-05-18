package com.yfanads.android.core.inter;

import android.app.Activity;
import com.yfanads.android.custom.view.AdBaseViewHolder;
import com.yfanads.android.model.template.InterTemplateData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface YFAdInterEventCallback {
    void bindAdData(Activity activity, InterTemplateData interTemplateData, AdBaseViewHolder adBaseViewHolder);

    void onAdConfigurationChanged(AdBaseViewHolder adBaseViewHolder, InterTemplateData interTemplateData, int i);

    void onAdExposed();
}
