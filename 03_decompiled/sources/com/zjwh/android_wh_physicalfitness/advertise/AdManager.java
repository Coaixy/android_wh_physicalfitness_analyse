package com.zjwh.android_wh_physicalfitness.advertise;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.advertise.AdMatchStrategyResolver;
import com.zjwh.android_wh_physicalfitness.advertise.IAdCallback;
import com.zjwh.android_wh_physicalfitness.advertise.guandian.GuandianAdProvider;
import com.zjwh.android_wh_physicalfitness.advertise.tianmu.TianMuAdProvider;
import com.zjwh.android_wh_physicalfitness.advertise.xyz.XyzAdProvider;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.entity.ad.AdUserMatchDTO;
import com.zjwh.android_wh_physicalfitness.statistics.AdEventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.CacheDataUtils;
import com.zjwh.android_wh_physicalfitness.utils.UserManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u0015J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"J&\u0010#\u001a\u00020\u00152\f\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%2\u0006\u0010'\u001a\u00020\u00042\b\b\u0002\u0010(\u001a\u00020\u0004J\u0016\u0010)\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020+J\u0016\u0010,\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020+J.\u0010-\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010.\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\u0001JC\u00102\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00112\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0002\u00109JC\u0010:\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00112\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0002\u00109JC\u0010;\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00112\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0002\u00109J;\u0010<\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00042\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0002\u0010=J;\u0010>\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00042\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0002\u0010=JM\u0010?\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u001c2\b\u0010@\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00112\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0002\u0010AJC\u0010B\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00112\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0002\u00109JM\u0010C\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u001c2\b\u0010@\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00112\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0002\u0010AJC\u0010D\u001a\u00020\u001f2\u0006\u00103\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u00112\b\u00105\u001a\u0004\u0018\u0001062\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0002\u00109J\u0010\u0010E\u001a\u00020\u001f2\b\b\u0002\u0010F\u001a\u00020\u0015J\b\u0010G\u001a\u00020\u001fH\u0002J\u000e\u0010H\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001cR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006I"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/advertise/AdManager;", "Lcom/zjwh/android_wh_physicalfitness/advertise/IAdCallback;", "()V", "COLD_HOT_COLD", "", "COLD_HOT_HOT", "COLD_HOT_NONE", "SLOT_TYPE_FLOAT", "SLOT_TYPE_HOME_FEED", "SLOT_TYPE_HOME_INTERSTITIAL", "SLOT_TYPE_MINE_FEED", "SLOT_TYPE_RUN_END", "SLOT_TYPE_RUN_END_FEED", "SLOT_TYPE_SPLASH", "SLOT_TYPE_TIANMU", "SLOT_TYPE_XYZ", "adType", "", "advertiseControl", "Lcom/zjwh/android_wh_physicalfitness/advertise/AdvertiseControl;", "interactionIsShow", "", "getInteractionIsShow", "()Z", "setInteractionIsShow", "(Z)V", "checkCanLoad", "ad", "Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;", "isActivityLifecycle", "fixHomeCollision", "", "init", "context", "Landroid/content/Context;", "isSlotAllowed", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/ad/AdUserMatchDTO;", "slotType", "coldHotType", "loadInteraction", "activity", "Landroid/app/Activity;", "loadRunHistoryAd", "loadSplash", "startType", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", br.f.L, "onAdClicked", "position", "adId", "strategyId", "", "crowdId", "matchSourceType", "(Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "onAdDismiss", "onAdExposed", "onAdOff", "(Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "onAdTimeNot", "onRenderFailed", MediationConstant.KEY_ERROR_MSG, "(Lcom/zjwh/android_wh_physicalfitness/advertise/AdPosition;Ljava/lang/String;ILjava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "onRenderSucceeded", "onRequestFailed", "onRequestSucceeded", "requestAdConfig", "isUpdateTime", "updateFeedTime", "updateLoadTime", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAdManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdManager.kt\ncom/zjwh/android_wh_physicalfitness/advertise/AdManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,562:1\n2624#2,3:563\n*S KotlinDebug\n*F\n+ 1 AdManager.kt\ncom/zjwh/android_wh_physicalfitness/advertise/AdManager\n*L\n52#1:563,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class AdManager implements IAdCallback {
    private static final int COLD_HOT_COLD = 1;
    private static final int COLD_HOT_HOT = 2;
    private static final int COLD_HOT_NONE = 0;
    public static final int SLOT_TYPE_FLOAT = 7;
    public static final int SLOT_TYPE_HOME_FEED = 4;
    public static final int SLOT_TYPE_HOME_INTERSTITIAL = 2;
    public static final int SLOT_TYPE_MINE_FEED = 6;
    public static final int SLOT_TYPE_RUN_END = 3;
    public static final int SLOT_TYPE_RUN_END_FEED = 5;
    public static final int SLOT_TYPE_SPLASH = 1;
    public static final int SLOT_TYPE_TIANMU = 9;
    public static final int SLOT_TYPE_XYZ = 8;

    @NotNull
    public static final String adType = "adType";
    private static boolean interactionIsShow;

    @NotNull
    public static final AdManager INSTANCE = new AdManager();

    @NotNull
    private static final AdvertiseControl advertiseControl = new AdvertiseControl();

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AdPosition.values().length];
            try {
                iArr[AdPosition.INTERSTITIAL_HOME_INFORMATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AdPosition.INTERSTITIAL_HOME_HOST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AdPosition.INTERSTITIAL_HOME_REVERSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AdPosition.SPLASH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AdPosition.HOT_SPLASH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AdPosition.INTERSTITIAL_MINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private AdManager() {
    }

    public static /* synthetic */ boolean checkCanLoad$default(AdManager adManager, AdPosition adPosition, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return adManager.checkCanLoad(adPosition, z);
    }

    public static /* synthetic */ boolean isSlotAllowed$default(AdManager adManager, List list, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = -1;
        }
        return adManager.isSlotAllowed(list, i, i2);
    }

    public static /* synthetic */ void requestAdConfig$default(AdManager adManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        adManager.requestAdConfig(z);
    }

    private final void updateFeedTime() {
        advertiseControl.setMineTime(System.currentTimeMillis());
    }

    public final boolean checkCanLoad(@NotNull AdPosition ad, boolean isActivityLifecycle) {
        boolean canLoadInformationHome;
        Intrinsics.checkNotNullParameter(ad, "ad");
        List<AdUserMatchDTO> adMatchConfig = CacheDataUtils.getAdMatchConfig();
        AdMatchStrategyResolver adMatchStrategyResolver = AdMatchStrategyResolver.INSTANCE;
        Intrinsics.checkNotNull(adMatchConfig);
        AdPvTrackIds pvIds = adMatchStrategyResolver.pvIds(adMatchConfig, ad, AdMatchStrategyResolver.Mode.DOMINANT_HIT);
        long strategyId = pvIds.getStrategyId();
        long crowdId = pvIds.getCrowdId();
        int matchSourceType = pvIds.getMatchSourceType();
        switch (WhenMappings.$EnumSwitchMapping$0[ad.ordinal()]) {
            case 1:
                canLoadInformationHome = advertiseControl.canLoadInformationHome();
                if (!canLoadInformationHome && isActivityLifecycle) {
                    UMengHelper.uMengEvent(MyApplication.INSTANCE.getMInstance().getApplicationContext(), UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "App_hot_adTimeNot_home_information");
                    onAdTimeNot(ad, 0, Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType));
                    break;
                }
                break;
            case 2:
                canLoadInformationHome = advertiseControl.canLoadHostHome();
                if (!canLoadInformationHome && isActivityLifecycle) {
                    UMengHelper.uMengEvent(MyApplication.INSTANCE.getMInstance().getApplicationContext(), UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "App_hot_adTimeNot_home_hot");
                    onAdTimeNot(ad, 0, Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType));
                    break;
                }
                break;
            case 3:
                canLoadInformationHome = advertiseControl.canLoadReverseHome();
                if (!canLoadInformationHome && isActivityLifecycle) {
                    UMengHelper.uMengEvent(MyApplication.INSTANCE.getMInstance().getApplicationContext(), UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "App_hot_adTimeNot_home_reverse");
                    onAdTimeNot(ad, 0, Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType));
                    break;
                }
                break;
            case 4:
                canLoadInformationHome = advertiseControl.canLoadColdSplash();
                if (!canLoadInformationHome && isActivityLifecycle) {
                    UMengHelper.uMengEvent(MyApplication.INSTANCE.getMInstance().getApplicationContext(), UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "App_hot_adTimeNot_cold_splash");
                    onAdTimeNot(ad, 0, Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType));
                    break;
                }
                break;
            case 5:
                canLoadInformationHome = advertiseControl.canLoadHotSplash();
                if (!canLoadInformationHome && isActivityLifecycle) {
                    UMengHelper.uMengEvent(MyApplication.INSTANCE.getMInstance().getApplicationContext(), UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "App_hot_adTimeNot_hot_splash");
                    onAdTimeNot(ad, 0, Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType));
                    break;
                }
                break;
            case 6:
                return advertiseControl.canLoadMine();
            default:
                return true;
        }
        return canLoadInformationHome;
    }

    public final void fixHomeCollision(@NotNull AdPosition ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        if (ad == AdPosition.INTERSTITIAL_HOME_INFORMATION) {
            long currentTimeMillis = System.currentTimeMillis();
            AdvertiseControl advertiseControl2 = advertiseControl;
            advertiseControl2.setReverseHomeTime(currentTimeMillis);
            advertiseControl2.setHostHomeTimestamp(currentTimeMillis);
        }
    }

    public final boolean getInteractionIsShow() {
        return interactionIsShow;
    }

    public final void init(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        MyApplication.Companion companion = MyApplication.INSTANCE;
        if (companion.getMInstance().getSdkIsInit()) {
            return;
        }
        companion.getMInstance().setSdkIsInit(true);
        GuandianAdProvider.INSTANCE.init(context);
        XyzAdProvider.INSTANCE.init();
        TianMuAdProvider.INSTANCE.init(context);
    }

    public final boolean isSlotAllowed(@NotNull List<AdUserMatchDTO> list, int slotType, int coldHotType) {
        Intrinsics.checkNotNullParameter(list, "list");
        List<AdUserMatchDTO> filteredStrategies = AdMatchStrategyResolver.INSTANCE.filteredStrategies(list, slotType, coldHotType);
        if (filteredStrategies.isEmpty()) {
            return true;
        }
        List<AdUserMatchDTO> list2 = filteredStrategies;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return true;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            Long isShow = ((AdUserMatchDTO) it.next()).isShow();
            if ((isShow != null ? isShow.longValue() : 1L) == 0) {
                return false;
            }
        }
        return true;
    }

    public final void loadInteraction(@NotNull AdPosition ad, @NotNull Activity activity) {
        boolean isSlotAllowed;
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (UserManager.getInstance().getUserInfo() == null) {
            return;
        }
        List<AdUserMatchDTO> adMatchConfig = CacheDataUtils.getAdMatchConfig();
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        int i = iArr[ad.ordinal()];
        if (i == 1) {
            Intrinsics.checkNotNull(adMatchConfig);
            isSlotAllowed = isSlotAllowed(adMatchConfig, 2, 1);
        } else if (i == 2) {
            Intrinsics.checkNotNull(adMatchConfig);
            isSlotAllowed = isSlotAllowed(adMatchConfig, 2, 2);
        } else if (i != 3) {
            Intrinsics.checkNotNull(adMatchConfig);
            isSlotAllowed = isSlotAllowed$default(this, adMatchConfig, 3, 0, 4, null);
        } else {
            Intrinsics.checkNotNull(adMatchConfig);
            isSlotAllowed = isSlotAllowed(adMatchConfig, 2, 0);
        }
        if (!isSlotAllowed) {
            AdPvTrackIds pvIds = AdMatchStrategyResolver.INSTANCE.pvIds(adMatchConfig, ad, AdMatchStrategyResolver.Mode.BLOCKING_POLICY);
            onAdOff(ad, 0, Long.valueOf(pvIds.getStrategyId()), Long.valueOf(pvIds.getCrowdId()), Integer.valueOf(pvIds.getMatchSourceType()));
            return;
        }
        if (!interactionIsShow) {
            if (checkCanLoad$default(this, ad, false, 2, null)) {
                AdPvTrackIds pvIds2 = AdMatchStrategyResolver.INSTANCE.pvIds(adMatchConfig, ad, AdMatchStrategyResolver.Mode.DOMINANT_HIT);
                GuandianAdProvider.INSTANCE.loadInteraction(ad, activity, 0, Long.valueOf(pvIds2.getStrategyId()), Long.valueOf(pvIds2.getCrowdId()), Integer.valueOf(pvIds2.getMatchSourceType()), this);
                return;
            } else {
                AdPvTrackIds pvIds3 = AdMatchStrategyResolver.INSTANCE.pvIds(adMatchConfig, ad, AdMatchStrategyResolver.Mode.DOMINANT_HIT);
                onAdTimeNot(ad, 0, Long.valueOf(pvIds3.getStrategyId()), Long.valueOf(pvIds3.getCrowdId()), Integer.valueOf(pvIds3.getMatchSourceType()));
                return;
            }
        }
        int i2 = iArr[ad.ordinal()];
        UMengHelper.uMengEvent(activity, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "Ad_hot_interactionIsShow_" + (i2 != 1 ? i2 != 2 ? i2 != 3 ? "2098006" : "2098005" : "2098004" : "2098003"));
        AppExtendKt.log("插屏正在展示中" + ad);
    }

    public final void loadRunHistoryAd(@NotNull AdPosition ad, @NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(activity, "activity");
        List<AdUserMatchDTO> adMatchConfig = CacheDataUtils.getAdMatchConfig();
        Intrinsics.checkNotNull(adMatchConfig);
        if (!isSlotAllowed$default(this, adMatchConfig, 3, 0, 4, null)) {
            AdPvTrackIds pvIds = AdMatchStrategyResolver.INSTANCE.pvIds(adMatchConfig, ad, AdMatchStrategyResolver.Mode.BLOCKING_POLICY);
            onAdOff(ad, 0, Long.valueOf(pvIds.getStrategyId()), Long.valueOf(pvIds.getCrowdId()), Integer.valueOf(pvIds.getMatchSourceType()));
            return;
        }
        if (!interactionIsShow) {
            if (checkCanLoad$default(this, ad, false, 2, null)) {
                AdPvTrackIds pvIds2 = AdMatchStrategyResolver.INSTANCE.pvIds(adMatchConfig, ad, AdMatchStrategyResolver.Mode.DOMINANT_HIT);
                GuandianAdProvider.INSTANCE.loadRunHistoryAd(ad, activity, 0, Long.valueOf(pvIds2.getStrategyId()), Long.valueOf(pvIds2.getCrowdId()), Integer.valueOf(pvIds2.getMatchSourceType()), this);
                return;
            } else {
                AdPvTrackIds pvIds3 = AdMatchStrategyResolver.INSTANCE.pvIds(adMatchConfig, ad, AdMatchStrategyResolver.Mode.DOMINANT_HIT);
                onAdTimeNot(ad, 0, Long.valueOf(pvIds3.getStrategyId()), Long.valueOf(pvIds3.getCrowdId()), Integer.valueOf(pvIds3.getMatchSourceType()));
                return;
            }
        }
        int i = WhenMappings.$EnumSwitchMapping$0[ad.ordinal()];
        UMengHelper.uMengEvent(activity, UMengHelper.UMengEventId.APP_START, UMengHelper.UMengKey.HOT_START, "Ad_hot_interactionIsShow_" + (i != 1 ? i != 2 ? i != 3 ? "2098006" : "2098005" : "2098004" : "2098003"));
        AppExtendKt.log("插屏正在展示中");
    }

    public final void loadSplash(@NotNull Context context, int startType, @NotNull AdPosition ad, @NotNull ViewGroup container, @NotNull IAdCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ad, "ad");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (UserManager.getInstance().getUserInfo() == null) {
            return;
        }
        List<AdUserMatchDTO> adMatchConfig = CacheDataUtils.getAdMatchConfig();
        int i = ad == AdPosition.HOT_SPLASH ? 2 : 1;
        Intrinsics.checkNotNull(adMatchConfig);
        if (!isSlotAllowed(adMatchConfig, 1, i)) {
            AdPvTrackIds pvIds = AdMatchStrategyResolver.INSTANCE.pvIds(adMatchConfig, ad, AdMatchStrategyResolver.Mode.BLOCKING_POLICY);
            callback.onAdOff(ad, 0, Long.valueOf(pvIds.getStrategyId()), Long.valueOf(pvIds.getCrowdId()), Integer.valueOf(pvIds.getMatchSourceType()));
            return;
        }
        if (!checkCanLoad$default(this, ad, false, 2, null)) {
            AdPvTrackIds pvIds2 = AdMatchStrategyResolver.INSTANCE.pvIds(adMatchConfig, ad, AdMatchStrategyResolver.Mode.DOMINANT_HIT);
            callback.onAdTimeNot(ad, 0, Long.valueOf(pvIds2.getStrategyId()), Long.valueOf(pvIds2.getCrowdId()), Integer.valueOf(pvIds2.getMatchSourceType()));
            return;
        }
        AdPvTrackIds pvIds3 = AdMatchStrategyResolver.INSTANCE.pvIds(adMatchConfig, ad, AdMatchStrategyResolver.Mode.DOMINANT_HIT);
        long strategyId = pvIds3.getStrategyId();
        long crowdId = pvIds3.getCrowdId();
        int matchSourceType = pvIds3.getMatchSourceType();
        AdEventTrackingManager adEventTrackingManager = AdEventTrackingManager.INSTANCE;
        adEventTrackingManager.statistics(adEventTrackingManager.setSplashStatistics(1, false, startType, 0, Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType)), EventTrackingManager.ExposureModel.NONE);
        GuandianAdProvider.INSTANCE.loadSplash(context, startType, container, ad, 0, Long.valueOf(strategyId), Long.valueOf(crowdId), Integer.valueOf(matchSourceType), callback);
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdDisplayCallback
    public void onAdClicked(@NotNull AdPosition position, int adType2, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(adId, "adId");
        IAdCallback.DefaultImpls.onAdClicked(this, position, adType2, adId, strategyId, crowdId, matchSourceType);
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdDisplayCallback
    public void onAdDismiss(@NotNull AdPosition position, int adType2, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(adId, "adId");
        IAdCallback.DefaultImpls.onAdDismiss(this, position, adType2, adId, strategyId, crowdId, matchSourceType);
        fixHomeCollision(position);
        updateLoadTime(position);
        interactionIsShow = false;
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdDisplayCallback
    public void onAdExposed(@NotNull AdPosition position, int adType2, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(adId, "adId");
        IAdCallback.DefaultImpls.onAdExposed(this, position, adType2, adId, strategyId, crowdId, matchSourceType);
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdDisplayCallback
    public void onAdOff(@NotNull AdPosition position, int adType2, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        Intrinsics.checkNotNullParameter(position, "position");
        IAdCallback.DefaultImpls.onAdOff(this, position, adType2, strategyId, crowdId, matchSourceType);
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdDisplayCallback
    public void onAdTimeNot(@NotNull AdPosition position, int adType2, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        Intrinsics.checkNotNullParameter(position, "position");
        IAdCallback.DefaultImpls.onAdTimeNot(this, position, adType2, strategyId, crowdId, matchSourceType);
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdRenderCallback
    public void onRenderFailed(@NotNull AdPosition position, @Nullable String errorMsg, int adType2, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(adId, "adId");
        IAdCallback.DefaultImpls.onRenderFailed(this, position, errorMsg, adType2, adId, strategyId, crowdId, matchSourceType);
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdRenderCallback
    public void onRenderSucceeded(@NotNull AdPosition position, int adType2, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(adId, "adId");
        updateLoadTime(position);
        IAdCallback.DefaultImpls.onRenderSucceeded(this, position, adType2, adId, strategyId, crowdId, matchSourceType);
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdRequestCallback
    public void onRequestFailed(@NotNull AdPosition position, @Nullable String errorMsg, int adType2, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(adId, "adId");
        if (position != AdPosition.HOT_SPLASH && position != AdPosition.SPLASH) {
            interactionIsShow = false;
        }
        updateLoadTime(position);
        IAdCallback.DefaultImpls.onRequestFailed(this, position, errorMsg, adType2, adId, strategyId, crowdId, matchSourceType);
    }

    @Override // com.zjwh.android_wh_physicalfitness.advertise.IAdCallback, com.zjwh.android_wh_physicalfitness.advertise.IAdRequestCallback
    public void onRequestSucceeded(@NotNull AdPosition position, int adType2, @NotNull String adId, @Nullable Long strategyId, @Nullable Long crowdId, @Nullable Integer matchSourceType) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(adId, "adId");
        IAdCallback.DefaultImpls.onRequestSucceeded(this, position, adType2, adId, strategyId, crowdId, matchSourceType);
    }

    public final void requestAdConfig(boolean isUpdateTime) {
        advertiseControl.requestAdConfig(isUpdateTime);
    }

    public final void setInteractionIsShow(boolean z) {
        interactionIsShow = z;
    }

    public final void updateLoadTime(@NotNull AdPosition ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        long currentTimeMillis = System.currentTimeMillis();
        int i = WhenMappings.$EnumSwitchMapping$0[ad.ordinal()];
        if (i == 1) {
            advertiseControl.setInformationHomeTime(currentTimeMillis);
            return;
        }
        if (i == 2) {
            advertiseControl.setHostHomeTimestamp(currentTimeMillis);
            return;
        }
        if (i == 3) {
            advertiseControl.setReverseHomeTime(currentTimeMillis);
        } else if (i == 4) {
            advertiseControl.setColdSplashTime(currentTimeMillis);
        } else {
            if (i != 5) {
                return;
            }
            advertiseControl.setHotSplashTime(currentTimeMillis);
        }
    }
}
