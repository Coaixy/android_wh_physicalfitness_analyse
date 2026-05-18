package com.life.humanaction.staisport.utils;

import android.app.Activity;
import android.content.ContentResolver;
import android.net.Uri;
import android.provider.Settings;
import android.view.WindowManager;
import com.life.humanaction.staisport.R;
import com.life.humanaction.staisport.sdk.AiSportEnum;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0005J\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0005J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\nJ\u0016\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\nJ\u000e\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\fR\u001e\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0004j\b\u0012\u0004\u0012\u00020\u0005`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/life/humanaction/staisport/utils/AiSportUtils;", "", "()V", "landSports", "Ljava/util/ArrayList;", "Lcom/life/humanaction/staisport/sdk/AiSportEnum;", "Lkotlin/collections/ArrayList;", "onlyTimerSports", "supportBackCamera", "getScreenBrightness", "", "activity", "Landroid/app/Activity;", "getSportFrame", "sportEnum", "isAutoBrightness", "", "aContentResolver", "Landroid/content/ContentResolver;", "isLandScapeSport", "aiSport", "isOnlyTimerSport", "isSupportBackCamera", "saveBrightness", "", "resolver", "brightness", "setBrightness", "startAutoBrightness", "stopAutoBrightness", "STAIsport_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class AiSportUtils {

    @NotNull
    public static final AiSportUtils INSTANCE = new AiSportUtils();

    @NotNull
    private static final ArrayList<AiSportEnum> landSports;

    @NotNull
    private static final ArrayList<AiSportEnum> onlyTimerSports;

    @NotNull
    private static final ArrayList<AiSportEnum> supportBackCamera;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AiSportEnum.values().length];
            try {
                iArr[AiSportEnum.JumpJack.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AiSportEnum.SitUp.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AiSportEnum.DeepSquat.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AiSportEnum.JumpRope.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AiSportEnum.PushUp.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AiSportEnum.GluteBridge.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AiSportEnum.SitCycling.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AiSportEnum.OneLegJump.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AiSportEnum.HalfSquatJump.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AiSportEnum.DeepSquatJump.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AiSportEnum.UpwardLeg.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[AiSportEnum.TwoLegsJump.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[AiSportEnum.AbdominalJump.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[AiSportEnum.ArmsRound.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[AiSportEnum.ASLR.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[AiSportEnum.SitAndReach.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[AiSportEnum.Crunch.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[AiSportEnum.Burpee.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[AiSportEnum.Plank.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[AiSportEnum.PulseUp.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        ArrayList<AiSportEnum> arrayList = new ArrayList<>();
        arrayList.add(AiSportEnum.SitUp);
        arrayList.add(AiSportEnum.PushUp);
        arrayList.add(AiSportEnum.GluteBridge);
        arrayList.add(AiSportEnum.SitCycling);
        arrayList.add(AiSportEnum.ASLR);
        arrayList.add(AiSportEnum.Crunch);
        AiSportEnum aiSportEnum = AiSportEnum.Plank;
        arrayList.add(aiSportEnum);
        arrayList.add(AiSportEnum.PulseUp);
        landSports = arrayList;
        ArrayList<AiSportEnum> arrayList2 = new ArrayList<>();
        arrayList2.add(AiSportEnum.SitAndReach);
        arrayList2.add(aiSportEnum);
        onlyTimerSports = arrayList2;
        ArrayList<AiSportEnum> arrayList3 = new ArrayList<>();
        arrayList3.add(AiSportEnum.JumpJack);
        arrayList3.add(AiSportEnum.JumpRope);
        supportBackCamera = arrayList3;
    }

    private AiSportUtils() {
    }

    public final int getScreenBrightness(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ContentResolver contentResolver = activity.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "activity.contentResolver");
        try {
            return Settings.System.getInt(contentResolver, "screen_brightness");
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public final int getSportFrame(@NotNull AiSportEnum sportEnum) {
        Intrinsics.checkNotNullParameter(sportEnum, "sportEnum");
        switch (WhenMappings.$EnumSwitchMapping$0[sportEnum.ordinal()]) {
            case 1:
                return R.mipmap.tt_ai_ic_sport_frame1;
            case 2:
                return R.mipmap.tt_ai_ic_sport_frame2;
            case 3:
                return R.mipmap.tt_ai_ic_sport_frame3;
            case 4:
                return R.mipmap.tt_ai_ic_sport_frame4;
            case 5:
                return R.mipmap.tt_ai_ic_sport_frame5;
            case 6:
            case 7:
                return R.mipmap.tt_ai_ic_sport_frame6;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
                return R.mipmap.tt_ai_ic_sport_frame8;
            case 14:
                return R.mipmap.tt_ai_ic_sport_frame1;
            case 15:
                return R.mipmap.tt_ai_ic_sport_frame15;
            case 16:
                return R.mipmap.tt_ai_ic_sport_frame16;
            case 17:
                return R.mipmap.tt_ai_ic_sport_frame17;
            case 18:
                return R.mipmap.tt_ai_ic_sport_frame18;
            case 19:
                return R.mipmap.tt_ai_ic_sport_frame19;
            case 20:
                return R.mipmap.tt_ai_ic_sport_frame20;
            default:
                return -1;
        }
    }

    public final boolean isAutoBrightness(@Nullable ContentResolver aContentResolver) {
        try {
            return Settings.System.getInt(aContentResolver, "screen_brightness_mode") == 1;
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            return false;
        }
    }

    public final boolean isLandScapeSport(@NotNull AiSportEnum aiSport) {
        Intrinsics.checkNotNullParameter(aiSport, "aiSport");
        return landSports.contains(aiSport);
    }

    public final boolean isOnlyTimerSport(@NotNull AiSportEnum aiSport) {
        Intrinsics.checkNotNullParameter(aiSport, "aiSport");
        return onlyTimerSports.contains(aiSport);
    }

    public final boolean isSupportBackCamera(@NotNull AiSportEnum aiSport) {
        Intrinsics.checkNotNullParameter(aiSport, "aiSport");
        return supportBackCamera.contains(aiSport);
    }

    public final void saveBrightness(@NotNull ContentResolver resolver, int brightness) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Uri uriFor = Settings.System.getUriFor("screen_brightness");
        Intrinsics.checkNotNullExpressionValue(uriFor, "getUriFor(\"screen_brightness\")");
        Settings.System.putInt(resolver, "screen_brightness", brightness);
        resolver.notifyChange(uriFor, null);
    }

    public final void setBrightness(@NotNull Activity activity, int brightness) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        Intrinsics.checkNotNullExpressionValue(attributes, "activity.window.attributes");
        attributes.screenBrightness = brightness * 0.003921569f;
        AiSDKExtKt.log("set  lp.screenBrightness == " + attributes.screenBrightness);
        activity.getWindow().setAttributes(attributes);
    }

    public final void startAutoBrightness(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Settings.System.putInt(activity.getContentResolver(), "screen_brightness_mode", 1);
    }

    public final void stopAutoBrightness(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Settings.System.putInt(activity.getContentResolver(), "screen_brightness_mode", 0);
    }
}
