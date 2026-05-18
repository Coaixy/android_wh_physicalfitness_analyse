package com.zjwh.android_wh_physicalfitness.entity.ai;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0010J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\fHÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J{\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0005HÖ\u0001J\u0006\u0010/\u001a\u00020,J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0012R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0012¨\u00061"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ai/SportDetailEntity;", "", "attention", "", "frequency", "", "id", "method", "model", "modelId", "name", "number", "", "type", "video", "topImg", "(Ljava/lang/String;IILjava/lang/String;IILjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAttention", "()Ljava/lang/String;", "getFrequency", "()I", "getId", "getMethod", "getModel", "getModelId", "getName", "getNumber", "()J", "getTopImg", "getType", "getVideo", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "isTimeModel", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SportDetailEntity {

    @NotNull
    private final String attention;
    private final int frequency;
    private final int id;

    @NotNull
    private final String method;
    private final int model;
    private final int modelId;

    @NotNull
    private final String name;
    private final long number;

    @Nullable
    private final String topImg;

    @NotNull
    private final String type;

    @Nullable
    private final String video;

    public SportDetailEntity(@NotNull String attention, int i, int i2, @NotNull String method, int i3, int i4, @NotNull String name, long j, @NotNull String type, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(attention, "attention");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        this.attention = attention;
        this.frequency = i;
        this.id = i2;
        this.method = method;
        this.model = i3;
        this.modelId = i4;
        this.name = name;
        this.number = j;
        this.type = type;
        this.video = str;
        this.topImg = str2;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAttention() {
        return this.attention;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getVideo() {
        return this.video;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getTopImg() {
        return this.topImg;
    }

    /* renamed from: component2, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    /* renamed from: component3, reason: from getter */
    public final int getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getMethod() {
        return this.method;
    }

    /* renamed from: component5, reason: from getter */
    public final int getModel() {
        return this.model;
    }

    /* renamed from: component6, reason: from getter */
    public final int getModelId() {
        return this.modelId;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component8, reason: from getter */
    public final long getNumber() {
        return this.number;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    public final SportDetailEntity copy(@NotNull String attention, int frequency, int id, @NotNull String method, int model, int modelId, @NotNull String name, long number, @NotNull String type, @Nullable String video, @Nullable String topImg) {
        Intrinsics.checkNotNullParameter(attention, "attention");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        return new SportDetailEntity(attention, frequency, id, method, model, modelId, name, number, type, video, topImg);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportDetailEntity)) {
            return false;
        }
        SportDetailEntity sportDetailEntity = (SportDetailEntity) other;
        return Intrinsics.areEqual(this.attention, sportDetailEntity.attention) && this.frequency == sportDetailEntity.frequency && this.id == sportDetailEntity.id && Intrinsics.areEqual(this.method, sportDetailEntity.method) && this.model == sportDetailEntity.model && this.modelId == sportDetailEntity.modelId && Intrinsics.areEqual(this.name, sportDetailEntity.name) && this.number == sportDetailEntity.number && Intrinsics.areEqual(this.type, sportDetailEntity.type) && Intrinsics.areEqual(this.video, sportDetailEntity.video) && Intrinsics.areEqual(this.topImg, sportDetailEntity.topImg);
    }

    @NotNull
    public final String getAttention() {
        return this.attention;
    }

    public final int getFrequency() {
        return this.frequency;
    }

    public final int getId() {
        return this.id;
    }

    @NotNull
    public final String getMethod() {
        return this.method;
    }

    public final int getModel() {
        return this.model;
    }

    public final int getModelId() {
        return this.modelId;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final long getNumber() {
        return this.number;
    }

    @Nullable
    public final String getTopImg() {
        return this.topImg;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final String getVideo() {
        return this.video;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((this.attention.hashCode() * 31) + Integer.hashCode(this.frequency)) * 31) + Integer.hashCode(this.id)) * 31) + this.method.hashCode()) * 31) + Integer.hashCode(this.model)) * 31) + Integer.hashCode(this.modelId)) * 31) + this.name.hashCode()) * 31) + Long.hashCode(this.number)) * 31) + this.type.hashCode()) * 31;
        String str = this.video;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.topImg;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isTimeModel() {
        return this.model == 1;
    }

    @NotNull
    public String toString() {
        return "SportDetailEntity(attention=" + this.attention + ", frequency=" + this.frequency + ", id=" + this.id + ", method=" + this.method + ", model=" + this.model + ", modelId=" + this.modelId + ", name=" + this.name + ", number=" + this.number + ", type=" + this.type + ", video=" + this.video + ", topImg=" + this.topImg + ")";
    }

    public /* synthetic */ SportDetailEntity(String str, int i, int i2, String str2, int i3, int i4, String str3, long j, String str4, String str5, String str6, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, str2, i3, i4, str3, j, str4, (i5 & 512) != 0 ? null : str5, (i5 & 1024) != 0 ? null : str6);
    }
}
