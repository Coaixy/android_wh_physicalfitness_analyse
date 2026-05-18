package com.zjwh.android_wh_physicalfitness.entity.ad;

import com.google.gson.annotations.SerializedName;
import com.umeng.analytics.pro.bm;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0007./01234BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u000fHÆ\u0003J]\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020-HÖ\u0001R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0018\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u00065"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean;", "", "expiredOpenScreen", "Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$ExpiredOpenScreen;", "indexScreen", "Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$IndexScreen;", "returnIndexScreen", "Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$ReturnIndexScreen;", "runScreen", "Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$RunScreen;", "advOnOff", "Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$AdvOnOff;", "whiteTeacher", "Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$WhiteTeacher;", "minePageAd", "Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$MinePageAd;", "(Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$ExpiredOpenScreen;Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$IndexScreen;Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$ReturnIndexScreen;Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$RunScreen;Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$AdvOnOff;Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$WhiteTeacher;Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$MinePageAd;)V", "getAdvOnOff", "()Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$AdvOnOff;", "getExpiredOpenScreen", "()Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$ExpiredOpenScreen;", "getIndexScreen", "()Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$IndexScreen;", "getMinePageAd", "()Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$MinePageAd;", "getReturnIndexScreen", "()Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$ReturnIndexScreen;", "getRunScreen", "()Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$RunScreen;", "getWhiteTeacher", "()Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$WhiteTeacher;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AdvOnOff", "ExpiredOpenScreen", "IndexScreen", "MinePageAd", "ReturnIndexScreen", "RunScreen", "WhiteTeacher", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class XYZAdConfigBean {

    @SerializedName("adv_onoff")
    @Nullable
    private final AdvOnOff advOnOff;

    @SerializedName("expired_open_screen")
    @Nullable
    private final ExpiredOpenScreen expiredOpenScreen;

    @SerializedName("index_screen")
    @Nullable
    private final IndexScreen indexScreen;

    @SerializedName("my_page_adv")
    @Nullable
    private final MinePageAd minePageAd;

    @SerializedName("return_index_screen")
    @Nullable
    private final ReturnIndexScreen returnIndexScreen;

    @SerializedName("run_screen")
    @Nullable
    private final RunScreen runScreen;

    @SerializedName("white_teacher")
    @Nullable
    private final WhiteTeacher whiteTeacher;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J*\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$AdvOnOff;", "", "position", "", "", "onoff", "", "([Ljava/lang/String;Z)V", "getOnoff", "()Z", "getPosition", "()[Ljava/lang/String;", "[Ljava/lang/String;", "component1", "component2", "copy", "([Ljava/lang/String;Z)Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$AdvOnOff;", "equals", "other", "hashCode", "", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class AdvOnOff {
        private final boolean onoff;

        @Nullable
        private final String[] position;

        public AdvOnOff(@Nullable String[] strArr, boolean z) {
            this.position = strArr;
            this.onoff = z;
        }

        public static /* synthetic */ AdvOnOff copy$default(AdvOnOff advOnOff, String[] strArr, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                strArr = advOnOff.position;
            }
            if ((i & 2) != 0) {
                z = advOnOff.onoff;
            }
            return advOnOff.copy(strArr, z);
        }

        @Nullable
        /* renamed from: component1, reason: from getter */
        public final String[] getPosition() {
            return this.position;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getOnoff() {
            return this.onoff;
        }

        @NotNull
        public final AdvOnOff copy(@Nullable String[] position, boolean onoff) {
            return new AdvOnOff(position, onoff);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdvOnOff)) {
                return false;
            }
            AdvOnOff advOnOff = (AdvOnOff) other;
            return Intrinsics.areEqual(this.position, advOnOff.position) && this.onoff == advOnOff.onoff;
        }

        public final boolean getOnoff() {
            return this.onoff;
        }

        @Nullable
        public final String[] getPosition() {
            return this.position;
        }

        public int hashCode() {
            String[] strArr = this.position;
            return ((strArr == null ? 0 : Arrays.hashCode(strArr)) * 31) + Boolean.hashCode(this.onoff);
        }

        @NotNull
        public String toString() {
            return "AdvOnOff(position=" + Arrays.toString(this.position) + ", onoff=" + this.onoff + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$ExpiredOpenScreen;", "", bm.aY, "", "cap", "number", "(III)V", "getCap", "()I", "getInterval", "getNumber", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ExpiredOpenScreen {
        private final int cap;
        private final int interval;
        private final int number;

        public ExpiredOpenScreen(int i, int i2, int i3) {
            this.interval = i;
            this.cap = i2;
            this.number = i3;
        }

        public static /* synthetic */ ExpiredOpenScreen copy$default(ExpiredOpenScreen expiredOpenScreen, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = expiredOpenScreen.interval;
            }
            if ((i4 & 2) != 0) {
                i2 = expiredOpenScreen.cap;
            }
            if ((i4 & 4) != 0) {
                i3 = expiredOpenScreen.number;
            }
            return expiredOpenScreen.copy(i, i2, i3);
        }

        /* renamed from: component1, reason: from getter */
        public final int getInterval() {
            return this.interval;
        }

        /* renamed from: component2, reason: from getter */
        public final int getCap() {
            return this.cap;
        }

        /* renamed from: component3, reason: from getter */
        public final int getNumber() {
            return this.number;
        }

        @NotNull
        public final ExpiredOpenScreen copy(int interval, int cap, int number) {
            return new ExpiredOpenScreen(interval, cap, number);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExpiredOpenScreen)) {
                return false;
            }
            ExpiredOpenScreen expiredOpenScreen = (ExpiredOpenScreen) other;
            return this.interval == expiredOpenScreen.interval && this.cap == expiredOpenScreen.cap && this.number == expiredOpenScreen.number;
        }

        public final int getCap() {
            return this.cap;
        }

        public final int getInterval() {
            return this.interval;
        }

        public final int getNumber() {
            return this.number;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.interval) * 31) + Integer.hashCode(this.cap)) * 31) + Integer.hashCode(this.number);
        }

        @NotNull
        public String toString() {
            return "ExpiredOpenScreen(interval=" + this.interval + ", cap=" + this.cap + ", number=" + this.number + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003JE\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$IndexScreen;", "", bm.aY, "", "cap", "number", "advType", "closeBtnSize", "firstCloseBtn", "(IIIIII)V", "getAdvType", "()I", "getCap", "getCloseBtnSize", "getFirstCloseBtn", "getInterval", "getNumber", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class IndexScreen {

        @SerializedName("adv_type")
        private final int advType;
        private final int cap;

        @SerializedName("close_btn")
        private final int closeBtnSize;

        @SerializedName("first_close_btn")
        private final int firstCloseBtn;
        private final int interval;
        private final int number;

        public IndexScreen(int i, int i2, int i3, int i4, int i5, int i6) {
            this.interval = i;
            this.cap = i2;
            this.number = i3;
            this.advType = i4;
            this.closeBtnSize = i5;
            this.firstCloseBtn = i6;
        }

        public static /* synthetic */ IndexScreen copy$default(IndexScreen indexScreen, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                i = indexScreen.interval;
            }
            if ((i7 & 2) != 0) {
                i2 = indexScreen.cap;
            }
            int i8 = i2;
            if ((i7 & 4) != 0) {
                i3 = indexScreen.number;
            }
            int i9 = i3;
            if ((i7 & 8) != 0) {
                i4 = indexScreen.advType;
            }
            int i10 = i4;
            if ((i7 & 16) != 0) {
                i5 = indexScreen.closeBtnSize;
            }
            int i11 = i5;
            if ((i7 & 32) != 0) {
                i6 = indexScreen.firstCloseBtn;
            }
            return indexScreen.copy(i, i8, i9, i10, i11, i6);
        }

        /* renamed from: component1, reason: from getter */
        public final int getInterval() {
            return this.interval;
        }

        /* renamed from: component2, reason: from getter */
        public final int getCap() {
            return this.cap;
        }

        /* renamed from: component3, reason: from getter */
        public final int getNumber() {
            return this.number;
        }

        /* renamed from: component4, reason: from getter */
        public final int getAdvType() {
            return this.advType;
        }

        /* renamed from: component5, reason: from getter */
        public final int getCloseBtnSize() {
            return this.closeBtnSize;
        }

        /* renamed from: component6, reason: from getter */
        public final int getFirstCloseBtn() {
            return this.firstCloseBtn;
        }

        @NotNull
        public final IndexScreen copy(int interval, int cap, int number, int advType, int closeBtnSize, int firstCloseBtn) {
            return new IndexScreen(interval, cap, number, advType, closeBtnSize, firstCloseBtn);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IndexScreen)) {
                return false;
            }
            IndexScreen indexScreen = (IndexScreen) other;
            return this.interval == indexScreen.interval && this.cap == indexScreen.cap && this.number == indexScreen.number && this.advType == indexScreen.advType && this.closeBtnSize == indexScreen.closeBtnSize && this.firstCloseBtn == indexScreen.firstCloseBtn;
        }

        public final int getAdvType() {
            return this.advType;
        }

        public final int getCap() {
            return this.cap;
        }

        public final int getCloseBtnSize() {
            return this.closeBtnSize;
        }

        public final int getFirstCloseBtn() {
            return this.firstCloseBtn;
        }

        public final int getInterval() {
            return this.interval;
        }

        public final int getNumber() {
            return this.number;
        }

        public int hashCode() {
            return (((((((((Integer.hashCode(this.interval) * 31) + Integer.hashCode(this.cap)) * 31) + Integer.hashCode(this.number)) * 31) + Integer.hashCode(this.advType)) * 31) + Integer.hashCode(this.closeBtnSize)) * 31) + Integer.hashCode(this.firstCloseBtn);
        }

        @NotNull
        public String toString() {
            return "IndexScreen(interval=" + this.interval + ", cap=" + this.cap + ", number=" + this.number + ", advType=" + this.advType + ", closeBtnSize=" + this.closeBtnSize + ", firstCloseBtn=" + this.firstCloseBtn + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$MinePageAd;", "", bm.aY, "", "cap", "(II)V", "getCap", "()I", "getInterval", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MinePageAd {
        private final int cap;
        private final int interval;

        public MinePageAd(int i, int i2) {
            this.interval = i;
            this.cap = i2;
        }

        public static /* synthetic */ MinePageAd copy$default(MinePageAd minePageAd, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = minePageAd.interval;
            }
            if ((i3 & 2) != 0) {
                i2 = minePageAd.cap;
            }
            return minePageAd.copy(i, i2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getInterval() {
            return this.interval;
        }

        /* renamed from: component2, reason: from getter */
        public final int getCap() {
            return this.cap;
        }

        @NotNull
        public final MinePageAd copy(int interval, int cap) {
            return new MinePageAd(interval, cap);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MinePageAd)) {
                return false;
            }
            MinePageAd minePageAd = (MinePageAd) other;
            return this.interval == minePageAd.interval && this.cap == minePageAd.cap;
        }

        public final int getCap() {
            return this.cap;
        }

        public final int getInterval() {
            return this.interval;
        }

        public int hashCode() {
            return (Integer.hashCode(this.interval) * 31) + Integer.hashCode(this.cap);
        }

        @NotNull
        public String toString() {
            return "MinePageAd(interval=" + this.interval + ", cap=" + this.cap + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0011JV\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\n2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\r¨\u0006$"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$ReturnIndexScreen;", "", bm.aY, "", "cap", "number", "advType", "closeBtnSize", "firstCloseBtn", UMengHelper.UMengValue.EXPOSURE, "", "(IIIIIILjava/lang/Boolean;)V", "getAdvType", "()I", "getCap", "getCloseBtnSize", "getExposure", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getFirstCloseBtn", "getInterval", "getNumber", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(IIIIIILjava/lang/Boolean;)Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$ReturnIndexScreen;", "equals", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class ReturnIndexScreen {

        @SerializedName("adv_type")
        private final int advType;
        private final int cap;

        @SerializedName("close_btn")
        private final int closeBtnSize;

        @Nullable
        private final Boolean exposure;

        @SerializedName("first_close_btn")
        private final int firstCloseBtn;
        private final int interval;
        private final int number;

        public ReturnIndexScreen(int i, int i2, int i3, int i4, int i5, int i6, @Nullable Boolean bool) {
            this.interval = i;
            this.cap = i2;
            this.number = i3;
            this.advType = i4;
            this.closeBtnSize = i5;
            this.firstCloseBtn = i6;
            this.exposure = bool;
        }

        public static /* synthetic */ ReturnIndexScreen copy$default(ReturnIndexScreen returnIndexScreen, int i, int i2, int i3, int i4, int i5, int i6, Boolean bool, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                i = returnIndexScreen.interval;
            }
            if ((i7 & 2) != 0) {
                i2 = returnIndexScreen.cap;
            }
            int i8 = i2;
            if ((i7 & 4) != 0) {
                i3 = returnIndexScreen.number;
            }
            int i9 = i3;
            if ((i7 & 8) != 0) {
                i4 = returnIndexScreen.advType;
            }
            int i10 = i4;
            if ((i7 & 16) != 0) {
                i5 = returnIndexScreen.closeBtnSize;
            }
            int i11 = i5;
            if ((i7 & 32) != 0) {
                i6 = returnIndexScreen.firstCloseBtn;
            }
            int i12 = i6;
            if ((i7 & 64) != 0) {
                bool = returnIndexScreen.exposure;
            }
            return returnIndexScreen.copy(i, i8, i9, i10, i11, i12, bool);
        }

        /* renamed from: component1, reason: from getter */
        public final int getInterval() {
            return this.interval;
        }

        /* renamed from: component2, reason: from getter */
        public final int getCap() {
            return this.cap;
        }

        /* renamed from: component3, reason: from getter */
        public final int getNumber() {
            return this.number;
        }

        /* renamed from: component4, reason: from getter */
        public final int getAdvType() {
            return this.advType;
        }

        /* renamed from: component5, reason: from getter */
        public final int getCloseBtnSize() {
            return this.closeBtnSize;
        }

        /* renamed from: component6, reason: from getter */
        public final int getFirstCloseBtn() {
            return this.firstCloseBtn;
        }

        @Nullable
        /* renamed from: component7, reason: from getter */
        public final Boolean getExposure() {
            return this.exposure;
        }

        @NotNull
        public final ReturnIndexScreen copy(int interval, int cap, int number, int advType, int closeBtnSize, int firstCloseBtn, @Nullable Boolean exposure) {
            return new ReturnIndexScreen(interval, cap, number, advType, closeBtnSize, firstCloseBtn, exposure);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReturnIndexScreen)) {
                return false;
            }
            ReturnIndexScreen returnIndexScreen = (ReturnIndexScreen) other;
            return this.interval == returnIndexScreen.interval && this.cap == returnIndexScreen.cap && this.number == returnIndexScreen.number && this.advType == returnIndexScreen.advType && this.closeBtnSize == returnIndexScreen.closeBtnSize && this.firstCloseBtn == returnIndexScreen.firstCloseBtn && Intrinsics.areEqual(this.exposure, returnIndexScreen.exposure);
        }

        public final int getAdvType() {
            return this.advType;
        }

        public final int getCap() {
            return this.cap;
        }

        public final int getCloseBtnSize() {
            return this.closeBtnSize;
        }

        @Nullable
        public final Boolean getExposure() {
            return this.exposure;
        }

        public final int getFirstCloseBtn() {
            return this.firstCloseBtn;
        }

        public final int getInterval() {
            return this.interval;
        }

        public final int getNumber() {
            return this.number;
        }

        public int hashCode() {
            int hashCode = ((((((((((Integer.hashCode(this.interval) * 31) + Integer.hashCode(this.cap)) * 31) + Integer.hashCode(this.number)) * 31) + Integer.hashCode(this.advType)) * 31) + Integer.hashCode(this.closeBtnSize)) * 31) + Integer.hashCode(this.firstCloseBtn)) * 31;
            Boolean bool = this.exposure;
            return hashCode + (bool == null ? 0 : bool.hashCode());
        }

        @NotNull
        public String toString() {
            return "ReturnIndexScreen(interval=" + this.interval + ", cap=" + this.cap + ", number=" + this.number + ", advType=" + this.advType + ", closeBtnSize=" + this.closeBtnSize + ", firstCloseBtn=" + this.firstCloseBtn + ", exposure=" + this.exposure + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$RunScreen;", "", "advType", "", "closeBtnSize", "firstCloseBtn", "(III)V", "getAdvType", "()I", "getCloseBtnSize", "getFirstCloseBtn", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class RunScreen {

        @SerializedName("adv_type")
        private final int advType;

        @SerializedName("close_btn")
        private final int closeBtnSize;

        @SerializedName("first_close_btn")
        private final int firstCloseBtn;

        public RunScreen(int i, int i2, int i3) {
            this.advType = i;
            this.closeBtnSize = i2;
            this.firstCloseBtn = i3;
        }

        public static /* synthetic */ RunScreen copy$default(RunScreen runScreen, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = runScreen.advType;
            }
            if ((i4 & 2) != 0) {
                i2 = runScreen.closeBtnSize;
            }
            if ((i4 & 4) != 0) {
                i3 = runScreen.firstCloseBtn;
            }
            return runScreen.copy(i, i2, i3);
        }

        /* renamed from: component1, reason: from getter */
        public final int getAdvType() {
            return this.advType;
        }

        /* renamed from: component2, reason: from getter */
        public final int getCloseBtnSize() {
            return this.closeBtnSize;
        }

        /* renamed from: component3, reason: from getter */
        public final int getFirstCloseBtn() {
            return this.firstCloseBtn;
        }

        @NotNull
        public final RunScreen copy(int advType, int closeBtnSize, int firstCloseBtn) {
            return new RunScreen(advType, closeBtnSize, firstCloseBtn);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RunScreen)) {
                return false;
            }
            RunScreen runScreen = (RunScreen) other;
            return this.advType == runScreen.advType && this.closeBtnSize == runScreen.closeBtnSize && this.firstCloseBtn == runScreen.firstCloseBtn;
        }

        public final int getAdvType() {
            return this.advType;
        }

        public final int getCloseBtnSize() {
            return this.closeBtnSize;
        }

        public final int getFirstCloseBtn() {
            return this.firstCloseBtn;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.advType) * 31) + Integer.hashCode(this.closeBtnSize)) * 31) + Integer.hashCode(this.firstCloseBtn);
        }

        @NotNull
        public String toString() {
            return "RunScreen(advType=" + this.advType + ", closeBtnSize=" + this.closeBtnSize + ", firstCloseBtn=" + this.firstCloseBtn + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000b\u001a\u00020\fHÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/ad/XYZAdConfigBean$WhiteTeacher;", "", "onoff", "", "(Z)V", "getOnoff", "()Z", "component1", "copy", "equals", "other", "hashCode", "", "toString", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class WhiteTeacher {
        private final boolean onoff;

        public WhiteTeacher(boolean z) {
            this.onoff = z;
        }

        public static /* synthetic */ WhiteTeacher copy$default(WhiteTeacher whiteTeacher, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = whiteTeacher.onoff;
            }
            return whiteTeacher.copy(z);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getOnoff() {
            return this.onoff;
        }

        @NotNull
        public final WhiteTeacher copy(boolean onoff) {
            return new WhiteTeacher(onoff);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof WhiteTeacher) && this.onoff == ((WhiteTeacher) other).onoff;
        }

        public final boolean getOnoff() {
            return this.onoff;
        }

        public int hashCode() {
            return Boolean.hashCode(this.onoff);
        }

        @NotNull
        public String toString() {
            return "WhiteTeacher(onoff=" + this.onoff + ")";
        }
    }

    public XYZAdConfigBean(@Nullable ExpiredOpenScreen expiredOpenScreen, @Nullable IndexScreen indexScreen, @Nullable ReturnIndexScreen returnIndexScreen, @Nullable RunScreen runScreen, @Nullable AdvOnOff advOnOff, @Nullable WhiteTeacher whiteTeacher, @Nullable MinePageAd minePageAd) {
        this.expiredOpenScreen = expiredOpenScreen;
        this.indexScreen = indexScreen;
        this.returnIndexScreen = returnIndexScreen;
        this.runScreen = runScreen;
        this.advOnOff = advOnOff;
        this.whiteTeacher = whiteTeacher;
        this.minePageAd = minePageAd;
    }

    public static /* synthetic */ XYZAdConfigBean copy$default(XYZAdConfigBean xYZAdConfigBean, ExpiredOpenScreen expiredOpenScreen, IndexScreen indexScreen, ReturnIndexScreen returnIndexScreen, RunScreen runScreen, AdvOnOff advOnOff, WhiteTeacher whiteTeacher, MinePageAd minePageAd, int i, Object obj) {
        if ((i & 1) != 0) {
            expiredOpenScreen = xYZAdConfigBean.expiredOpenScreen;
        }
        if ((i & 2) != 0) {
            indexScreen = xYZAdConfigBean.indexScreen;
        }
        IndexScreen indexScreen2 = indexScreen;
        if ((i & 4) != 0) {
            returnIndexScreen = xYZAdConfigBean.returnIndexScreen;
        }
        ReturnIndexScreen returnIndexScreen2 = returnIndexScreen;
        if ((i & 8) != 0) {
            runScreen = xYZAdConfigBean.runScreen;
        }
        RunScreen runScreen2 = runScreen;
        if ((i & 16) != 0) {
            advOnOff = xYZAdConfigBean.advOnOff;
        }
        AdvOnOff advOnOff2 = advOnOff;
        if ((i & 32) != 0) {
            whiteTeacher = xYZAdConfigBean.whiteTeacher;
        }
        WhiteTeacher whiteTeacher2 = whiteTeacher;
        if ((i & 64) != 0) {
            minePageAd = xYZAdConfigBean.minePageAd;
        }
        return xYZAdConfigBean.copy(expiredOpenScreen, indexScreen2, returnIndexScreen2, runScreen2, advOnOff2, whiteTeacher2, minePageAd);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final ExpiredOpenScreen getExpiredOpenScreen() {
        return this.expiredOpenScreen;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final IndexScreen getIndexScreen() {
        return this.indexScreen;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final ReturnIndexScreen getReturnIndexScreen() {
        return this.returnIndexScreen;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final RunScreen getRunScreen() {
        return this.runScreen;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final AdvOnOff getAdvOnOff() {
        return this.advOnOff;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final WhiteTeacher getWhiteTeacher() {
        return this.whiteTeacher;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final MinePageAd getMinePageAd() {
        return this.minePageAd;
    }

    @NotNull
    public final XYZAdConfigBean copy(@Nullable ExpiredOpenScreen expiredOpenScreen, @Nullable IndexScreen indexScreen, @Nullable ReturnIndexScreen returnIndexScreen, @Nullable RunScreen runScreen, @Nullable AdvOnOff advOnOff, @Nullable WhiteTeacher whiteTeacher, @Nullable MinePageAd minePageAd) {
        return new XYZAdConfigBean(expiredOpenScreen, indexScreen, returnIndexScreen, runScreen, advOnOff, whiteTeacher, minePageAd);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof XYZAdConfigBean)) {
            return false;
        }
        XYZAdConfigBean xYZAdConfigBean = (XYZAdConfigBean) other;
        return Intrinsics.areEqual(this.expiredOpenScreen, xYZAdConfigBean.expiredOpenScreen) && Intrinsics.areEqual(this.indexScreen, xYZAdConfigBean.indexScreen) && Intrinsics.areEqual(this.returnIndexScreen, xYZAdConfigBean.returnIndexScreen) && Intrinsics.areEqual(this.runScreen, xYZAdConfigBean.runScreen) && Intrinsics.areEqual(this.advOnOff, xYZAdConfigBean.advOnOff) && Intrinsics.areEqual(this.whiteTeacher, xYZAdConfigBean.whiteTeacher) && Intrinsics.areEqual(this.minePageAd, xYZAdConfigBean.minePageAd);
    }

    @Nullable
    public final AdvOnOff getAdvOnOff() {
        return this.advOnOff;
    }

    @Nullable
    public final ExpiredOpenScreen getExpiredOpenScreen() {
        return this.expiredOpenScreen;
    }

    @Nullable
    public final IndexScreen getIndexScreen() {
        return this.indexScreen;
    }

    @Nullable
    public final MinePageAd getMinePageAd() {
        return this.minePageAd;
    }

    @Nullable
    public final ReturnIndexScreen getReturnIndexScreen() {
        return this.returnIndexScreen;
    }

    @Nullable
    public final RunScreen getRunScreen() {
        return this.runScreen;
    }

    @Nullable
    public final WhiteTeacher getWhiteTeacher() {
        return this.whiteTeacher;
    }

    public int hashCode() {
        ExpiredOpenScreen expiredOpenScreen = this.expiredOpenScreen;
        int hashCode = (expiredOpenScreen == null ? 0 : expiredOpenScreen.hashCode()) * 31;
        IndexScreen indexScreen = this.indexScreen;
        int hashCode2 = (hashCode + (indexScreen == null ? 0 : indexScreen.hashCode())) * 31;
        ReturnIndexScreen returnIndexScreen = this.returnIndexScreen;
        int hashCode3 = (hashCode2 + (returnIndexScreen == null ? 0 : returnIndexScreen.hashCode())) * 31;
        RunScreen runScreen = this.runScreen;
        int hashCode4 = (hashCode3 + (runScreen == null ? 0 : runScreen.hashCode())) * 31;
        AdvOnOff advOnOff = this.advOnOff;
        int hashCode5 = (hashCode4 + (advOnOff == null ? 0 : advOnOff.hashCode())) * 31;
        WhiteTeacher whiteTeacher = this.whiteTeacher;
        int hashCode6 = (hashCode5 + (whiteTeacher == null ? 0 : whiteTeacher.hashCode())) * 31;
        MinePageAd minePageAd = this.minePageAd;
        return hashCode6 + (minePageAd != null ? minePageAd.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "XYZAdConfigBean(expiredOpenScreen=" + this.expiredOpenScreen + ", indexScreen=" + this.indexScreen + ", returnIndexScreen=" + this.returnIndexScreen + ", runScreen=" + this.runScreen + ", advOnOff=" + this.advOnOff + ", whiteTeacher=" + this.whiteTeacher + ", minePageAd=" + this.minePageAd + ")";
    }
}
