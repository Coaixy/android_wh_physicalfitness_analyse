package com.hihonor.adsdk.base.bean;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.hihonor.adsdk.base.NegativeFeedback;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class DislikeInfo {
    private int code;
    private int id;
    private String text;

    public DislikeInfo() {
    }

    public int getCode() {
        return this.code;
    }

    public int getId() {
        return this.id;
    }

    public String getText() {
        return this.text;
    }

    public void setCode(int i) {
        this.code = i;
        NegativeFeedback[] values = NegativeFeedback.values();
        for (int i2 = 0; i2 < 3; i2++) {
            NegativeFeedback negativeFeedback = values[i2];
            if (negativeFeedback.getReason() == i) {
                this.text = negativeFeedback.getDesc();
            }
        }
    }

    public void setId(int i) {
        this.id = i;
    }

    public void setText(String str) {
        this.text = str;
        NegativeFeedback[] values = NegativeFeedback.values();
        for (int i = 0; i < 3; i++) {
            NegativeFeedback negativeFeedback = values[i];
            if (TextUtils.equals(negativeFeedback.getDesc(), str)) {
                this.code = negativeFeedback.getReason();
            }
        }
    }

    public DislikeInfo(String str) {
        setText(str);
    }
}
