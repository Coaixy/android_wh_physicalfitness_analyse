package com.zjwh.android_wh_physicalfitness.entity.homepage;

import com.zjwh.android_wh_physicalfitness.config.SpKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b<\b\u0086\b\u0018\u00002\u00020\u0001Bù\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u00106\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010<\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u0010\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u0010I\u001a\u0004\u0018\u00010\fHÆ\u0003J\u008a\u0002\u0010J\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010KJ\u0013\u0010L\u001a\u00020\u00032\b\u0010M\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010N\u001a\u00020\u0014HÖ\u0001J\t\u0010O\u001a\u00020\fHÖ\u0001R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u001b\u0010\u001cR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\u001e\u0010\u001fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b!\u0010\u001fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b\"\u0010\u001fR\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b#\u0010\u001fR\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b$\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b)\u0010&R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b*\u0010\u001fR\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b+\u0010\u001fR\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b,\u0010\u001fR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b-\u0010\u001fR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b.\u0010\u001fR\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b/\u0010\u001fR\u0015\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b0\u0010\u001fR\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b1\u0010\u001fR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b2\u0010\u001fR\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b3\u0010\u001fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010 \u001a\u0004\b4\u0010\u001f¨\u0006P"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/homepage/EntryCloseBean;", "", "PING_AN_SHIELD_CONFIG_APPVERSION", "", "SC_HOME_SHIELD_CONFIG_VERSION", "BADGE_HOME_SHIELD_CONFIG_VERSION", "BARRAGE_GLOBAL_SHIELD", "BARRAGE_CUSTOM_SHIELD_VERSION", "PINGAN_HOME_PEOPLE_SHIELD_DEVICE", "PINGAN_HOME_PEOPLE_APPVISION", "OPEN_BACKGROUND_SENSOR", "HOME_CHARACTER_BACKGROUND_IMAGE", "", "HOME_GUIDE_ARROW_DIAGRAM_IMAGE", "HOME_MEDAL_REMINDER_IMAGE", "HOME_VITALITY_IMAGE", "PINGAN_HOME_AD_SHIELD_APPVISION", "PINGAN_INSURE_SHIELD", "PRIVILEGE_BUY_CONFIG_KEY", "AD_TYPE_CONFIG_KEY", "", "BING_BIRD_SHIELD_CONFIG_VERSION", "LUFUND_SHIELD_CONFIG_VERSION", "LUFUND_SHIELD_CONFIG_ROOTUNID", "MO_XI_SHIELD", SpKey.SP_KEY_IS_DEBUG_USER, "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getAD_TYPE_CONFIG_KEY", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBADGE_HOME_SHIELD_CONFIG_VERSION", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBARRAGE_CUSTOM_SHIELD_VERSION", "getBARRAGE_GLOBAL_SHIELD", "getBING_BIRD_SHIELD_CONFIG_VERSION", "getDEBUG_USER_KEY", "getHOME_CHARACTER_BACKGROUND_IMAGE", "()Ljava/lang/String;", "getHOME_GUIDE_ARROW_DIAGRAM_IMAGE", "getHOME_MEDAL_REMINDER_IMAGE", "getHOME_VITALITY_IMAGE", "getLUFUND_SHIELD_CONFIG_ROOTUNID", "getLUFUND_SHIELD_CONFIG_VERSION", "getMO_XI_SHIELD", "getOPEN_BACKGROUND_SENSOR", "getPINGAN_HOME_AD_SHIELD_APPVISION", "getPINGAN_HOME_PEOPLE_APPVISION", "getPINGAN_HOME_PEOPLE_SHIELD_DEVICE", "getPINGAN_INSURE_SHIELD", "getPING_AN_SHIELD_CONFIG_APPVERSION", "getPRIVILEGE_BUY_CONFIG_KEY", "getSC_HOME_SHIELD_CONFIG_VERSION", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/zjwh/android_wh_physicalfitness/entity/homepage/EntryCloseBean;", "equals", "other", "hashCode", "toString", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class EntryCloseBean {

    @Nullable
    private final Integer AD_TYPE_CONFIG_KEY;

    @Nullable
    private final Boolean BADGE_HOME_SHIELD_CONFIG_VERSION;

    @Nullable
    private final Boolean BARRAGE_CUSTOM_SHIELD_VERSION;

    @Nullable
    private final Boolean BARRAGE_GLOBAL_SHIELD;

    @Nullable
    private final Boolean BING_BIRD_SHIELD_CONFIG_VERSION;

    @Nullable
    private final Boolean DEBUG_USER_KEY;

    @Nullable
    private final String HOME_CHARACTER_BACKGROUND_IMAGE;

    @Nullable
    private final String HOME_GUIDE_ARROW_DIAGRAM_IMAGE;

    @Nullable
    private final String HOME_MEDAL_REMINDER_IMAGE;

    @Nullable
    private final String HOME_VITALITY_IMAGE;

    @Nullable
    private final Boolean LUFUND_SHIELD_CONFIG_ROOTUNID;

    @Nullable
    private final Boolean LUFUND_SHIELD_CONFIG_VERSION;

    @Nullable
    private final Boolean MO_XI_SHIELD;

    @Nullable
    private final Boolean OPEN_BACKGROUND_SENSOR;

    @Nullable
    private final Boolean PINGAN_HOME_AD_SHIELD_APPVISION;

    @Nullable
    private final Boolean PINGAN_HOME_PEOPLE_APPVISION;

    @Nullable
    private final Boolean PINGAN_HOME_PEOPLE_SHIELD_DEVICE;

    @Nullable
    private final Boolean PINGAN_INSURE_SHIELD;

    @Nullable
    private final Boolean PING_AN_SHIELD_CONFIG_APPVERSION;

    @Nullable
    private final Boolean PRIVILEGE_BUY_CONFIG_KEY;

    @Nullable
    private final Boolean SC_HOME_SHIELD_CONFIG_VERSION;

    public EntryCloseBean(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable Boolean bool6, @Nullable Boolean bool7, @Nullable Boolean bool8, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Boolean bool9, @Nullable Boolean bool10, @Nullable Boolean bool11, @Nullable Integer num, @Nullable Boolean bool12, @Nullable Boolean bool13, @Nullable Boolean bool14, @Nullable Boolean bool15, @Nullable Boolean bool16) {
        this.PING_AN_SHIELD_CONFIG_APPVERSION = bool;
        this.SC_HOME_SHIELD_CONFIG_VERSION = bool2;
        this.BADGE_HOME_SHIELD_CONFIG_VERSION = bool3;
        this.BARRAGE_GLOBAL_SHIELD = bool4;
        this.BARRAGE_CUSTOM_SHIELD_VERSION = bool5;
        this.PINGAN_HOME_PEOPLE_SHIELD_DEVICE = bool6;
        this.PINGAN_HOME_PEOPLE_APPVISION = bool7;
        this.OPEN_BACKGROUND_SENSOR = bool8;
        this.HOME_CHARACTER_BACKGROUND_IMAGE = str;
        this.HOME_GUIDE_ARROW_DIAGRAM_IMAGE = str2;
        this.HOME_MEDAL_REMINDER_IMAGE = str3;
        this.HOME_VITALITY_IMAGE = str4;
        this.PINGAN_HOME_AD_SHIELD_APPVISION = bool9;
        this.PINGAN_INSURE_SHIELD = bool10;
        this.PRIVILEGE_BUY_CONFIG_KEY = bool11;
        this.AD_TYPE_CONFIG_KEY = num;
        this.BING_BIRD_SHIELD_CONFIG_VERSION = bool12;
        this.LUFUND_SHIELD_CONFIG_VERSION = bool13;
        this.LUFUND_SHIELD_CONFIG_ROOTUNID = bool14;
        this.MO_XI_SHIELD = bool15;
        this.DEBUG_USER_KEY = bool16;
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final Boolean getPING_AN_SHIELD_CONFIG_APPVERSION() {
        return this.PING_AN_SHIELD_CONFIG_APPVERSION;
    }

    @Nullable
    /* renamed from: component10, reason: from getter */
    public final String getHOME_GUIDE_ARROW_DIAGRAM_IMAGE() {
        return this.HOME_GUIDE_ARROW_DIAGRAM_IMAGE;
    }

    @Nullable
    /* renamed from: component11, reason: from getter */
    public final String getHOME_MEDAL_REMINDER_IMAGE() {
        return this.HOME_MEDAL_REMINDER_IMAGE;
    }

    @Nullable
    /* renamed from: component12, reason: from getter */
    public final String getHOME_VITALITY_IMAGE() {
        return this.HOME_VITALITY_IMAGE;
    }

    @Nullable
    /* renamed from: component13, reason: from getter */
    public final Boolean getPINGAN_HOME_AD_SHIELD_APPVISION() {
        return this.PINGAN_HOME_AD_SHIELD_APPVISION;
    }

    @Nullable
    /* renamed from: component14, reason: from getter */
    public final Boolean getPINGAN_INSURE_SHIELD() {
        return this.PINGAN_INSURE_SHIELD;
    }

    @Nullable
    /* renamed from: component15, reason: from getter */
    public final Boolean getPRIVILEGE_BUY_CONFIG_KEY() {
        return this.PRIVILEGE_BUY_CONFIG_KEY;
    }

    @Nullable
    /* renamed from: component16, reason: from getter */
    public final Integer getAD_TYPE_CONFIG_KEY() {
        return this.AD_TYPE_CONFIG_KEY;
    }

    @Nullable
    /* renamed from: component17, reason: from getter */
    public final Boolean getBING_BIRD_SHIELD_CONFIG_VERSION() {
        return this.BING_BIRD_SHIELD_CONFIG_VERSION;
    }

    @Nullable
    /* renamed from: component18, reason: from getter */
    public final Boolean getLUFUND_SHIELD_CONFIG_VERSION() {
        return this.LUFUND_SHIELD_CONFIG_VERSION;
    }

    @Nullable
    /* renamed from: component19, reason: from getter */
    public final Boolean getLUFUND_SHIELD_CONFIG_ROOTUNID() {
        return this.LUFUND_SHIELD_CONFIG_ROOTUNID;
    }

    @Nullable
    /* renamed from: component2, reason: from getter */
    public final Boolean getSC_HOME_SHIELD_CONFIG_VERSION() {
        return this.SC_HOME_SHIELD_CONFIG_VERSION;
    }

    @Nullable
    /* renamed from: component20, reason: from getter */
    public final Boolean getMO_XI_SHIELD() {
        return this.MO_XI_SHIELD;
    }

    @Nullable
    /* renamed from: component21, reason: from getter */
    public final Boolean getDEBUG_USER_KEY() {
        return this.DEBUG_USER_KEY;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final Boolean getBADGE_HOME_SHIELD_CONFIG_VERSION() {
        return this.BADGE_HOME_SHIELD_CONFIG_VERSION;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final Boolean getBARRAGE_GLOBAL_SHIELD() {
        return this.BARRAGE_GLOBAL_SHIELD;
    }

    @Nullable
    /* renamed from: component5, reason: from getter */
    public final Boolean getBARRAGE_CUSTOM_SHIELD_VERSION() {
        return this.BARRAGE_CUSTOM_SHIELD_VERSION;
    }

    @Nullable
    /* renamed from: component6, reason: from getter */
    public final Boolean getPINGAN_HOME_PEOPLE_SHIELD_DEVICE() {
        return this.PINGAN_HOME_PEOPLE_SHIELD_DEVICE;
    }

    @Nullable
    /* renamed from: component7, reason: from getter */
    public final Boolean getPINGAN_HOME_PEOPLE_APPVISION() {
        return this.PINGAN_HOME_PEOPLE_APPVISION;
    }

    @Nullable
    /* renamed from: component8, reason: from getter */
    public final Boolean getOPEN_BACKGROUND_SENSOR() {
        return this.OPEN_BACKGROUND_SENSOR;
    }

    @Nullable
    /* renamed from: component9, reason: from getter */
    public final String getHOME_CHARACTER_BACKGROUND_IMAGE() {
        return this.HOME_CHARACTER_BACKGROUND_IMAGE;
    }

    @NotNull
    public final EntryCloseBean copy(@Nullable Boolean PING_AN_SHIELD_CONFIG_APPVERSION, @Nullable Boolean SC_HOME_SHIELD_CONFIG_VERSION, @Nullable Boolean BADGE_HOME_SHIELD_CONFIG_VERSION, @Nullable Boolean BARRAGE_GLOBAL_SHIELD, @Nullable Boolean BARRAGE_CUSTOM_SHIELD_VERSION, @Nullable Boolean PINGAN_HOME_PEOPLE_SHIELD_DEVICE, @Nullable Boolean PINGAN_HOME_PEOPLE_APPVISION, @Nullable Boolean OPEN_BACKGROUND_SENSOR, @Nullable String HOME_CHARACTER_BACKGROUND_IMAGE, @Nullable String HOME_GUIDE_ARROW_DIAGRAM_IMAGE, @Nullable String HOME_MEDAL_REMINDER_IMAGE, @Nullable String HOME_VITALITY_IMAGE, @Nullable Boolean PINGAN_HOME_AD_SHIELD_APPVISION, @Nullable Boolean PINGAN_INSURE_SHIELD, @Nullable Boolean PRIVILEGE_BUY_CONFIG_KEY, @Nullable Integer AD_TYPE_CONFIG_KEY, @Nullable Boolean BING_BIRD_SHIELD_CONFIG_VERSION, @Nullable Boolean LUFUND_SHIELD_CONFIG_VERSION, @Nullable Boolean LUFUND_SHIELD_CONFIG_ROOTUNID, @Nullable Boolean MO_XI_SHIELD, @Nullable Boolean DEBUG_USER_KEY) {
        return new EntryCloseBean(PING_AN_SHIELD_CONFIG_APPVERSION, SC_HOME_SHIELD_CONFIG_VERSION, BADGE_HOME_SHIELD_CONFIG_VERSION, BARRAGE_GLOBAL_SHIELD, BARRAGE_CUSTOM_SHIELD_VERSION, PINGAN_HOME_PEOPLE_SHIELD_DEVICE, PINGAN_HOME_PEOPLE_APPVISION, OPEN_BACKGROUND_SENSOR, HOME_CHARACTER_BACKGROUND_IMAGE, HOME_GUIDE_ARROW_DIAGRAM_IMAGE, HOME_MEDAL_REMINDER_IMAGE, HOME_VITALITY_IMAGE, PINGAN_HOME_AD_SHIELD_APPVISION, PINGAN_INSURE_SHIELD, PRIVILEGE_BUY_CONFIG_KEY, AD_TYPE_CONFIG_KEY, BING_BIRD_SHIELD_CONFIG_VERSION, LUFUND_SHIELD_CONFIG_VERSION, LUFUND_SHIELD_CONFIG_ROOTUNID, MO_XI_SHIELD, DEBUG_USER_KEY);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryCloseBean)) {
            return false;
        }
        EntryCloseBean entryCloseBean = (EntryCloseBean) other;
        return Intrinsics.areEqual(this.PING_AN_SHIELD_CONFIG_APPVERSION, entryCloseBean.PING_AN_SHIELD_CONFIG_APPVERSION) && Intrinsics.areEqual(this.SC_HOME_SHIELD_CONFIG_VERSION, entryCloseBean.SC_HOME_SHIELD_CONFIG_VERSION) && Intrinsics.areEqual(this.BADGE_HOME_SHIELD_CONFIG_VERSION, entryCloseBean.BADGE_HOME_SHIELD_CONFIG_VERSION) && Intrinsics.areEqual(this.BARRAGE_GLOBAL_SHIELD, entryCloseBean.BARRAGE_GLOBAL_SHIELD) && Intrinsics.areEqual(this.BARRAGE_CUSTOM_SHIELD_VERSION, entryCloseBean.BARRAGE_CUSTOM_SHIELD_VERSION) && Intrinsics.areEqual(this.PINGAN_HOME_PEOPLE_SHIELD_DEVICE, entryCloseBean.PINGAN_HOME_PEOPLE_SHIELD_DEVICE) && Intrinsics.areEqual(this.PINGAN_HOME_PEOPLE_APPVISION, entryCloseBean.PINGAN_HOME_PEOPLE_APPVISION) && Intrinsics.areEqual(this.OPEN_BACKGROUND_SENSOR, entryCloseBean.OPEN_BACKGROUND_SENSOR) && Intrinsics.areEqual(this.HOME_CHARACTER_BACKGROUND_IMAGE, entryCloseBean.HOME_CHARACTER_BACKGROUND_IMAGE) && Intrinsics.areEqual(this.HOME_GUIDE_ARROW_DIAGRAM_IMAGE, entryCloseBean.HOME_GUIDE_ARROW_DIAGRAM_IMAGE) && Intrinsics.areEqual(this.HOME_MEDAL_REMINDER_IMAGE, entryCloseBean.HOME_MEDAL_REMINDER_IMAGE) && Intrinsics.areEqual(this.HOME_VITALITY_IMAGE, entryCloseBean.HOME_VITALITY_IMAGE) && Intrinsics.areEqual(this.PINGAN_HOME_AD_SHIELD_APPVISION, entryCloseBean.PINGAN_HOME_AD_SHIELD_APPVISION) && Intrinsics.areEqual(this.PINGAN_INSURE_SHIELD, entryCloseBean.PINGAN_INSURE_SHIELD) && Intrinsics.areEqual(this.PRIVILEGE_BUY_CONFIG_KEY, entryCloseBean.PRIVILEGE_BUY_CONFIG_KEY) && Intrinsics.areEqual(this.AD_TYPE_CONFIG_KEY, entryCloseBean.AD_TYPE_CONFIG_KEY) && Intrinsics.areEqual(this.BING_BIRD_SHIELD_CONFIG_VERSION, entryCloseBean.BING_BIRD_SHIELD_CONFIG_VERSION) && Intrinsics.areEqual(this.LUFUND_SHIELD_CONFIG_VERSION, entryCloseBean.LUFUND_SHIELD_CONFIG_VERSION) && Intrinsics.areEqual(this.LUFUND_SHIELD_CONFIG_ROOTUNID, entryCloseBean.LUFUND_SHIELD_CONFIG_ROOTUNID) && Intrinsics.areEqual(this.MO_XI_SHIELD, entryCloseBean.MO_XI_SHIELD) && Intrinsics.areEqual(this.DEBUG_USER_KEY, entryCloseBean.DEBUG_USER_KEY);
    }

    @Nullable
    public final Integer getAD_TYPE_CONFIG_KEY() {
        return this.AD_TYPE_CONFIG_KEY;
    }

    @Nullable
    public final Boolean getBADGE_HOME_SHIELD_CONFIG_VERSION() {
        return this.BADGE_HOME_SHIELD_CONFIG_VERSION;
    }

    @Nullable
    public final Boolean getBARRAGE_CUSTOM_SHIELD_VERSION() {
        return this.BARRAGE_CUSTOM_SHIELD_VERSION;
    }

    @Nullable
    public final Boolean getBARRAGE_GLOBAL_SHIELD() {
        return this.BARRAGE_GLOBAL_SHIELD;
    }

    @Nullable
    public final Boolean getBING_BIRD_SHIELD_CONFIG_VERSION() {
        return this.BING_BIRD_SHIELD_CONFIG_VERSION;
    }

    @Nullable
    public final Boolean getDEBUG_USER_KEY() {
        return this.DEBUG_USER_KEY;
    }

    @Nullable
    public final String getHOME_CHARACTER_BACKGROUND_IMAGE() {
        return this.HOME_CHARACTER_BACKGROUND_IMAGE;
    }

    @Nullable
    public final String getHOME_GUIDE_ARROW_DIAGRAM_IMAGE() {
        return this.HOME_GUIDE_ARROW_DIAGRAM_IMAGE;
    }

    @Nullable
    public final String getHOME_MEDAL_REMINDER_IMAGE() {
        return this.HOME_MEDAL_REMINDER_IMAGE;
    }

    @Nullable
    public final String getHOME_VITALITY_IMAGE() {
        return this.HOME_VITALITY_IMAGE;
    }

    @Nullable
    public final Boolean getLUFUND_SHIELD_CONFIG_ROOTUNID() {
        return this.LUFUND_SHIELD_CONFIG_ROOTUNID;
    }

    @Nullable
    public final Boolean getLUFUND_SHIELD_CONFIG_VERSION() {
        return this.LUFUND_SHIELD_CONFIG_VERSION;
    }

    @Nullable
    public final Boolean getMO_XI_SHIELD() {
        return this.MO_XI_SHIELD;
    }

    @Nullable
    public final Boolean getOPEN_BACKGROUND_SENSOR() {
        return this.OPEN_BACKGROUND_SENSOR;
    }

    @Nullable
    public final Boolean getPINGAN_HOME_AD_SHIELD_APPVISION() {
        return this.PINGAN_HOME_AD_SHIELD_APPVISION;
    }

    @Nullable
    public final Boolean getPINGAN_HOME_PEOPLE_APPVISION() {
        return this.PINGAN_HOME_PEOPLE_APPVISION;
    }

    @Nullable
    public final Boolean getPINGAN_HOME_PEOPLE_SHIELD_DEVICE() {
        return this.PINGAN_HOME_PEOPLE_SHIELD_DEVICE;
    }

    @Nullable
    public final Boolean getPINGAN_INSURE_SHIELD() {
        return this.PINGAN_INSURE_SHIELD;
    }

    @Nullable
    public final Boolean getPING_AN_SHIELD_CONFIG_APPVERSION() {
        return this.PING_AN_SHIELD_CONFIG_APPVERSION;
    }

    @Nullable
    public final Boolean getPRIVILEGE_BUY_CONFIG_KEY() {
        return this.PRIVILEGE_BUY_CONFIG_KEY;
    }

    @Nullable
    public final Boolean getSC_HOME_SHIELD_CONFIG_VERSION() {
        return this.SC_HOME_SHIELD_CONFIG_VERSION;
    }

    public int hashCode() {
        Boolean bool = this.PING_AN_SHIELD_CONFIG_APPVERSION;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.SC_HOME_SHIELD_CONFIG_VERSION;
        int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.BADGE_HOME_SHIELD_CONFIG_VERSION;
        int hashCode3 = (hashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.BARRAGE_GLOBAL_SHIELD;
        int hashCode4 = (hashCode3 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.BARRAGE_CUSTOM_SHIELD_VERSION;
        int hashCode5 = (hashCode4 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.PINGAN_HOME_PEOPLE_SHIELD_DEVICE;
        int hashCode6 = (hashCode5 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.PINGAN_HOME_PEOPLE_APPVISION;
        int hashCode7 = (hashCode6 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.OPEN_BACKGROUND_SENSOR;
        int hashCode8 = (hashCode7 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        String str = this.HOME_CHARACTER_BACKGROUND_IMAGE;
        int hashCode9 = (hashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.HOME_GUIDE_ARROW_DIAGRAM_IMAGE;
        int hashCode10 = (hashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.HOME_MEDAL_REMINDER_IMAGE;
        int hashCode11 = (hashCode10 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.HOME_VITALITY_IMAGE;
        int hashCode12 = (hashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool9 = this.PINGAN_HOME_AD_SHIELD_APPVISION;
        int hashCode13 = (hashCode12 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        Boolean bool10 = this.PINGAN_INSURE_SHIELD;
        int hashCode14 = (hashCode13 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        Boolean bool11 = this.PRIVILEGE_BUY_CONFIG_KEY;
        int hashCode15 = (hashCode14 + (bool11 == null ? 0 : bool11.hashCode())) * 31;
        Integer num = this.AD_TYPE_CONFIG_KEY;
        int hashCode16 = (hashCode15 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool12 = this.BING_BIRD_SHIELD_CONFIG_VERSION;
        int hashCode17 = (hashCode16 + (bool12 == null ? 0 : bool12.hashCode())) * 31;
        Boolean bool13 = this.LUFUND_SHIELD_CONFIG_VERSION;
        int hashCode18 = (hashCode17 + (bool13 == null ? 0 : bool13.hashCode())) * 31;
        Boolean bool14 = this.LUFUND_SHIELD_CONFIG_ROOTUNID;
        int hashCode19 = (hashCode18 + (bool14 == null ? 0 : bool14.hashCode())) * 31;
        Boolean bool15 = this.MO_XI_SHIELD;
        int hashCode20 = (hashCode19 + (bool15 == null ? 0 : bool15.hashCode())) * 31;
        Boolean bool16 = this.DEBUG_USER_KEY;
        return hashCode20 + (bool16 != null ? bool16.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EntryCloseBean(PING_AN_SHIELD_CONFIG_APPVERSION=" + this.PING_AN_SHIELD_CONFIG_APPVERSION + ", SC_HOME_SHIELD_CONFIG_VERSION=" + this.SC_HOME_SHIELD_CONFIG_VERSION + ", BADGE_HOME_SHIELD_CONFIG_VERSION=" + this.BADGE_HOME_SHIELD_CONFIG_VERSION + ", BARRAGE_GLOBAL_SHIELD=" + this.BARRAGE_GLOBAL_SHIELD + ", BARRAGE_CUSTOM_SHIELD_VERSION=" + this.BARRAGE_CUSTOM_SHIELD_VERSION + ", PINGAN_HOME_PEOPLE_SHIELD_DEVICE=" + this.PINGAN_HOME_PEOPLE_SHIELD_DEVICE + ", PINGAN_HOME_PEOPLE_APPVISION=" + this.PINGAN_HOME_PEOPLE_APPVISION + ", OPEN_BACKGROUND_SENSOR=" + this.OPEN_BACKGROUND_SENSOR + ", HOME_CHARACTER_BACKGROUND_IMAGE=" + this.HOME_CHARACTER_BACKGROUND_IMAGE + ", HOME_GUIDE_ARROW_DIAGRAM_IMAGE=" + this.HOME_GUIDE_ARROW_DIAGRAM_IMAGE + ", HOME_MEDAL_REMINDER_IMAGE=" + this.HOME_MEDAL_REMINDER_IMAGE + ", HOME_VITALITY_IMAGE=" + this.HOME_VITALITY_IMAGE + ", PINGAN_HOME_AD_SHIELD_APPVISION=" + this.PINGAN_HOME_AD_SHIELD_APPVISION + ", PINGAN_INSURE_SHIELD=" + this.PINGAN_INSURE_SHIELD + ", PRIVILEGE_BUY_CONFIG_KEY=" + this.PRIVILEGE_BUY_CONFIG_KEY + ", AD_TYPE_CONFIG_KEY=" + this.AD_TYPE_CONFIG_KEY + ", BING_BIRD_SHIELD_CONFIG_VERSION=" + this.BING_BIRD_SHIELD_CONFIG_VERSION + ", LUFUND_SHIELD_CONFIG_VERSION=" + this.LUFUND_SHIELD_CONFIG_VERSION + ", LUFUND_SHIELD_CONFIG_ROOTUNID=" + this.LUFUND_SHIELD_CONFIG_ROOTUNID + ", MO_XI_SHIELD=" + this.MO_XI_SHIELD + ", DEBUG_USER_KEY=" + this.DEBUG_USER_KEY + ")";
    }

    public /* synthetic */ EntryCloseBean(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, String str, String str2, String str3, String str4, Boolean bool9, Boolean bool10, Boolean bool11, Integer num, Boolean bool12, Boolean bool13, Boolean bool14, Boolean bool15, Boolean bool16, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? Boolean.FALSE : bool, (i & 2) != 0 ? Boolean.FALSE : bool2, (i & 4) != 0 ? Boolean.FALSE : bool3, (i & 8) != 0 ? Boolean.FALSE : bool4, (i & 16) != 0 ? Boolean.FALSE : bool5, (i & 32) != 0 ? Boolean.FALSE : bool6, (i & 64) != 0 ? Boolean.FALSE : bool7, (i & 128) != 0 ? Boolean.FALSE : bool8, str, str2, str3, str4, (i & 4096) != 0 ? Boolean.FALSE : bool9, (i & 8192) != 0 ? Boolean.FALSE : bool10, (i & 16384) != 0 ? Boolean.FALSE : bool11, (32768 & i) != 0 ? 0 : num, (65536 & i) != 0 ? Boolean.FALSE : bool12, (131072 & i) != 0 ? Boolean.FALSE : bool13, (262144 & i) != 0 ? Boolean.FALSE : bool14, (524288 & i) != 0 ? Boolean.FALSE : bool15, (i & 1048576) != 0 ? Boolean.FALSE : bool16);
    }
}
