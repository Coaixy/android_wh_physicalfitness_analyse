package com.zjwh.android_wh_physicalfitness.baiduFace.enetiy;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Result;", "", "face_list", "", "Lcom/zjwh/android_wh_physicalfitness/baiduFace/enetiy/Face;", "face_num", "", "(Ljava/util/List;I)V", "getFace_list", "()Ljava/util/List;", "getFace_num", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class Result {

    @NotNull
    private final List<Face> face_list;
    private final int face_num;

    public Result(@NotNull List<Face> face_list, int i) {
        Intrinsics.checkNotNullParameter(face_list, "face_list");
        this.face_list = face_list;
        this.face_num = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Result copy$default(Result result, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = result.face_list;
        }
        if ((i2 & 2) != 0) {
            i = result.face_num;
        }
        return result.copy(list, i);
    }

    @NotNull
    public final List<Face> component1() {
        return this.face_list;
    }

    /* renamed from: component2, reason: from getter */
    public final int getFace_num() {
        return this.face_num;
    }

    @NotNull
    public final Result copy(@NotNull List<Face> face_list, int face_num) {
        Intrinsics.checkNotNullParameter(face_list, "face_list");
        return new Result(face_list, face_num);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Result)) {
            return false;
        }
        Result result = (Result) other;
        return Intrinsics.areEqual(this.face_list, result.face_list) && this.face_num == result.face_num;
    }

    @NotNull
    public final List<Face> getFace_list() {
        return this.face_list;
    }

    public final int getFace_num() {
        return this.face_num;
    }

    public int hashCode() {
        return (this.face_list.hashCode() * 31) + Integer.hashCode(this.face_num);
    }

    @NotNull
    public String toString() {
        return "Result(face_list=" + this.face_list + ", face_num=" + this.face_num + ")";
    }
}
