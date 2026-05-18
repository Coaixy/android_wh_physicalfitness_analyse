package com.zjwh.android_wh_physicalfitness.entity.mine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/mine/ChangeCampusBean;", "", "openChangeCampus", "", "modelStatus", "", "faceUrl", "", "url", "version", "openFaceUpload", "sourceUrl", "(ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getFaceUrl", "()Ljava/lang/String;", "getModelStatus", "()I", "getOpenChangeCampus", "()Z", "getOpenFaceUpload", "getSourceUrl", "getUrl", "getVersion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class ChangeCampusBean {

    @Nullable
    private final String faceUrl;
    private final int modelStatus;
    private final boolean openChangeCampus;
    private final boolean openFaceUpload;

    @Nullable
    private final String sourceUrl;

    @Nullable
    private final String url;

    @NotNull
    private final String version;

    public ChangeCampusBean(boolean z, int i, @Nullable String str, @Nullable String str2, @NotNull String version, boolean z2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.openChangeCampus = z;
        this.modelStatus = i;
        this.faceUrl = str;
        this.url = str2;
        this.version = version;
        this.openFaceUpload = z2;
        this.sourceUrl = str3;
    }

    @Nullable
    public final String getFaceUrl() {
        return this.faceUrl;
    }

    public final int getModelStatus() {
        return this.modelStatus;
    }

    public final boolean getOpenChangeCampus() {
        return this.openChangeCampus;
    }

    public final boolean getOpenFaceUpload() {
        return this.openFaceUpload;
    }

    @Nullable
    public final String getSourceUrl() {
        return this.sourceUrl;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }
}
