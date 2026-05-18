package com.yfanads.android.model.template;

import android.content.Context;
import com.yfanads.android.model.TemplateConf;
import com.yfanads.android.utils.ScreenUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class InterModeTemplateData extends InterTemplateData {
    static final String U_TYPE = "InterModeType";

    public InterModeTemplateData(Context context, TemplateConf templateConf) {
        super(context, U_TYPE, templateConf);
    }

    public int getBottomHeight(Context context) {
        TemplateConf templateConf = this.conf;
        if (templateConf == null) {
            return 0;
        }
        int i = templateConf.cbs;
        return i != 1 ? i != 2 ? i != 4 ? i != 5 ? ScreenUtil.dip2px(context, 25.0f) : ScreenUtil.dip2px(context, 40.0f) : ScreenUtil.dip2px(context, 32.5f) : ScreenUtil.dip2px(context, 21.25f) : ScreenUtil.dip2px(context, 17.5f);
    }

    public boolean isShowClose() {
        TemplateConf templateConf = this.conf;
        return (templateConf == null || templateConf.cbm == 0) ? false : true;
    }

    public boolean isShowCountdown() {
        TemplateConf templateConf = this.conf;
        return templateConf != null && templateConf.cbm == 1;
    }
}
