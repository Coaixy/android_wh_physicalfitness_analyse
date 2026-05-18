package com.zjwh.android_wh_physicalfitness.net;

import com.zjwh.android_wh_physicalfitness.entity.EncryptDataEntity;
import com.zjwh.android_wh_physicalfitness.entity.LuEncryptDataEntity;
import com.zjwh.android_wh_physicalfitness.entity.OneClickLoginEntity;
import com.zjwh.android_wh_physicalfitness.entity.PidAndTidEntity;
import com.zjwh.android_wh_physicalfitness.entity.SportResourceEntity;
import com.zjwh.android_wh_physicalfitness.entity.UserResourceEntity;
import com.zjwh.android_wh_physicalfitness.httpmanager.entity.BasicBean;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.POST;
import retrofit2.http.Url;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H§@¢\u0006\u0002\u0010\u0005J \u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\b\b\u0001\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0003H§@¢\u0006\u0002\u0010\u0005J \u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00032\b\b\u0001\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ@\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00032\u0014\b\u0001\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H§@¢\u0006\u0002\u0010\u0005J \u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u00032\b\b\u0001\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\tJ*\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u00032\b\b\u0001\u0010\u0012\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\u0019J*\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u00032\b\b\u0001\u0010\u0012\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\bH§@¢\u0006\u0002\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/SystemServer;", "", "getBaoDaiEncryptData", "Lcom/zjwh/android_wh_physicalfitness/httpmanager/entity/BasicBean;", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBynLogin", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLuEncryptData", "Lcom/zjwh/android_wh_physicalfitness/entity/LuEncryptDataEntity;", "getOneClickLogin", "Lcom/zjwh/android_wh_physicalfitness/entity/OneClickLoginEntity;", "getPidAndTid", "Lcom/zjwh/android_wh_physicalfitness/entity/PidAndTidEntity;", "headerMap", "", "url", "(Ljava/util/Map;Ljava/lang/String;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSystem", "getYQBEncryptData", "Lcom/zjwh/android_wh_physicalfitness/entity/EncryptDataEntity;", "getYqbSportResource", "Lcom/zjwh/android_wh_physicalfitness/entity/SportResourceEntity;", "(Ljava/lang/String;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getYqbUserResource", "Lcom/zjwh/android_wh_physicalfitness/entity/UserResourceEntity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public interface SystemServer {
    @POST("api/baodai/v650/encryptData")
    @Nullable
    Object getBaoDaiEncryptData(@NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/bingbird/v1/unionlogin")
    @Nullable
    Object getBynLogin(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("/api/lujijin/v61200/encryptData")
    @Nullable
    Object getLuEncryptData(@NotNull Continuation<? super BasicBean<LuEncryptDataEntity>> continuation);

    @POST("api/mobtech/oneClickLogin")
    @Nullable
    Object getOneClickLogin(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<OneClickLoginEntity>> continuation);

    @POST
    @Nullable
    Object getPidAndTid(@HeaderMap @NotNull Map<String, String> map, @Url @NotNull String str, @Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<PidAndTidEntity>> continuation);

    @GET("controlApp/getMessage")
    @Nullable
    Object getSystem(@NotNull Continuation<? super BasicBean<String>> continuation);

    @POST("api/yqb/v650/encryptData")
    @Nullable
    Object getYQBEncryptData(@Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<EncryptDataEntity>> continuation);

    @POST
    @Nullable
    Object getYqbSportResource(@Url @NotNull String str, @Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<SportResourceEntity>> continuation);

    @POST
    @Nullable
    Object getYqbUserResource(@Url @NotNull String str, @Body @NotNull RequestBody requestBody, @NotNull Continuation<? super BasicBean<UserResourceEntity>> continuation);
}
