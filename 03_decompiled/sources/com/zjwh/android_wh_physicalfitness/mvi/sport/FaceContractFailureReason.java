package com.zjwh.android_wh_physicalfitness.mvi.sport;

import com.alipay.security.mobile.module.http.model.c;
import com.baidu.oauth.sdkbqt.result.OauthResult;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/FaceContractFailureReason;", "", "code", "", "description", "", "(Ljava/lang/String;IILjava/lang/String;)V", "getCode", "()I", "getDescription", "()Ljava/lang/String;", c.g, "NETWORK_ERROR", "FACE_RECOGNITION_FAILED", "BACKEND_ERROR", "TIMEOUT_OR_CANCELLED", "IMAGE_COMPRESSION_FAILED", "FACE_VERIFICATION_FAILED", "FACE_GENERATION_FAILED", "CAMERA_OPEN_FAILED", "PARAMETER_VALIDATION_FAILED", "PRE_RUN_ALIPAY_CERTIFY_POLL_TIMEOUT", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FaceContractFailureReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FaceContractFailureReason[] $VALUES;
    private final int code;

    @NotNull
    private final String description;
    public static final FaceContractFailureReason SUCCESS = new FaceContractFailureReason(c.g, 0, 0, "无失败（成功情况）");
    public static final FaceContractFailureReason NETWORK_ERROR = new FaceContractFailureReason("NETWORK_ERROR", 1, 1, OauthResult.RESULT_MSG_NETWORK_EXCEPTION);
    public static final FaceContractFailureReason FACE_RECOGNITION_FAILED = new FaceContractFailureReason("FACE_RECOGNITION_FAILED", 2, 2, "人脸识别失败");
    public static final FaceContractFailureReason BACKEND_ERROR = new FaceContractFailureReason("BACKEND_ERROR", 3, 3, "后台返回错误（非10000）");
    public static final FaceContractFailureReason TIMEOUT_OR_CANCELLED = new FaceContractFailureReason("TIMEOUT_OR_CANCELLED", 4, 4, "倒计时结束");
    public static final FaceContractFailureReason IMAGE_COMPRESSION_FAILED = new FaceContractFailureReason("IMAGE_COMPRESSION_FAILED", 5, 5, "图片压缩失败");
    public static final FaceContractFailureReason FACE_VERIFICATION_FAILED = new FaceContractFailureReason("FACE_VERIFICATION_FAILED", 6, 6, "人脸验证失败");
    public static final FaceContractFailureReason FACE_GENERATION_FAILED = new FaceContractFailureReason("FACE_GENERATION_FAILED", 7, 7, "人脸生成失败");
    public static final FaceContractFailureReason CAMERA_OPEN_FAILED = new FaceContractFailureReason("CAMERA_OPEN_FAILED", 8, 8, "相机打开失败");
    public static final FaceContractFailureReason PARAMETER_VALIDATION_FAILED = new FaceContractFailureReason("PARAMETER_VALIDATION_FAILED", 9, 9, "参数校验不成功");
    public static final FaceContractFailureReason PRE_RUN_ALIPAY_CERTIFY_POLL_TIMEOUT = new FaceContractFailureReason("PRE_RUN_ALIPAY_CERTIFY_POLL_TIMEOUT", 10, 10, "跑步开始前支付宝认证查询超时");

    private static final /* synthetic */ FaceContractFailureReason[] $values() {
        return new FaceContractFailureReason[]{SUCCESS, NETWORK_ERROR, FACE_RECOGNITION_FAILED, BACKEND_ERROR, TIMEOUT_OR_CANCELLED, IMAGE_COMPRESSION_FAILED, FACE_VERIFICATION_FAILED, FACE_GENERATION_FAILED, CAMERA_OPEN_FAILED, PARAMETER_VALIDATION_FAILED, PRE_RUN_ALIPAY_CERTIFY_POLL_TIMEOUT};
    }

    static {
        FaceContractFailureReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private FaceContractFailureReason(String str, int i, int i2, String str2) {
        this.code = i2;
        this.description = str2;
    }

    @NotNull
    public static EnumEntries<FaceContractFailureReason> getEntries() {
        return $ENTRIES;
    }

    public static FaceContractFailureReason valueOf(String str) {
        return (FaceContractFailureReason) Enum.valueOf(FaceContractFailureReason.class, str);
    }

    public static FaceContractFailureReason[] values() {
        return (FaceContractFailureReason[]) $VALUES.clone();
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }
}
