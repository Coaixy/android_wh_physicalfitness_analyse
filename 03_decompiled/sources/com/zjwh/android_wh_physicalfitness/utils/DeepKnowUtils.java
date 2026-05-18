package com.zjwh.android_wh_physicalfitness.utils;

import android.text.TextUtils;
import androidx.collection.ArrayMap;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.hms.ads.jsb.constant.Constant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0013\u001a\u00020\u00142\u001a\u0010\u0015\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140\u0016J\u001e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001aJ \u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J.\u0010\u001e\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u001a\u0010\u0015\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00140\u0016H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/DeepKnowUtils;", "", "()V", "DP_INTERACTIVE_KEY", "", "INTERACTIVE_EXERCISE_PUNCHED", "", "INTERACTIVE_GET_POINT", "INTERACTIVE_LOGIN", "INTERACTIVE_MAIN", "INTERACTIVE_PASS_POINT", "INTERACTIVE_RUN_FINISH", "INTERACTIVE_RUN_START", "INTERACTIVE_RUN_START_EXERCISE", "INTERACTIVE_UPLOAD_SPORT_RECORD", "INTERACTIVE_UPLOAD_SPORT_RECORD_EXERCISE", "INTERACTIVE_USER_INFO", "scope", "Lkotlinx/coroutines/CoroutineScope;", "emitSenseData", "", "onCompletion", "Lkotlin/Function2;", "interactive", "uId", "indoorId", "", "uuId", "jsonObject", "Lorg/json/JSONObject;", "fetchReceipt", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DeepKnowUtils {

    @NotNull
    public static final String DP_INTERACTIVE_KEY = "session_id";
    public static final int INTERACTIVE_EXERCISE_PUNCHED = 11;
    public static final int INTERACTIVE_GET_POINT = 5;
    public static final int INTERACTIVE_LOGIN = 1;
    public static final int INTERACTIVE_MAIN = 3;
    public static final int INTERACTIVE_PASS_POINT = 6;
    public static final int INTERACTIVE_RUN_FINISH = 7;
    public static final int INTERACTIVE_RUN_START = 4;
    public static final int INTERACTIVE_RUN_START_EXERCISE = 9;
    public static final int INTERACTIVE_UPLOAD_SPORT_RECORD = 8;
    public static final int INTERACTIVE_UPLOAD_SPORT_RECORD_EXERCISE = 10;
    public static final int INTERACTIVE_USER_INFO = 2;

    @NotNull
    public static final DeepKnowUtils INSTANCE = new DeepKnowUtils();

    @NotNull
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());

    private DeepKnowUtils() {
    }

    private final void fetchReceipt(JSONObject jsonObject, Function2<? super String, ? super Integer, Unit> onCompletion) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new DeepKnowUtils$fetchReceipt$1(jsonObject, onCompletion, null), 3, null);
    }

    public final void emitSenseData(int interactive, int uId, @Nullable String uuId) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("uid", Integer.valueOf(uId));
        if (!TextUtils.isEmpty(uuId)) {
            arrayMap.put(Constant.MAP_KEY_UUID, uuId);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("attr", new JSONObject(arrayMap).toString());
            jSONObject.put(a.InterfaceC0463a.hnadsd, interactive);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        emitSenseData(jSONObject);
    }

    public final void emitSenseData(int interactive, int uId, long indoorId) {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put("uid", Integer.valueOf(uId));
        arrayMap.put("rrid", Long.valueOf(indoorId));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("attr", new JSONObject(arrayMap).toString());
            jSONObject.put(a.InterfaceC0463a.hnadsd, interactive);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        emitSenseData(jSONObject);
    }

    private final void emitSenseData(JSONObject jsonObject) {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new DeepKnowUtils$emitSenseData$1(jsonObject, null), 3, null);
    }

    public final void emitSenseData(@NotNull Function2<? super String, ? super Integer, Unit> onCompletion) {
        Intrinsics.checkNotNullParameter(onCompletion, "onCompletion");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new DeepKnowUtils$emitSenseData$2(onCompletion, null), 3, null);
    }
}
