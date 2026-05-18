package com.zjwh.android_wh_physicalfitness.utils.geetst;

import android.app.Activity;
import android.content.res.Configuration;
import android.util.Pair;
import androidx.annotation.StringRes;
import com.geetest.captcha.GTCaptcha4Client;
import com.geetest.captcha.GTCaptcha4Config;
import com.huawei.openalliance.ad.constant.br;
import com.igexin.push.core.b;
import com.umeng.socialize.net.dplus.CommonNetImpl;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.utils.geetst.GeeTestHelper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001f2\u00020\u0001:\u0004\u001f !\"B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u000b\u001a\u00020\fH\u0002J\u0006\u0010\r\u001a\u00020\nJ\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010J\u001c\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0007J\u001c\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0007J\u001a\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0002J\u000e\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0013J$\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0007J$\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u001a2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0007J.\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\n0\u001d2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\fJ.\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00062\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\n0\u001d2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper;", "", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "boundCaptchaId", "", "client", "Lcom/geetest/captcha/GTCaptcha4Client;", CommonNetImpl.CANCEL, "", "defaultConfig", "Lcom/geetest/captcha/GTCaptcha4Config;", "destroy", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "preload", "scenario", "Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$Scenario;", b.X, "captchaId", "rebindIfNeeded", "scenarioCaptchaId", "verify", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$GeeTestListener;", "verifyForResult", "onResult", "Lkotlin/Function1;", "Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$GeeTestUiResult;", "Companion", "GeeTestListener", "GeeTestUiResult", "Scenario", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GeeTestHelper {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String TAG = "GeeTestHelper";

    @NotNull
    private final Activity activity;

    @Nullable
    private String boundCaptchaId;

    @Nullable
    private GTCaptcha4Client client;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0007J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0007JP\u0010\t\u001aB\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00040\u0004 \u000b* \u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00060\u0006\u0012\f\u0012\n \u000b*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\n0\n2\u0006\u0010\f\u001a\u00020\rH\u0007J\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$Companion;", "", "()V", "TAG", "", "isLikelyGt4ServerSecondVerifyPayload", "", "responseJson", "isLikelyGt4UserAnswerWrongPayload", "isSupportWebView", "Landroid/util/Pair;", "kotlin.jvm.PlatformType", "activity", "Landroid/app/Activity;", "onSuccessToUiResult", "Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$GeeTestUiResult;", "status", "response", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean isLikelyGt4ServerSecondVerifyPayload(@Nullable String responseJson) {
            if (responseJson == null || StringsKt.isBlank(responseJson)) {
                return false;
            }
            try {
                JSONObject jSONObject = new JSONObject(responseJson);
                if (jSONObject.has("lot_number") && jSONObject.has("pass_token") && jSONObject.has("gen_time")) {
                    return jSONObject.has("captcha_output");
                }
                return false;
            } catch (Exception unused) {
                return false;
            }
        }

        @JvmStatic
        public final boolean isLikelyGt4UserAnswerWrongPayload(@Nullable String responseJson) {
            if (responseJson == null || StringsKt.isBlank(responseJson)) {
                return false;
            }
            try {
                JSONObject jSONObject = new JSONObject(responseJson);
                if (jSONObject.has("captchaId")) {
                    return jSONObject.has("challenge");
                }
                return false;
            } catch (Exception unused) {
                return false;
            }
        }

        @JvmStatic
        public final Pair<Boolean, String> isSupportWebView(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return GTCaptcha4Client.isSupportWebView(activity);
        }

        @NotNull
        public final GeeTestUiResult onSuccessToUiResult(boolean status, @NotNull String response) {
            Intrinsics.checkNotNullParameter(response, "response");
            if (!status) {
                return new GeeTestUiResult.UserAnswerWrong(response);
            }
            boolean isLikelyGt4ServerSecondVerifyPayload = isLikelyGt4ServerSecondVerifyPayload(response);
            return (!isLikelyGt4UserAnswerWrongPayload(response) || isLikelyGt4ServerSecondVerifyPayload) ? isLikelyGt4ServerSecondVerifyPayload ? new GeeTestUiResult.Verified(response) : new GeeTestUiResult.Verified(response) : new GeeTestUiResult.UserAnswerWrong(response);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H&J\b\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$GeeTestListener;", "", "onFailure", "", "error", "", "onSuccess", "status", "", "response", "onWebViewShow", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface GeeTestListener {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            public static void onWebViewShow(@NotNull GeeTestListener geeTestListener) {
            }
        }

        void onFailure(@NotNull String error);

        void onSuccess(boolean status, @NotNull String response);

        void onWebViewShow();
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$GeeTestUiResult;", "", "Failed", "UserAnswerWrong", "Verified", "Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$GeeTestUiResult$Failed;", "Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$GeeTestUiResult$UserAnswerWrong;", "Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$GeeTestUiResult$Verified;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface GeeTestUiResult {

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$GeeTestUiResult$Failed;", "Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$GeeTestUiResult;", "errorJson", "", "(Ljava/lang/String;)V", "getErrorJson", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class Failed implements GeeTestUiResult {

            @NotNull
            private final String errorJson;

            public Failed(@NotNull String errorJson) {
                Intrinsics.checkNotNullParameter(errorJson, "errorJson");
                this.errorJson = errorJson;
            }

            public static /* synthetic */ Failed copy$default(Failed failed, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failed.errorJson;
                }
                return failed.copy(str);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final String getErrorJson() {
                return this.errorJson;
            }

            @NotNull
            public final Failed copy(@NotNull String errorJson) {
                Intrinsics.checkNotNullParameter(errorJson, "errorJson");
                return new Failed(errorJson);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failed) && Intrinsics.areEqual(this.errorJson, ((Failed) other).errorJson);
            }

            @NotNull
            public final String getErrorJson() {
                return this.errorJson;
            }

            public int hashCode() {
                return this.errorJson.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failed(errorJson=" + this.errorJson + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$GeeTestUiResult$UserAnswerWrong;", "Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$GeeTestUiResult;", "responseJson", "", "(Ljava/lang/String;)V", "getResponseJson", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class UserAnswerWrong implements GeeTestUiResult {

            @NotNull
            private final String responseJson;

            public UserAnswerWrong(@NotNull String responseJson) {
                Intrinsics.checkNotNullParameter(responseJson, "responseJson");
                this.responseJson = responseJson;
            }

            public static /* synthetic */ UserAnswerWrong copy$default(UserAnswerWrong userAnswerWrong, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = userAnswerWrong.responseJson;
                }
                return userAnswerWrong.copy(str);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final String getResponseJson() {
                return this.responseJson;
            }

            @NotNull
            public final UserAnswerWrong copy(@NotNull String responseJson) {
                Intrinsics.checkNotNullParameter(responseJson, "responseJson");
                return new UserAnswerWrong(responseJson);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof UserAnswerWrong) && Intrinsics.areEqual(this.responseJson, ((UserAnswerWrong) other).responseJson);
            }

            @NotNull
            public final String getResponseJson() {
                return this.responseJson;
            }

            public int hashCode() {
                return this.responseJson.hashCode();
            }

            @NotNull
            public String toString() {
                return "UserAnswerWrong(responseJson=" + this.responseJson + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$GeeTestUiResult$Verified;", "Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$GeeTestUiResult;", "responseJson", "", "(Ljava/lang/String;)V", "getResponseJson", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class Verified implements GeeTestUiResult {

            @NotNull
            private final String responseJson;

            public Verified(@NotNull String responseJson) {
                Intrinsics.checkNotNullParameter(responseJson, "responseJson");
                this.responseJson = responseJson;
            }

            public static /* synthetic */ Verified copy$default(Verified verified, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = verified.responseJson;
                }
                return verified.copy(str);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final String getResponseJson() {
                return this.responseJson;
            }

            @NotNull
            public final Verified copy(@NotNull String responseJson) {
                Intrinsics.checkNotNullParameter(responseJson, "responseJson");
                return new Verified(responseJson);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Verified) && Intrinsics.areEqual(this.responseJson, ((Verified) other).responseJson);
            }

            @NotNull
            public final String getResponseJson() {
                return this.responseJson;
            }

            public int hashCode() {
                return this.responseJson.hashCode();
            }

            @NotNull
            public String toString() {
                return "Verified(responseJson=" + this.responseJson + ")";
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/geetst/GeeTestHelper$Scenario;", "", "captchaIdRes", "", "(Ljava/lang/String;II)V", "getCaptchaIdRes", "()I", "DEFAULT", "LOGIN", "REGISTER", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Scenario {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Scenario[] $VALUES;
        public static final Scenario DEFAULT = new Scenario("DEFAULT", 0, R.string.gt4_captcha_default);
        public static final Scenario LOGIN = new Scenario("LOGIN", 1, R.string.gt4_captcha_login);
        public static final Scenario REGISTER = new Scenario("REGISTER", 2, R.string.gt4_captcha_register);
        private final int captchaIdRes;

        private static final /* synthetic */ Scenario[] $values() {
            return new Scenario[]{DEFAULT, LOGIN, REGISTER};
        }

        static {
            Scenario[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private Scenario(@StringRes String str, int i, int i2) {
            this.captchaIdRes = i2;
        }

        @NotNull
        public static EnumEntries<Scenario> getEntries() {
            return $ENTRIES;
        }

        public static Scenario valueOf(String str) {
            return (Scenario) Enum.valueOf(Scenario.class, str);
        }

        public static Scenario[] values() {
            return (Scenario[]) $VALUES.clone();
        }

        public final int getCaptchaIdRes() {
            return this.captchaIdRes;
        }
    }

    public GeeTestHelper(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    private final GTCaptcha4Config defaultConfig() {
        GTCaptcha4Config build = new GTCaptcha4Config.Builder().setDebug(false).setLanguage("zh").setTimeOut(9000).setCanceledOnTouchOutside(false).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    @JvmStatic
    public static final boolean isLikelyGt4ServerSecondVerifyPayload(@Nullable String str) {
        return INSTANCE.isLikelyGt4ServerSecondVerifyPayload(str);
    }

    @JvmStatic
    public static final boolean isLikelyGt4UserAnswerWrongPayload(@Nullable String str) {
        return INSTANCE.isLikelyGt4UserAnswerWrongPayload(str);
    }

    @JvmStatic
    public static final Pair<Boolean, String> isSupportWebView(@NotNull Activity activity) {
        return INSTANCE.isSupportWebView(activity);
    }

    public static /* synthetic */ void preload$default(GeeTestHelper geeTestHelper, String str, GTCaptcha4Config gTCaptcha4Config, int i, Object obj) {
        if ((i & 2) != 0) {
            gTCaptcha4Config = geeTestHelper.defaultConfig();
        }
        geeTestHelper.preload(str, gTCaptcha4Config);
    }

    private final void rebindIfNeeded(String captchaId, GTCaptcha4Config config) {
        if (!Intrinsics.areEqual(this.boundCaptchaId, captchaId) || this.client == null) {
            GTCaptcha4Client gTCaptcha4Client = this.client;
            if (gTCaptcha4Client != null) {
                gTCaptcha4Client.destroy();
            }
            if (config == null) {
                config = defaultConfig();
            }
            this.client = GTCaptcha4Client.getClient(this.activity).init(captchaId, config);
            this.boundCaptchaId = captchaId;
        }
    }

    public static /* synthetic */ void verify$default(GeeTestHelper geeTestHelper, String str, GeeTestListener geeTestListener, GTCaptcha4Config gTCaptcha4Config, int i, Object obj) {
        if ((i & 4) != 0) {
            gTCaptcha4Config = geeTestHelper.defaultConfig();
        }
        geeTestHelper.verify(str, geeTestListener, gTCaptcha4Config);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void verify$lambda$0(GeeTestListener listener, boolean z, String str) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        Intrinsics.checkNotNull(str);
        listener.onSuccess(z, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void verify$lambda$1(GeeTestListener listener, String str) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        Intrinsics.checkNotNull(str);
        listener.onFailure(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void verify$lambda$2(GeeTestListener listener) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        listener.onWebViewShow();
    }

    public static /* synthetic */ void verifyForResult$default(GeeTestHelper geeTestHelper, String str, Function1 function1, GTCaptcha4Config gTCaptcha4Config, int i, Object obj) {
        if ((i & 4) != 0) {
            gTCaptcha4Config = geeTestHelper.defaultConfig();
        }
        geeTestHelper.verifyForResult(str, (Function1<? super GeeTestUiResult, Unit>) function1, gTCaptcha4Config);
    }

    public final void cancel() {
        GTCaptcha4Client gTCaptcha4Client = this.client;
        if (gTCaptcha4Client != null) {
            gTCaptcha4Client.cancel();
        }
    }

    public final void destroy() {
        GTCaptcha4Client gTCaptcha4Client = this.client;
        if (gTCaptcha4Client != null) {
            gTCaptcha4Client.destroy();
        }
        this.client = null;
        this.boundCaptchaId = null;
    }

    public final void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        GTCaptcha4Client gTCaptcha4Client = this.client;
        if (gTCaptcha4Client != null) {
            gTCaptcha4Client.configurationChanged(newConfig);
        }
    }

    @JvmOverloads
    public final void preload(@NotNull Scenario scenario) {
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        preload$default(this, scenario, (GTCaptcha4Config) null, 2, (Object) null);
    }

    @NotNull
    public final String scenarioCaptchaId(@NotNull Scenario scenario) {
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        String string = this.activity.getString(scenario.getCaptchaIdRes());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmOverloads
    public final void verify(@NotNull Scenario scenario, @NotNull GeeTestListener listener) {
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        Intrinsics.checkNotNullParameter(listener, "listener");
        verify$default(this, scenario, listener, (GTCaptcha4Config) null, 4, (Object) null);
    }

    public final void verifyForResult(@NotNull String captchaId, @NotNull final Function1<? super GeeTestUiResult, Unit> onResult, @Nullable GTCaptcha4Config config) {
        Intrinsics.checkNotNullParameter(captchaId, "captchaId");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        verify(captchaId, new GeeTestListener() { // from class: com.zjwh.android_wh_physicalfitness.utils.geetst.GeeTestHelper$verifyForResult$1
            @Override // com.zjwh.android_wh_physicalfitness.utils.geetst.GeeTestHelper.GeeTestListener
            public void onFailure(@NotNull String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                onResult.invoke(new GeeTestHelper.GeeTestUiResult.Failed(error));
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.geetst.GeeTestHelper.GeeTestListener
            public void onSuccess(boolean status, @NotNull String response) {
                Intrinsics.checkNotNullParameter(response, "response");
                onResult.invoke(GeeTestHelper.INSTANCE.onSuccessToUiResult(status, response));
            }

            @Override // com.zjwh.android_wh_physicalfitness.utils.geetst.GeeTestHelper.GeeTestListener
            public void onWebViewShow() {
                GeeTestHelper.GeeTestListener.DefaultImpls.onWebViewShow(this);
            }
        }, config);
    }

    @JvmOverloads
    public final void preload(@NotNull String captchaId) {
        Intrinsics.checkNotNullParameter(captchaId, "captchaId");
        preload$default(this, captchaId, (GTCaptcha4Config) null, 2, (Object) null);
    }

    @JvmOverloads
    public final void verify(@NotNull String captchaId, @NotNull GeeTestListener listener) {
        Intrinsics.checkNotNullParameter(captchaId, "captchaId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        verify$default(this, captchaId, listener, (GTCaptcha4Config) null, 4, (Object) null);
    }

    public static /* synthetic */ void preload$default(GeeTestHelper geeTestHelper, Scenario scenario, GTCaptcha4Config gTCaptcha4Config, int i, Object obj) {
        if ((i & 2) != 0) {
            gTCaptcha4Config = geeTestHelper.defaultConfig();
        }
        geeTestHelper.preload(scenario, gTCaptcha4Config);
    }

    public static /* synthetic */ void verify$default(GeeTestHelper geeTestHelper, Scenario scenario, GeeTestListener geeTestListener, GTCaptcha4Config gTCaptcha4Config, int i, Object obj) {
        if ((i & 4) != 0) {
            gTCaptcha4Config = geeTestHelper.defaultConfig();
        }
        geeTestHelper.verify(scenario, geeTestListener, gTCaptcha4Config);
    }

    public static /* synthetic */ void verifyForResult$default(GeeTestHelper geeTestHelper, Scenario scenario, Function1 function1, GTCaptcha4Config gTCaptcha4Config, int i, Object obj) {
        if ((i & 4) != 0) {
            gTCaptcha4Config = geeTestHelper.defaultConfig();
        }
        geeTestHelper.verifyForResult(scenario, (Function1<? super GeeTestUiResult, Unit>) function1, gTCaptcha4Config);
    }

    @JvmOverloads
    public final void preload(@NotNull String captchaId, @Nullable GTCaptcha4Config config) {
        Intrinsics.checkNotNullParameter(captchaId, "captchaId");
        if (StringsKt.isBlank(captchaId)) {
            return;
        }
        rebindIfNeeded(captchaId, config);
    }

    @JvmOverloads
    public final void verify(@NotNull String captchaId, @NotNull final GeeTestListener listener, @Nullable GTCaptcha4Config config) {
        GTCaptcha4Client addOnSuccessListener;
        GTCaptcha4Client addOnFailureListener;
        GTCaptcha4Client addOnWebViewShowListener;
        Intrinsics.checkNotNullParameter(captchaId, "captchaId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (StringsKt.isBlank(captchaId)) {
            listener.onFailure("{\"code\":\"-1\",\"msg\":\"captchaId 未配置\"}");
            return;
        }
        rebindIfNeeded(captchaId, config);
        GTCaptcha4Client gTCaptcha4Client = this.client;
        if (gTCaptcha4Client != null) {
            gTCaptcha4Client.setLogEnable(false);
        }
        GTCaptcha4Client gTCaptcha4Client2 = this.client;
        if (gTCaptcha4Client2 == null || (addOnSuccessListener = gTCaptcha4Client2.addOnSuccessListener(new GTCaptcha4Client.OnSuccessListener() { // from class: wq
            @Override // com.geetest.captcha.GTCaptcha4Client.OnSuccessListener
            public final void onSuccess(boolean z, String str) {
                GeeTestHelper.verify$lambda$0(GeeTestHelper.GeeTestListener.this, z, str);
            }
        })) == null || (addOnFailureListener = addOnSuccessListener.addOnFailureListener(new GTCaptcha4Client.OnFailureListener() { // from class: xq
            @Override // com.geetest.captcha.GTCaptcha4Client.OnFailureListener
            public final void onFailure(String str) {
                GeeTestHelper.verify$lambda$1(GeeTestHelper.GeeTestListener.this, str);
            }
        })) == null || (addOnWebViewShowListener = addOnFailureListener.addOnWebViewShowListener(new GTCaptcha4Client.OnWebViewShowListener() { // from class: yq
            @Override // com.geetest.captcha.GTCaptcha4Client.OnWebViewShowListener
            public final void onWebViewShow() {
                GeeTestHelper.verify$lambda$2(GeeTestHelper.GeeTestListener.this);
            }
        })) == null) {
            return;
        }
        addOnWebViewShowListener.verifyWithCaptcha();
    }

    public final void verifyForResult(@NotNull Scenario scenario, @NotNull Function1<? super GeeTestUiResult, Unit> onResult, @Nullable GTCaptcha4Config config) {
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        verifyForResult(scenarioCaptchaId(scenario), onResult, config);
    }

    @JvmOverloads
    public final void preload(@NotNull Scenario scenario, @Nullable GTCaptcha4Config config) {
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        preload(scenarioCaptchaId(scenario), config);
    }

    @JvmOverloads
    public final void verify(@NotNull Scenario scenario, @NotNull GeeTestListener listener, @Nullable GTCaptcha4Config config) {
        Intrinsics.checkNotNullParameter(scenario, "scenario");
        Intrinsics.checkNotNullParameter(listener, "listener");
        verify(scenarioCaptchaId(scenario), listener, config);
    }
}
