package com.zjwh.android_wh_physicalfitness.utils.geetst;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.RequestManager;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001fB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u00042\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u0014J2\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00102\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004JV\u0010\u0018\u001a\u00020\u0019*\u00020\u001a2\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u001c2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0014\u0010\u001d\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00190\u001eH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006 "}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/geetst/Gt4ApiHelper;", "", "()V", "FIELD_GT4_CLIENT_RESPONSE", "", "TAG", "remoteApi", "Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestApi;", "getRemoteApi", "()Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestApi;", "setRemoteApi", "(Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestApi;)V", "buildVerifyGeeTest4RequestBody", "Lokhttp3/RequestBody;", "gt4ClientResponseJson", "business", "", "isOffline", "", "businessType", "", "mergeGt4ValidateBody", "parseGt4SdkSuccessFields", "Lcom/zjwh/android_wh_physicalfitness/utils/geetst/Gt4SdkSuccessFields;", "requestGt4SecondVerify", "", "Landroidx/lifecycle/ViewModel;", "map", "", "onSuccessListener", "Lkotlin/Function1;", "BusinessType", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class Gt4ApiHelper {

    @NotNull
    public static final String FIELD_GT4_CLIENT_RESPONSE = "gt4_captcha_response";

    @NotNull
    private static final String TAG = "Gt4ApiHelper";

    @NotNull
    public static final Gt4ApiHelper INSTANCE = new Gt4ApiHelper();

    @NotNull
    private static volatile GeeTestApi remoteApi = new DefaultGeeTestApi();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/geetst/Gt4ApiHelper$BusinessType;", "", "()V", "LOGIN", "", "SMS_VERIFICATION_CODE", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class BusinessType {

        @NotNull
        public static final BusinessType INSTANCE = new BusinessType();
        public static final int LOGIN = 0;
        public static final int SMS_VERIFICATION_CODE = 1;

        private BusinessType() {
        }
    }

    private Gt4ApiHelper() {
    }

    public static /* synthetic */ RequestBody buildVerifyGeeTest4RequestBody$default(Gt4ApiHelper gt4ApiHelper, String str, Map map, boolean z, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return gt4ApiHelper.buildVerifyGeeTest4RequestBody(str, map, z, i);
    }

    public static /* synthetic */ void requestGt4SecondVerify$default(Gt4ApiHelper gt4ApiHelper, ViewModel viewModel, Map map, String str, boolean z, int i, Function1 function1, int i2, Object obj) {
        gt4ApiHelper.requestGt4SecondVerify(viewModel, map, str, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? 0 : i, function1);
    }

    @Nullable
    public final RequestBody buildVerifyGeeTest4RequestBody(@NotNull String gt4ClientResponseJson, @Nullable Map<String, String> business, boolean isOffline, int businessType) {
        String str;
        Intrinsics.checkNotNullParameter(gt4ClientResponseJson, "gt4ClientResponseJson");
        Gt4SdkSuccessFields parseGt4SdkSuccessFields = parseGt4SdkSuccessFields(gt4ClientResponseJson);
        if (parseGt4SdkSuccessFields == null) {
            return null;
        }
        Integer intOrNull = (business == null || (str = business.get("osType")) == null) ? null : StringsKt.toIntOrNull(str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("lotNumber", parseGt4SdkSuccessFields.getLotNumber());
        jSONObject.put("captchaOutput", parseGt4SdkSuccessFields.getCaptchaOutput());
        jSONObject.put("passToken", parseGt4SdkSuccessFields.getPassToken());
        jSONObject.put("genTime", parseGt4SdkSuccessFields.getGenTime());
        jSONObject.put("isOffline", isOffline);
        jSONObject.put("osType", intOrNull);
        jSONObject.put("businessType", businessType);
        jSONObject.put(Constant.MAP_KEY_UUID, business != null ? business.get(Constant.MAP_KEY_UUID) : null);
        jSONObject.put("username", business != null ? business.get("username") : null);
        RequestBody.Companion companion = RequestBody.INSTANCE;
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        return companion.create(jSONObject2, MediaType.INSTANCE.get("application/json;charset=utf-8"));
    }

    @NotNull
    public final GeeTestApi getRemoteApi() {
        return remoteApi;
    }

    @NotNull
    public final Map<String, String> mergeGt4ValidateBody(@Nullable Map<String, String> business, @Nullable String gt4ClientResponseJson) {
        if (business == null) {
            business = MapsKt.emptyMap();
        }
        Map<String, String> mutableMap = MapsKt.toMutableMap(business);
        if (gt4ClientResponseJson != null && !StringsKt.isBlank(gt4ClientResponseJson)) {
            mutableMap.put(FIELD_GT4_CLIENT_RESPONSE, gt4ClientResponseJson);
        }
        return mutableMap;
    }

    @Nullable
    public final Gt4SdkSuccessFields parseGt4SdkSuccessFields(@Nullable String gt4ClientResponseJson) {
        if (gt4ClientResponseJson == null || StringsKt.isBlank(gt4ClientResponseJson)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(gt4ClientResponseJson);
            String optString = jSONObject.optString("lot_number", "");
            String optString2 = jSONObject.optString("pass_token", "");
            String optString3 = jSONObject.optString("gen_time", "");
            String optString4 = jSONObject.optString("captcha_output", "");
            Intrinsics.checkNotNull(optString);
            if (optString.length() == 0) {
                return null;
            }
            Intrinsics.checkNotNull(optString2);
            if (optString2.length() == 0) {
                return null;
            }
            Intrinsics.checkNotNull(optString3);
            if (optString3.length() == 0) {
                return null;
            }
            Intrinsics.checkNotNull(optString4);
            if (optString4.length() == 0) {
                return null;
            }
            return new Gt4SdkSuccessFields(optString, optString2, optString3, optString4);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            sb.append("parseGt4SdkSuccessFields: ");
            sb.append(e);
            return null;
        }
    }

    @JvmOverloads
    public final void requestGt4SecondVerify(@NotNull ViewModel viewModel, @Nullable Map<String, String> map, @Nullable String str, @NotNull Function1<? super String, Unit> onSuccessListener) {
        Intrinsics.checkNotNullParameter(viewModel, "<this>");
        Intrinsics.checkNotNullParameter(onSuccessListener, "onSuccessListener");
        requestGt4SecondVerify$default(this, viewModel, map, str, false, 0, onSuccessListener, 12, null);
    }

    public final void setRemoteApi(@NotNull GeeTestApi geeTestApi) {
        Intrinsics.checkNotNullParameter(geeTestApi, "<set-?>");
        remoteApi = geeTestApi;
    }

    @JvmOverloads
    public final void requestGt4SecondVerify(@NotNull ViewModel viewModel, @Nullable Map<String, String> map, @Nullable String str, boolean z, @NotNull Function1<? super String, Unit> onSuccessListener) {
        Intrinsics.checkNotNullParameter(viewModel, "<this>");
        Intrinsics.checkNotNullParameter(onSuccessListener, "onSuccessListener");
        requestGt4SecondVerify$default(this, viewModel, map, str, z, 0, onSuccessListener, 8, null);
    }

    @JvmOverloads
    public final void requestGt4SecondVerify(@NotNull ViewModel viewModel, @Nullable Map<String, String> map, @Nullable String str, boolean z, int i, @NotNull Function1<? super String, Unit> onSuccessListener) {
        Intrinsics.checkNotNullParameter(viewModel, "<this>");
        Intrinsics.checkNotNullParameter(onSuccessListener, "onSuccessListener");
        if (str != null && !StringsKt.isBlank(str)) {
            RequestBody buildVerifyGeeTest4RequestBody = buildVerifyGeeTest4RequestBody(str, map, z, i);
            if (buildVerifyGeeTest4RequestBody == null) {
                onSuccessListener.invoke(null);
                return;
            } else {
                FlowKt.launchIn(FlowKt.onEach(RequestManager.INSTANCE.sendRequest(new Gt4ApiHelper$requestGt4SecondVerify$1(buildVerifyGeeTest4RequestBody, null)), new Gt4ApiHelper$requestGt4SecondVerify$2(onSuccessListener, null)), ViewModelKt.getViewModelScope(viewModel));
                return;
            }
        }
        onSuccessListener.invoke(null);
    }
}
