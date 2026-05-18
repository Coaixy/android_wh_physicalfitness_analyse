package com.zjwh.android_wh_physicalfitness.mvi.me.reduction;

import com.alipay.security.mobile.module.http.model.c;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/reduction/UploadStatus;", "", "(Ljava/lang/String;I)V", "NONE", "UPLOADING", c.g, "FAILED", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class UploadStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UploadStatus[] $VALUES;
    public static final UploadStatus NONE = new UploadStatus("NONE", 0);
    public static final UploadStatus UPLOADING = new UploadStatus("UPLOADING", 1);
    public static final UploadStatus SUCCESS = new UploadStatus(c.g, 2);
    public static final UploadStatus FAILED = new UploadStatus("FAILED", 3);

    private static final /* synthetic */ UploadStatus[] $values() {
        return new UploadStatus[]{NONE, UPLOADING, SUCCESS, FAILED};
    }

    static {
        UploadStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    private UploadStatus(String str, int i) {
    }

    @NotNull
    public static EnumEntries<UploadStatus> getEntries() {
        return $ENTRIES;
    }

    public static UploadStatus valueOf(String str) {
        return (UploadStatus) Enum.valueOf(UploadStatus.class, str);
    }

    public static UploadStatus[] values() {
        return (UploadStatus[]) $VALUES.clone();
    }
}
