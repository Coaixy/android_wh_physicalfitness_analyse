package com.huawei.hms.hihealth.result;

import androidx.annotation.NonNull;
import com.huawei.hms.support.api.client.Result;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class aab<T extends Result> {
    private T mResult;

    @NonNull
    public T getResult() {
        return this.mResult;
    }

    public void setResult(@NonNull T t) {
        this.mResult = t;
    }
}
