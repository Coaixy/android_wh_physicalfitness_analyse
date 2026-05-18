package com.zjwh.android_wh_physicalfitness.httpmanager.net;

import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/ApiException;", "Ljava/io/IOException;", "error", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "", "(Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;)V", "getError", "()Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "setError", "httpManager_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ApiException extends IOException {

    @NotNull
    private BasicBean<Object> error;

    public ApiException(@NotNull BasicBean<Object> error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.error = error;
    }

    @NotNull
    public final BasicBean<Object> getError() {
        return this.error;
    }

    public final void setError(@NotNull BasicBean<Object> basicBean) {
        Intrinsics.checkNotNullParameter(basicBean, "<set-?>");
        this.error = basicBean;
    }
}
