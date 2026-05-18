package com.zjwh.android_wh_physicalfitness.entity.ai;

import com.huawei.openalliance.ad.constant.br;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/CertificateEntity;", "", br.f.h, "", "file", "", "(JLjava/lang/String;)V", "getEndTime", "()J", "getFile", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class CertificateEntity {
    private final long endTime;

    @NotNull
    private final String file;

    public CertificateEntity(long j, @NotNull String file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.endTime = j;
        this.file = file;
    }

    public static /* synthetic */ CertificateEntity copy$default(CertificateEntity certificateEntity, long j, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            j = certificateEntity.endTime;
        }
        if ((i & 2) != 0) {
            str = certificateEntity.file;
        }
        return certificateEntity.copy(j, str);
    }

    /* renamed from: component1, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getFile() {
        return this.file;
    }

    @NotNull
    public final CertificateEntity copy(long endTime, @NotNull String file) {
        Intrinsics.checkNotNullParameter(file, "file");
        return new CertificateEntity(endTime, file);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CertificateEntity)) {
            return false;
        }
        CertificateEntity certificateEntity = (CertificateEntity) other;
        return this.endTime == certificateEntity.endTime && Intrinsics.areEqual(this.file, certificateEntity.file);
    }

    public final long getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final String getFile() {
        return this.file;
    }

    public int hashCode() {
        return (Long.hashCode(this.endTime) * 31) + this.file.hashCode();
    }

    @NotNull
    public String toString() {
        return "CertificateEntity(endTime=" + this.endTime + ", file=" + this.file + ")";
    }
}
