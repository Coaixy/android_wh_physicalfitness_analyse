package com.zjwh.android_wh_physicalfitness.net;

import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.entity.sport.FaceContractBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\b\u0002\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\f¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/PartnerApiManager;", "", "()V", "faceContract", "Lkotlinx/coroutines/flow/Flow;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "Lcom/zjwh/android_wh_physicalfitness/entity/sport/FaceContractBean;", "file", "Ljava/io/File;", "status", "", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class PartnerApiManager {

    @NotNull
    public static final PartnerApiManager INSTANCE = new PartnerApiManager();

    private PartnerApiManager() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow faceContract$default(PartnerApiManager partnerApiManager, File file, int i, HttpCallback httpCallback, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            httpCallback = null;
        }
        return partnerApiManager.faceContract(file, i, httpCallback);
    }

    @NotNull
    public final Flow<HttpResult<FaceContractBean>> faceContract(@NotNull File file, int status, @Nullable HttpCallback<FaceContractBean> listener) {
        Intrinsics.checkNotNullParameter(file, "file");
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new PartnerApiManager$faceContract$1(file, status, null), listener, 0, 4, null);
    }
}
