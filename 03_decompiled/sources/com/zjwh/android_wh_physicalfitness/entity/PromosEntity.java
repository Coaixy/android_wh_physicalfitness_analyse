package com.zjwh.android_wh_physicalfitness.entity;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b3\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003¢\u0006\u0002\u0010\u0013J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J©\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\"\u0010;\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030<j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`=J\"\u0010>\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030<j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`=J\t\u0010?\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015¨\u0006@"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/PromosEntity;", "", "contactId", "", "creativeType", "adPosType", "actId", "goUrl", "adUrl", "rzzzid", "hotAreaHeight", "hotAreaType", "hotAreaWidth", "hotAreaX", "hotAreaY", "notifyText", RemoteMessageConst.Notification.NOTIFY_TITLE, "putEndTime", "putStartTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActId", "()Ljava/lang/String;", "getAdPosType", "getAdUrl", "getContactId", "getCreativeType", "getGoUrl", "getHotAreaHeight", "getHotAreaType", "getHotAreaWidth", "getHotAreaX", "getHotAreaY", "getNotifyText", "getNotifyTitle", "getPutEndTime", "getPutStartTime", "getRzzzid", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toMapClick", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "toMapExpose", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class PromosEntity {

    @NotNull
    private final String actId;

    @NotNull
    private final String adPosType;

    @NotNull
    private final String adUrl;

    @NotNull
    private final String contactId;

    @NotNull
    private final String creativeType;

    @NotNull
    private final String goUrl;

    @NotNull
    private final String hotAreaHeight;

    @NotNull
    private final String hotAreaType;

    @NotNull
    private final String hotAreaWidth;

    @NotNull
    private final String hotAreaX;

    @NotNull
    private final String hotAreaY;

    @NotNull
    private final String notifyText;

    @NotNull
    private final String notifyTitle;

    @NotNull
    private final String putEndTime;

    @NotNull
    private final String putStartTime;

    @NotNull
    private final String rzzzid;

    public PromosEntity(@NotNull String contactId, @NotNull String creativeType, @NotNull String adPosType, @NotNull String actId, @NotNull String goUrl, @NotNull String adUrl, @NotNull String rzzzid, @NotNull String hotAreaHeight, @NotNull String hotAreaType, @NotNull String hotAreaWidth, @NotNull String hotAreaX, @NotNull String hotAreaY, @NotNull String notifyText, @NotNull String notifyTitle, @NotNull String putEndTime, @NotNull String putStartTime) {
        Intrinsics.checkNotNullParameter(contactId, "contactId");
        Intrinsics.checkNotNullParameter(creativeType, "creativeType");
        Intrinsics.checkNotNullParameter(adPosType, "adPosType");
        Intrinsics.checkNotNullParameter(actId, "actId");
        Intrinsics.checkNotNullParameter(goUrl, "goUrl");
        Intrinsics.checkNotNullParameter(adUrl, "adUrl");
        Intrinsics.checkNotNullParameter(rzzzid, "rzzzid");
        Intrinsics.checkNotNullParameter(hotAreaHeight, "hotAreaHeight");
        Intrinsics.checkNotNullParameter(hotAreaType, "hotAreaType");
        Intrinsics.checkNotNullParameter(hotAreaWidth, "hotAreaWidth");
        Intrinsics.checkNotNullParameter(hotAreaX, "hotAreaX");
        Intrinsics.checkNotNullParameter(hotAreaY, "hotAreaY");
        Intrinsics.checkNotNullParameter(notifyText, "notifyText");
        Intrinsics.checkNotNullParameter(notifyTitle, "notifyTitle");
        Intrinsics.checkNotNullParameter(putEndTime, "putEndTime");
        Intrinsics.checkNotNullParameter(putStartTime, "putStartTime");
        this.contactId = contactId;
        this.creativeType = creativeType;
        this.adPosType = adPosType;
        this.actId = actId;
        this.goUrl = goUrl;
        this.adUrl = adUrl;
        this.rzzzid = rzzzid;
        this.hotAreaHeight = hotAreaHeight;
        this.hotAreaType = hotAreaType;
        this.hotAreaWidth = hotAreaWidth;
        this.hotAreaX = hotAreaX;
        this.hotAreaY = hotAreaY;
        this.notifyText = notifyText;
        this.notifyTitle = notifyTitle;
        this.putEndTime = putEndTime;
        this.putStartTime = putStartTime;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getContactId() {
        return this.contactId;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getHotAreaWidth() {
        return this.hotAreaWidth;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final String getHotAreaX() {
        return this.hotAreaX;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final String getHotAreaY() {
        return this.hotAreaY;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getNotifyText() {
        return this.notifyText;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final String getNotifyTitle() {
        return this.notifyTitle;
    }

    @NotNull
    /* renamed from: component15, reason: from getter */
    public final String getPutEndTime() {
        return this.putEndTime;
    }

    @NotNull
    /* renamed from: component16, reason: from getter */
    public final String getPutStartTime() {
        return this.putStartTime;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getCreativeType() {
        return this.creativeType;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getAdPosType() {
        return this.adPosType;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getActId() {
        return this.actId;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getGoUrl() {
        return this.goUrl;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getAdUrl() {
        return this.adUrl;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getRzzzid() {
        return this.rzzzid;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getHotAreaHeight() {
        return this.hotAreaHeight;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getHotAreaType() {
        return this.hotAreaType;
    }

    @NotNull
    public final PromosEntity copy(@NotNull String contactId, @NotNull String creativeType, @NotNull String adPosType, @NotNull String actId, @NotNull String goUrl, @NotNull String adUrl, @NotNull String rzzzid, @NotNull String hotAreaHeight, @NotNull String hotAreaType, @NotNull String hotAreaWidth, @NotNull String hotAreaX, @NotNull String hotAreaY, @NotNull String notifyText, @NotNull String notifyTitle, @NotNull String putEndTime, @NotNull String putStartTime) {
        Intrinsics.checkNotNullParameter(contactId, "contactId");
        Intrinsics.checkNotNullParameter(creativeType, "creativeType");
        Intrinsics.checkNotNullParameter(adPosType, "adPosType");
        Intrinsics.checkNotNullParameter(actId, "actId");
        Intrinsics.checkNotNullParameter(goUrl, "goUrl");
        Intrinsics.checkNotNullParameter(adUrl, "adUrl");
        Intrinsics.checkNotNullParameter(rzzzid, "rzzzid");
        Intrinsics.checkNotNullParameter(hotAreaHeight, "hotAreaHeight");
        Intrinsics.checkNotNullParameter(hotAreaType, "hotAreaType");
        Intrinsics.checkNotNullParameter(hotAreaWidth, "hotAreaWidth");
        Intrinsics.checkNotNullParameter(hotAreaX, "hotAreaX");
        Intrinsics.checkNotNullParameter(hotAreaY, "hotAreaY");
        Intrinsics.checkNotNullParameter(notifyText, "notifyText");
        Intrinsics.checkNotNullParameter(notifyTitle, "notifyTitle");
        Intrinsics.checkNotNullParameter(putEndTime, "putEndTime");
        Intrinsics.checkNotNullParameter(putStartTime, "putStartTime");
        return new PromosEntity(contactId, creativeType, adPosType, actId, goUrl, adUrl, rzzzid, hotAreaHeight, hotAreaType, hotAreaWidth, hotAreaX, hotAreaY, notifyText, notifyTitle, putEndTime, putStartTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PromosEntity)) {
            return false;
        }
        PromosEntity promosEntity = (PromosEntity) other;
        return Intrinsics.areEqual(this.contactId, promosEntity.contactId) && Intrinsics.areEqual(this.creativeType, promosEntity.creativeType) && Intrinsics.areEqual(this.adPosType, promosEntity.adPosType) && Intrinsics.areEqual(this.actId, promosEntity.actId) && Intrinsics.areEqual(this.goUrl, promosEntity.goUrl) && Intrinsics.areEqual(this.adUrl, promosEntity.adUrl) && Intrinsics.areEqual(this.rzzzid, promosEntity.rzzzid) && Intrinsics.areEqual(this.hotAreaHeight, promosEntity.hotAreaHeight) && Intrinsics.areEqual(this.hotAreaType, promosEntity.hotAreaType) && Intrinsics.areEqual(this.hotAreaWidth, promosEntity.hotAreaWidth) && Intrinsics.areEqual(this.hotAreaX, promosEntity.hotAreaX) && Intrinsics.areEqual(this.hotAreaY, promosEntity.hotAreaY) && Intrinsics.areEqual(this.notifyText, promosEntity.notifyText) && Intrinsics.areEqual(this.notifyTitle, promosEntity.notifyTitle) && Intrinsics.areEqual(this.putEndTime, promosEntity.putEndTime) && Intrinsics.areEqual(this.putStartTime, promosEntity.putStartTime);
    }

    @NotNull
    public final String getActId() {
        return this.actId;
    }

    @NotNull
    public final String getAdPosType() {
        return this.adPosType;
    }

    @NotNull
    public final String getAdUrl() {
        return this.adUrl;
    }

    @NotNull
    public final String getContactId() {
        return this.contactId;
    }

    @NotNull
    public final String getCreativeType() {
        return this.creativeType;
    }

    @NotNull
    public final String getGoUrl() {
        return this.goUrl;
    }

    @NotNull
    public final String getHotAreaHeight() {
        return this.hotAreaHeight;
    }

    @NotNull
    public final String getHotAreaType() {
        return this.hotAreaType;
    }

    @NotNull
    public final String getHotAreaWidth() {
        return this.hotAreaWidth;
    }

    @NotNull
    public final String getHotAreaX() {
        return this.hotAreaX;
    }

    @NotNull
    public final String getHotAreaY() {
        return this.hotAreaY;
    }

    @NotNull
    public final String getNotifyText() {
        return this.notifyText;
    }

    @NotNull
    public final String getNotifyTitle() {
        return this.notifyTitle;
    }

    @NotNull
    public final String getPutEndTime() {
        return this.putEndTime;
    }

    @NotNull
    public final String getPutStartTime() {
        return this.putStartTime;
    }

    @NotNull
    public final String getRzzzid() {
        return this.rzzzid;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.contactId.hashCode() * 31) + this.creativeType.hashCode()) * 31) + this.adPosType.hashCode()) * 31) + this.actId.hashCode()) * 31) + this.goUrl.hashCode()) * 31) + this.adUrl.hashCode()) * 31) + this.rzzzid.hashCode()) * 31) + this.hotAreaHeight.hashCode()) * 31) + this.hotAreaType.hashCode()) * 31) + this.hotAreaWidth.hashCode()) * 31) + this.hotAreaX.hashCode()) * 31) + this.hotAreaY.hashCode()) * 31) + this.notifyText.hashCode()) * 31) + this.notifyTitle.hashCode()) * 31) + this.putEndTime.hashCode()) * 31) + this.putStartTime.hashCode();
    }

    @NotNull
    public final HashMap<String, String> toMapClick() {
        return MapsKt.hashMapOf(TuplesKt.to("contactId", this.contactId), TuplesKt.to("creativeType", this.creativeType), TuplesKt.to("adPosType", this.adPosType), TuplesKt.to("actId", this.actId), TuplesKt.to("goUrl", this.goUrl), TuplesKt.to("adUrl", this.adUrl), TuplesKt.to("rzzzid", this.rzzzid), TuplesKt.to("hotAreaHeight", this.hotAreaHeight), TuplesKt.to("hotAreaType", this.hotAreaType), TuplesKt.to("hotAreaWidth", this.hotAreaWidth), TuplesKt.to("hotAreaX", this.hotAreaX), TuplesKt.to("hotAreaY", this.hotAreaY), TuplesKt.to("notifyText", this.notifyText), TuplesKt.to(RemoteMessageConst.Notification.NOTIFY_TITLE, this.notifyTitle), TuplesKt.to("putEndTime", this.putEndTime), TuplesKt.to("putStartTime", this.putStartTime), TuplesKt.to("click", "1"));
    }

    @NotNull
    public final HashMap<String, String> toMapExpose() {
        return MapsKt.hashMapOf(TuplesKt.to("contactId", this.contactId), TuplesKt.to("creativeType", this.creativeType), TuplesKt.to("adPosType", this.adPosType), TuplesKt.to("actId", this.actId), TuplesKt.to("goUrl", this.goUrl), TuplesKt.to("adUrl", this.adUrl), TuplesKt.to("rzzzid", this.rzzzid), TuplesKt.to("hotAreaHeight", this.hotAreaHeight), TuplesKt.to("hotAreaType", this.hotAreaType), TuplesKt.to("hotAreaWidth", this.hotAreaWidth), TuplesKt.to("hotAreaX", this.hotAreaX), TuplesKt.to("hotAreaY", this.hotAreaY), TuplesKt.to("notifyText", this.notifyText), TuplesKt.to(RemoteMessageConst.Notification.NOTIFY_TITLE, this.notifyTitle), TuplesKt.to("putEndTime", this.putEndTime), TuplesKt.to("putStartTime", this.putStartTime), TuplesKt.to("expose", "1"));
    }

    @NotNull
    public String toString() {
        return "PromosEntity(contactId=" + this.contactId + ", creativeType=" + this.creativeType + ", adPosType=" + this.adPosType + ", actId=" + this.actId + ", goUrl=" + this.goUrl + ", adUrl=" + this.adUrl + ", rzzzid=" + this.rzzzid + ", hotAreaHeight=" + this.hotAreaHeight + ", hotAreaType=" + this.hotAreaType + ", hotAreaWidth=" + this.hotAreaWidth + ", hotAreaX=" + this.hotAreaX + ", hotAreaY=" + this.hotAreaY + ", notifyText=" + this.notifyText + ", notifyTitle=" + this.notifyTitle + ", putEndTime=" + this.putEndTime + ", putStartTime=" + this.putStartTime + ")";
    }
}
