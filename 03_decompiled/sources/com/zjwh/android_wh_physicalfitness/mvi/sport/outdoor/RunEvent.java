package com.zjwh.android_wh_physicalfitness.mvi.sport.outdoor;

import android.text.SpannableString;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.zjwh.android_wh_physicalfitness.entity.GetDrawChanceBean;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.utils.music.VoiceAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0014\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0014\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*¨\u0006+"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "", "()V", "ChangeInArea", "CheckGPS", "DismissUploadDialog", "FinishActivity", "NavigateToDetail", "NavigateToHistory", "PassFivePoint", "PlaySound", "ShowCountdown", "ShowFinishConfirm", "ShowFreezeTip", "ShowGpsDialog", "ShowNetworkTimeError", "ShowPauseTimeDialog", "ShowUploadDialog", "ShowUploadFailed", "ShowWarning", "Vibrate", "Voice", "ZoomTo", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ChangeInArea;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$CheckGPS;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$DismissUploadDialog;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$FinishActivity;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$NavigateToDetail;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$NavigateToHistory;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$PassFivePoint;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$PlaySound;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowCountdown;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowFinishConfirm;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowFreezeTip;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowGpsDialog;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowNetworkTimeError;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowPauseTimeDialog;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowUploadDialog;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowUploadFailed;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowWarning;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$Vibrate;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$Voice;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ZoomTo;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class RunEvent {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ChangeInArea;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "inArea", "", "(Z)V", "getInArea", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ChangeInArea extends RunEvent {
        private final boolean inArea;

        public ChangeInArea(boolean z) {
            super(null);
            this.inArea = z;
        }

        public static /* synthetic */ ChangeInArea copy$default(ChangeInArea changeInArea, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = changeInArea.inArea;
            }
            return changeInArea.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getInArea() {
            return this.inArea;
        }

        @NotNull
        public final ChangeInArea copy(boolean inArea) {
            return new ChangeInArea(inArea);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ChangeInArea) && this.inArea == ((ChangeInArea) other).inArea;
        }

        public final boolean getInArea() {
            return this.inArea;
        }

        public int hashCode() {
            return Boolean.hashCode(this.inArea);
        }

        @NotNull
        public String toString() {
            return "ChangeInArea(inArea=" + this.inArea + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$CheckGPS;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class CheckGPS extends RunEvent {

        @NotNull
        public static final CheckGPS INSTANCE = new CheckGPS();

        private CheckGPS() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof CheckGPS);
        }

        public int hashCode() {
            return 1914540044;
        }

        @NotNull
        public String toString() {
            return "CheckGPS";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$DismissUploadDialog;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DismissUploadDialog extends RunEvent {

        @NotNull
        public static final DismissUploadDialog INSTANCE = new DismissUploadDialog();

        private DismissUploadDialog() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof DismissUploadDialog);
        }

        public int hashCode() {
            return -452959607;
        }

        @NotNull
        public String toString() {
            return "DismissUploadDialog";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$FinishActivity;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class FinishActivity extends RunEvent {

        @NotNull
        public static final FinishActivity INSTANCE = new FinishActivity();

        private FinishActivity() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof FinishActivity);
        }

        public int hashCode() {
            return -1099649332;
        }

        @NotNull
        public String toString() {
            return "FinishActivity";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$NavigateToDetail;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", WebViewActivity.SPORT_TYPE, "", "recordId", Constant.MAP_KEY_UUID, "", "bean", "Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;", "(IILjava/lang/String;Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;)V", "getBean", "()Lcom/zjwh/android_wh_physicalfitness/entity/GetDrawChanceBean;", "getRecordId", "()I", "getSportType", "getUuid", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class NavigateToDetail extends RunEvent {

        @Nullable
        private final GetDrawChanceBean bean;
        private final int recordId;
        private final int sportType;

        @Nullable
        private final String uuid;

        public NavigateToDetail(int i, int i2, @Nullable String str, @Nullable GetDrawChanceBean getDrawChanceBean) {
            super(null);
            this.sportType = i;
            this.recordId = i2;
            this.uuid = str;
            this.bean = getDrawChanceBean;
        }

        public static /* synthetic */ NavigateToDetail copy$default(NavigateToDetail navigateToDetail, int i, int i2, String str, GetDrawChanceBean getDrawChanceBean, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = navigateToDetail.sportType;
            }
            if ((i3 & 2) != 0) {
                i2 = navigateToDetail.recordId;
            }
            if ((i3 & 4) != 0) {
                str = navigateToDetail.uuid;
            }
            if ((i3 & 8) != 0) {
                getDrawChanceBean = navigateToDetail.bean;
            }
            return navigateToDetail.copy(i, i2, str, getDrawChanceBean);
        }

        /* renamed from: component1, reason: from getter */
        public final int getSportType() {
            return this.sportType;
        }

        /* renamed from: component2, reason: from getter */
        public final int getRecordId() {
            return this.recordId;
        }

        @Nullable
        /* renamed from: component3, reason: from getter */
        public final String getUuid() {
            return this.uuid;
        }

        @Nullable
        /* renamed from: component4, reason: from getter */
        public final GetDrawChanceBean getBean() {
            return this.bean;
        }

        @NotNull
        public final NavigateToDetail copy(int sportType, int recordId, @Nullable String uuid, @Nullable GetDrawChanceBean bean) {
            return new NavigateToDetail(sportType, recordId, uuid, bean);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigateToDetail)) {
                return false;
            }
            NavigateToDetail navigateToDetail = (NavigateToDetail) other;
            return this.sportType == navigateToDetail.sportType && this.recordId == navigateToDetail.recordId && Intrinsics.areEqual(this.uuid, navigateToDetail.uuid) && Intrinsics.areEqual(this.bean, navigateToDetail.bean);
        }

        @Nullable
        public final GetDrawChanceBean getBean() {
            return this.bean;
        }

        public final int getRecordId() {
            return this.recordId;
        }

        public final int getSportType() {
            return this.sportType;
        }

        @Nullable
        public final String getUuid() {
            return this.uuid;
        }

        public int hashCode() {
            int hashCode = ((Integer.hashCode(this.sportType) * 31) + Integer.hashCode(this.recordId)) * 31;
            String str = this.uuid;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            GetDrawChanceBean getDrawChanceBean = this.bean;
            return hashCode2 + (getDrawChanceBean != null ? getDrawChanceBean.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NavigateToDetail(sportType=" + this.sportType + ", recordId=" + this.recordId + ", uuid=" + this.uuid + ", bean=" + this.bean + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$NavigateToHistory;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class NavigateToHistory extends RunEvent {

        @NotNull
        public static final NavigateToHistory INSTANCE = new NavigateToHistory();

        private NavigateToHistory() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof NavigateToHistory);
        }

        public int hashCode() {
            return 1737172190;
        }

        @NotNull
        public String toString() {
            return "NavigateToHistory";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$PassFivePoint;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "fivePointId", "", "isComplete", "", "passCount", "(IZI)V", "getFivePointId", "()I", "()Z", "getPassCount", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PassFivePoint extends RunEvent {
        private final int fivePointId;
        private final boolean isComplete;
        private final int passCount;

        public PassFivePoint(int i, boolean z, int i2) {
            super(null);
            this.fivePointId = i;
            this.isComplete = z;
            this.passCount = i2;
        }

        public static /* synthetic */ PassFivePoint copy$default(PassFivePoint passFivePoint, int i, boolean z, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = passFivePoint.fivePointId;
            }
            if ((i3 & 2) != 0) {
                z = passFivePoint.isComplete;
            }
            if ((i3 & 4) != 0) {
                i2 = passFivePoint.passCount;
            }
            return passFivePoint.copy(i, z, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getFivePointId() {
            return this.fivePointId;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getIsComplete() {
            return this.isComplete;
        }

        /* renamed from: component3, reason: from getter */
        public final int getPassCount() {
            return this.passCount;
        }

        @NotNull
        public final PassFivePoint copy(int fivePointId, boolean isComplete, int passCount) {
            return new PassFivePoint(fivePointId, isComplete, passCount);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PassFivePoint)) {
                return false;
            }
            PassFivePoint passFivePoint = (PassFivePoint) other;
            return this.fivePointId == passFivePoint.fivePointId && this.isComplete == passFivePoint.isComplete && this.passCount == passFivePoint.passCount;
        }

        public final int getFivePointId() {
            return this.fivePointId;
        }

        public final int getPassCount() {
            return this.passCount;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.fivePointId) * 31) + Boolean.hashCode(this.isComplete)) * 31) + Integer.hashCode(this.passCount);
        }

        public final boolean isComplete() {
            return this.isComplete;
        }

        @NotNull
        public String toString() {
            return "PassFivePoint(fivePointId=" + this.fivePointId + ", isComplete=" + this.isComplete + ", passCount=" + this.passCount + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$PlaySound;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "soundId", "", "(I)V", "getSoundId", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PlaySound extends RunEvent {
        private final int soundId;

        public PlaySound(int i) {
            super(null);
            this.soundId = i;
        }

        public static /* synthetic */ PlaySound copy$default(PlaySound playSound, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = playSound.soundId;
            }
            return playSound.copy(i);
        }

        /* renamed from: component1, reason: from getter */
        public final int getSoundId() {
            return this.soundId;
        }

        @NotNull
        public final PlaySound copy(int soundId) {
            return new PlaySound(soundId);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PlaySound) && this.soundId == ((PlaySound) other).soundId;
        }

        public final int getSoundId() {
            return this.soundId;
        }

        public int hashCode() {
            return Integer.hashCode(this.soundId);
        }

        @NotNull
        public String toString() {
            return "PlaySound(soundId=" + this.soundId + ")";
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowCountdown;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ShowCountdown extends RunEvent {

        @NotNull
        public static final ShowCountdown INSTANCE = new ShowCountdown();

        private ShowCountdown() {
            super(null);
        }

        public boolean equals(@Nullable Object other) {
            return this == other || (other instanceof ShowCountdown);
        }

        public int hashCode() {
            return -543444886;
        }

        @NotNull
        public String toString() {
            return "ShowCountdown";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowFinishConfirm;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "tipMsg", "Landroid/text/SpannableString;", "(Landroid/text/SpannableString;)V", "getTipMsg", "()Landroid/text/SpannableString;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ShowFinishConfirm extends RunEvent {

        @NotNull
        private final SpannableString tipMsg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowFinishConfirm(@NotNull SpannableString tipMsg) {
            super(null);
            Intrinsics.checkNotNullParameter(tipMsg, "tipMsg");
            this.tipMsg = tipMsg;
        }

        public static /* synthetic */ ShowFinishConfirm copy$default(ShowFinishConfirm showFinishConfirm, SpannableString spannableString, int i, Object obj) {
            if ((i & 1) != 0) {
                spannableString = showFinishConfirm.tipMsg;
            }
            return showFinishConfirm.copy(spannableString);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final SpannableString getTipMsg() {
            return this.tipMsg;
        }

        @NotNull
        public final ShowFinishConfirm copy(@NotNull SpannableString tipMsg) {
            Intrinsics.checkNotNullParameter(tipMsg, "tipMsg");
            return new ShowFinishConfirm(tipMsg);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowFinishConfirm) && Intrinsics.areEqual(this.tipMsg, ((ShowFinishConfirm) other).tipMsg);
        }

        @NotNull
        public final SpannableString getTipMsg() {
            return this.tipMsg;
        }

        public int hashCode() {
            return this.tipMsg.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowFinishConfirm(tipMsg=" + ((Object) this.tipMsg) + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowFreezeTip;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "msg", "", "(Ljava/lang/String;)V", "getMsg", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ShowFreezeTip extends RunEvent {

        @NotNull
        private final String msg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowFreezeTip(@NotNull String msg) {
            super(null);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
        }

        public static /* synthetic */ ShowFreezeTip copy$default(ShowFreezeTip showFreezeTip, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = showFreezeTip.msg;
            }
            return showFreezeTip.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getMsg() {
            return this.msg;
        }

        @NotNull
        public final ShowFreezeTip copy(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new ShowFreezeTip(msg);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowFreezeTip) && Intrinsics.areEqual(this.msg, ((ShowFreezeTip) other).msg);
        }

        @NotNull
        public final String getMsg() {
            return this.msg;
        }

        public int hashCode() {
            return this.msg.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowFreezeTip(msg=" + this.msg + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowGpsDialog;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "msg", "", "(Ljava/lang/String;)V", "getMsg", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ShowGpsDialog extends RunEvent {

        @Nullable
        private final String msg;

        /* JADX WARN: Multi-variable type inference failed */
        public ShowGpsDialog() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public static /* synthetic */ ShowGpsDialog copy$default(ShowGpsDialog showGpsDialog, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = showGpsDialog.msg;
            }
            return showGpsDialog.copy(str);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final String getMsg() {
            return this.msg;
        }

        @NotNull
        public final ShowGpsDialog copy(@Nullable String msg) {
            return new ShowGpsDialog(msg);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowGpsDialog) && Intrinsics.areEqual(this.msg, ((ShowGpsDialog) other).msg);
        }

        @Nullable
        public final String getMsg() {
            return this.msg;
        }

        public int hashCode() {
            String str = this.msg;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowGpsDialog(msg=" + this.msg + ")";
        }

        public ShowGpsDialog(@Nullable String str) {
            super(null);
            this.msg = str;
        }

        public /* synthetic */ ShowGpsDialog(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowNetworkTimeError;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "msg", "", "(Ljava/lang/String;)V", "getMsg", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ShowNetworkTimeError extends RunEvent {

        @NotNull
        private final String msg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowNetworkTimeError(@NotNull String msg) {
            super(null);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
        }

        public static /* synthetic */ ShowNetworkTimeError copy$default(ShowNetworkTimeError showNetworkTimeError, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = showNetworkTimeError.msg;
            }
            return showNetworkTimeError.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getMsg() {
            return this.msg;
        }

        @NotNull
        public final ShowNetworkTimeError copy(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new ShowNetworkTimeError(msg);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowNetworkTimeError) && Intrinsics.areEqual(this.msg, ((ShowNetworkTimeError) other).msg);
        }

        @NotNull
        public final String getMsg() {
            return this.msg;
        }

        public int hashCode() {
            return this.msg.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowNetworkTimeError(msg=" + this.msg + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowPauseTimeDialog;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "msg", "", "(Ljava/lang/String;)V", "getMsg", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ShowPauseTimeDialog extends RunEvent {

        @NotNull
        private final String msg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowPauseTimeDialog(@NotNull String msg) {
            super(null);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
        }

        public static /* synthetic */ ShowPauseTimeDialog copy$default(ShowPauseTimeDialog showPauseTimeDialog, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = showPauseTimeDialog.msg;
            }
            return showPauseTimeDialog.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getMsg() {
            return this.msg;
        }

        @NotNull
        public final ShowPauseTimeDialog copy(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new ShowPauseTimeDialog(msg);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowPauseTimeDialog) && Intrinsics.areEqual(this.msg, ((ShowPauseTimeDialog) other).msg);
        }

        @NotNull
        public final String getMsg() {
            return this.msg;
        }

        public int hashCode() {
            return this.msg.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowPauseTimeDialog(msg=" + this.msg + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowUploadDialog;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "style", "", "(I)V", "getStyle", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ShowUploadDialog extends RunEvent {
        private final int style;

        public ShowUploadDialog(int i) {
            super(null);
            this.style = i;
        }

        public static /* synthetic */ ShowUploadDialog copy$default(ShowUploadDialog showUploadDialog, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = showUploadDialog.style;
            }
            return showUploadDialog.copy(i);
        }

        /* renamed from: component1, reason: from getter */
        public final int getStyle() {
            return this.style;
        }

        @NotNull
        public final ShowUploadDialog copy(int style) {
            return new ShowUploadDialog(style);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowUploadDialog) && this.style == ((ShowUploadDialog) other).style;
        }

        public final int getStyle() {
            return this.style;
        }

        public int hashCode() {
            return Integer.hashCode(this.style);
        }

        @NotNull
        public String toString() {
            return "ShowUploadDialog(style=" + this.style + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowUploadFailed;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "title", "", "message", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getTitle", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ShowUploadFailed extends RunEvent {

        @NotNull
        private final String message;

        @NotNull
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowUploadFailed(@NotNull String title, @NotNull String message) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            this.title = title;
            this.message = message;
        }

        public static /* synthetic */ ShowUploadFailed copy$default(ShowUploadFailed showUploadFailed, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = showUploadFailed.title;
            }
            if ((i & 2) != 0) {
                str2 = showUploadFailed.message;
            }
            return showUploadFailed.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final ShowUploadFailed copy(@NotNull String title, @NotNull String message) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            return new ShowUploadFailed(title, message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShowUploadFailed)) {
                return false;
            }
            ShowUploadFailed showUploadFailed = (ShowUploadFailed) other;
            return Intrinsics.areEqual(this.title, showUploadFailed.title) && Intrinsics.areEqual(this.message, showUploadFailed.message);
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowUploadFailed(title=" + this.title + ", message=" + this.message + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ShowWarning;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "msg", "", "(Ljava/lang/String;)V", "getMsg", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ShowWarning extends RunEvent {

        @NotNull
        private final String msg;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowWarning(@NotNull String msg) {
            super(null);
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.msg = msg;
        }

        public static /* synthetic */ ShowWarning copy$default(ShowWarning showWarning, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = showWarning.msg;
            }
            return showWarning.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getMsg() {
            return this.msg;
        }

        @NotNull
        public final ShowWarning copy(@NotNull String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            return new ShowWarning(msg);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowWarning) && Intrinsics.areEqual(this.msg, ((ShowWarning) other).msg);
        }

        @NotNull
        public final String getMsg() {
            return this.msg;
        }

        public int hashCode() {
            return this.msg.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowWarning(msg=" + this.msg + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$Vibrate;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "repeat", "", "(I)V", "getRepeat", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Vibrate extends RunEvent {
        private final int repeat;

        public Vibrate() {
            this(0, 1, null);
        }

        public static /* synthetic */ Vibrate copy$default(Vibrate vibrate, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = vibrate.repeat;
            }
            return vibrate.copy(i);
        }

        /* renamed from: component1, reason: from getter */
        public final int getRepeat() {
            return this.repeat;
        }

        @NotNull
        public final Vibrate copy(int repeat) {
            return new Vibrate(repeat);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Vibrate) && this.repeat == ((Vibrate) other).repeat;
        }

        public final int getRepeat() {
            return this.repeat;
        }

        public int hashCode() {
            return Integer.hashCode(this.repeat);
        }

        @NotNull
        public String toString() {
            return "Vibrate(repeat=" + this.repeat + ")";
        }

        public Vibrate(int i) {
            super(null);
            this.repeat = i;
        }

        public /* synthetic */ Vibrate(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? 1 : i);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$Voice;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "action", "Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceAction;", "(Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceAction;)V", "getAction", "()Lcom/zjwh/android_wh_physicalfitness/utils/music/VoiceAction;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Voice extends RunEvent {

        @NotNull
        private final VoiceAction action;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Voice(@NotNull VoiceAction action) {
            super(null);
            Intrinsics.checkNotNullParameter(action, "action");
            this.action = action;
        }

        public static /* synthetic */ Voice copy$default(Voice voice, VoiceAction voiceAction, int i, Object obj) {
            if ((i & 1) != 0) {
                voiceAction = voice.action;
            }
            return voice.copy(voiceAction);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final VoiceAction getAction() {
            return this.action;
        }

        @NotNull
        public final Voice copy(@NotNull VoiceAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            return new Voice(action);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Voice) && Intrinsics.areEqual(this.action, ((Voice) other).action);
        }

        @NotNull
        public final VoiceAction getAction() {
            return this.action;
        }

        public int hashCode() {
            return this.action.hashCode();
        }

        @NotNull
        public String toString() {
            return "Voice(action=" + this.action + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent$ZoomTo;", "Lcom/zjwh/android_wh_physicalfitness/mvi/sport/outdoor/RunEvent;", "zoom", "", "(F)V", "getZoom", "()F", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ZoomTo extends RunEvent {
        private final float zoom;

        public ZoomTo(float f) {
            super(null);
            this.zoom = f;
        }

        public static /* synthetic */ ZoomTo copy$default(ZoomTo zoomTo, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = zoomTo.zoom;
            }
            return zoomTo.copy(f);
        }

        /* renamed from: component1, reason: from getter */
        public final float getZoom() {
            return this.zoom;
        }

        @NotNull
        public final ZoomTo copy(float zoom) {
            return new ZoomTo(zoom);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ZoomTo) && Float.compare(this.zoom, ((ZoomTo) other).zoom) == 0;
        }

        public final float getZoom() {
            return this.zoom;
        }

        public int hashCode() {
            return Float.hashCode(this.zoom);
        }

        @NotNull
        public String toString() {
            return "ZoomTo(zoom=" + this.zoom + ")";
        }
    }

    public /* synthetic */ RunEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private RunEvent() {
    }
}
