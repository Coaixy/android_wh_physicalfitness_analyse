package com.yfanads.ads.chanel.ylh.template;

import android.content.Context;
import com.yfanads.android.model.TemplateConf;
import com.yfanads.android.model.template.SplashTemplateData;
import com.yfanads.android.utils.ScreenUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class YlhSplashTemplateData extends SplashTemplateData {
    public YlhSplashTemplateData(String str, boolean z) {
        super(str, z);
    }

    private int[] getJmupSize(Context context, int i) {
        if (i == 0) {
            i = 12;
        }
        int dip2px = ScreenUtil.dip2px(context, i);
        float f = dip2px / 3;
        return new int[]{(int) (1.6f * f), (int) (f * 0.9f), dip2px};
    }

    public int getJumpLoc() {
        TemplateConf templateConf = this.conf;
        if (templateConf == null) {
            return 2;
        }
        return templateConf.cbp;
    }

    public boolean isClickClose() {
        TemplateConf templateConf = this.conf;
        return templateConf != null && templateConf.jc == 1;
    }
}
