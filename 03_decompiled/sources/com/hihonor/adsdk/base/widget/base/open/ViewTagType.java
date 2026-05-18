package com.hihonor.adsdk.base.widget.base.open;

import android.view.View;
import androidx.annotation.Keep;
import com.hihonor.adsdk.base.R;
import com.hihonor.adsdk.base.widget.base.g;
import com.hihonor.adsdk.common.b.b;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public enum ViewTagType {
    DEFAULT(0),
    TITLE(2),
    VIDEO(5),
    BUTTON(1);

    private final int clickType;

    ViewTagType(int i) {
        this.clickType = i;
    }

    public void setViewTag(View... viewArr) {
        if (viewArr == null) {
            b.hnadse("ViewTagType", "setViewTag view cannot be null.", new Object[0]);
            return;
        }
        for (View view : viewArr) {
            if (!g.hnadsa(view)) {
                view.setTag(R.id.ad_common_click_type_tag, Integer.valueOf(this.clickType));
            }
        }
    }
}
