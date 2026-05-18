package com.zjwh.android_wh_physicalfitness.net;

import com.heytap.mcssdk.constant.b;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.entity.EncryptDataEntity;
import com.zjwh.android_wh_physicalfitness.entity.LuEncryptDataEntity;
import com.zjwh.android_wh_physicalfitness.entity.OneClickLoginEntity;
import com.zjwh.android_wh_physicalfitness.entity.PidAndTidEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.HttpResult;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u00042\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\bJ(\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u00042\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\bJ(\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00050\u00042\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\bJ@\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00050\u00042\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\bJ(\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00050\u00042\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\bJ0\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00050\u00042\u0006\u0010\u0015\u001a\u00020\u00062\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\b¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/SystemApiManager;", "", "()V", "getBaoDaiEncryptData", "Lkotlinx/coroutines/flow/Flow;", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/HttpResult;", "", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "getBynLogin", "getLuEncryptData", "Lcom/zjwh/android_wh_physicalfitness/entity/LuEncryptDataEntity;", "getOneClickLogin", "Lcom/zjwh/android_wh_physicalfitness/entity/OneClickLoginEntity;", "operator", "opToken", "token", "getPidAndTid", "Lcom/zjwh/android_wh_physicalfitness/entity/PidAndTidEntity;", "getYQBEncryptData", "Lcom/zjwh/android_wh_physicalfitness/entity/EncryptDataEntity;", b.z, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SystemApiManager {

    @NotNull
    public static final SystemApiManager INSTANCE = new SystemApiManager();

    private SystemApiManager() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getBaoDaiEncryptData$default(SystemApiManager systemApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return systemApiManager.getBaoDaiEncryptData(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getBynLogin$default(SystemApiManager systemApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return systemApiManager.getBynLogin(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getLuEncryptData$default(SystemApiManager systemApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return systemApiManager.getLuEncryptData(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getOneClickLogin$default(SystemApiManager systemApiManager, String str, String str2, String str3, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 8) != 0) {
            httpCallback = null;
        }
        return systemApiManager.getOneClickLogin(str, str2, str3, httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getPidAndTid$default(SystemApiManager systemApiManager, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 1) != 0) {
            httpCallback = null;
        }
        return systemApiManager.getPidAndTid(httpCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Flow getYQBEncryptData$default(SystemApiManager systemApiManager, String str, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 2) != 0) {
            httpCallback = null;
        }
        return systemApiManager.getYQBEncryptData(str, httpCallback);
    }

    @NotNull
    public final Flow<HttpResult<String>> getBaoDaiEncryptData(@Nullable HttpCallback<String> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new SystemApiManager$getBaoDaiEncryptData$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<String>> getBynLogin(@Nullable HttpCallback<String> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new SystemApiManager$getBynLogin$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<LuEncryptDataEntity>> getLuEncryptData(@Nullable HttpCallback<LuEncryptDataEntity> listener) {
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new SystemApiManager$getLuEncryptData$1(null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<OneClickLoginEntity>> getOneClickLogin(@NotNull String operator, @NotNull String opToken, @NotNull String token, @Nullable HttpCallback<OneClickLoginEntity> listener) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(opToken, "opToken");
        Intrinsics.checkNotNullParameter(token, "token");
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new SystemApiManager$getOneClickLogin$1(operator, opToken, token, null), listener, 0, 4, null);
    }

    @NotNull
    public final Flow<HttpResult<PidAndTidEntity>> getPidAndTid(@Nullable HttpCallback<PidAndTidEntity> listener) {
        return RequestManager.INSTANCE.sendRequest(new SystemApiManager$getPidAndTid$1(null), listener, 200);
    }

    @NotNull
    public final Flow<HttpResult<EncryptDataEntity>> getYQBEncryptData(@NotNull String appKey, @Nullable HttpCallback<EncryptDataEntity> listener) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        return RequestManager.sendRequest$default(RequestManager.INSTANCE, new SystemApiManager$getYQBEncryptData$1(null), listener, 0, 4, null);
    }
}
