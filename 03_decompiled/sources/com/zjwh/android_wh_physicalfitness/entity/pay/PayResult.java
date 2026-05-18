package com.zjwh.android_wh_physicalfitness.entity.pay;

import android.text.TextUtils;
import com.alipay.sdk.util.f;
import com.alipay.sdk.util.i;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class PayResult {
    private String memo;
    private String result;
    private String resultStatus;

    public PayResult(Map<String, String> rawResult) {
        if (rawResult == null) {
            return;
        }
        for (String str : rawResult.keySet()) {
            if (TextUtils.equals(str, i.f2404a)) {
                this.resultStatus = rawResult.get(str);
            } else if (TextUtils.equals(str, "result")) {
                this.result = rawResult.get(str);
            } else if (TextUtils.equals(str, i.b)) {
                this.memo = rawResult.get(str);
            }
        }
    }

    public String getMemo() {
        return this.memo;
    }

    public String getResult() {
        return this.result;
    }

    public String getResultStatus() {
        return this.resultStatus;
    }

    public String toString() {
        return "resultStatus={" + this.resultStatus + "};memo={" + this.memo + "};result={" + this.result + f.d;
    }
}
