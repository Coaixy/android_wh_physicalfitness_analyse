package com.huawei.hms.ads.template.downloadbuttonstyle;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.huawei.hms.ads.nativead.R;
import com.huawei.openalliance.ad.constant.x;
import com.huawei.openalliance.ad.views.AppDownloadButton;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class d extends com.huawei.hms.ads.template.downloadbuttonstyle.a {

    public static class a extends com.huawei.openalliance.ad.views.c {
        public a(Context context) {
            super(context);
            Resources resources = context.getResources();
            this.V.Code(resources.getDrawable(R.drawable.hiad_app_down_btn_normal));
            this.V.Code(resources.getColor(R.color.hiad_down_normal_text_icon));
            this.I.Code(Code(context, R.drawable.hiad_app_down_btn_processing));
            this.I.Code(resources.getColor(R.color.hiad_app_down_processing_text_icon));
            this.Z.Code(resources.getDrawable(R.drawable.hiad_app_down_btn_installing));
            this.Z.Code(resources.getColor(R.color.hiad_app_down_installing_text_icon));
        }
    }

    public d(Context context, AppDownloadButton appDownloadButton) {
        super(context, appDownloadButton);
    }

    @Override // com.huawei.hms.ads.template.downloadbuttonstyle.a
    public void Code() {
        this.V.setAppDownloadButtonStyle(new a(this.Code));
    }

    @Override // com.huawei.hms.ads.template.downloadbuttonstyle.a
    public void V(Context context) {
        this.V.setMinWidth((int) context.getResources().getDimension(R.dimen.hiad_56_dp));
        this.V.setMaxWidth((int) context.getResources().getDimension(R.dimen.hiad_56_dp));
        this.V.setFixedWidth(false);
        int dimension = (int) context.getResources().getDimension(R.dimen.hiad_8_dp);
        this.V.setPadding(dimension, dimension, dimension, dimension);
        this.V.setFontFamily(x.dj);
        this.V.setTextSize((int) context.getResources().getDimension(R.dimen.hiad_12_dp));
        this.V.updateLayoutHeight();
        this.V.setVisibility(0);
    }

    @Override // com.huawei.hms.ads.template.downloadbuttonstyle.a
    public void Code(String str) {
        this.V.setMinWidth((int) this.Code.getResources().getDimension(R.dimen.hiad_56_dp));
        this.V.setMaxWidth((int) this.Code.getResources().getDimension(R.dimen.hiad_56_dp));
        int dimension = (int) this.Code.getResources().getDimension(R.dimen.hiad_8_dp);
        this.V.setPadding(dimension, dimension, dimension, dimension);
        this.V.setFontFamily(x.dj);
        this.V.setTextSize(this.Code.getResources().getDimension(R.dimen.hiad_12_dp));
        this.V.setTextColor(this.Code.getResources().getColor(R.color.hiad_down_btn_normal));
        this.V.setBackground(this.Code.getResources().getDrawable(R.drawable.hiad_app_down_btn_normal));
        if (TextUtils.isEmpty(str)) {
            this.V.setText(this.Code.getString(R.string.hiad_detail));
        } else {
            this.V.setText(str);
        }
    }
}
