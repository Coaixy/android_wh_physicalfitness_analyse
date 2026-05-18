package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.byazt.pw.BaseConstants;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.igexin.assist.util.AssistUtils;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.entity.AutoFixBean;
import com.zjwh.android_wh_physicalfitness.mvi.me.SportSettingContract;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/SportSettingPImpl;", "Lcom/zjwh/android_wh_physicalfitness/mvi/me/SportSettingContract$IPresenter;", "()V", "getApplicationName", "", "jumpBackground", "", "context", "Landroid/content/Context;", "jumpSetting", "mBean", "Lcom/zjwh/android_wh_physicalfitness/entity/AutoFixBean;", "jumpSleeping", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class SportSettingPImpl implements SportSettingContract.IPresenter {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AutoFixBean.Type.values().length];
            try {
                iArr[AutoFixBean.Type.VIVO_BACKSTAGE_POWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AutoFixBean.Type.XIAOMI_AUTO_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AutoFixBean.Type.XIAOMI_BATTERY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AutoFixBean.Type.OPPO_AUTO_START.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AutoFixBean.Type.OPPO_BACKGROUND_FREEZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AutoFixBean.Type.MEIZU_AUTO_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AutoFixBean.Type.HUAWEI_AUTO_START.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AutoFixBean.Type.HUAWEI_LOCK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AutoFixBean.Type.GPS_SWITCH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final String getApplicationName() {
        try {
            MyApplication.Companion companion = MyApplication.INSTANCE;
            PackageManager packageManager = companion.getMInstance().getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(companion.getMInstance().getPackageName(), 0);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            return packageManager.getApplicationLabel(applicationInfo).toString();
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return MyApplication.INSTANCE.getMInstance().getPackageName();
        }
    }

    private final void jumpSetting(Context context, AutoFixBean mBean) {
        Intent intent = new Intent();
        if (mBean == null) {
            context.startActivity(new Intent("android.settings.SETTINGS"));
            return;
        }
        AutoFixBean.Type type = mBean.getType();
        switch (type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) {
            case 1:
                intent.setComponent(new ComponentName("com.vivo.abe", "com.vivo.applicationbehaviorengine.ui.ExcessivePowerManagerActivity"));
                break;
            case 2:
                intent.setAction("miui.intent.action.OP_AUTO_START");
                intent.addCategory("android.intent.category.DEFAULT");
                break;
            case 3:
                intent.setComponent(new ComponentName("com.miui.powerkeeper", "com.miui.powerkeeper.ui.HiddenAppsContainerManagementActivity"));
                intent.putExtra("package_name", MyApplication.INSTANCE.getMInstance().getPackageName());
                intent.putExtra("package_label", getApplicationName());
                break;
            case 4:
                intent.setComponent(new ComponentName("com.coloros.safecenter", "com.coloros.safecenter.permission.startup.StartupAppListActivity"));
                break;
            case 5:
                intent.setComponent(new ComponentName("com.coloros.oppoguardelf", "com.coloros.powermanager.fuelgaue.PowerConsumptionActivity"));
                break;
            case 6:
                intent.setAction("com.meizu.safe.security.SHOW_APPSEC");
                intent.addCategory("android.intent.category.DEFAULT");
                intent.putExtra(CommonConstant.ReqAccessTokenParam.PACKAGE_NAME, MyApplication.INSTANCE.getMInstance().getPackageName());
                break;
            case 7:
                intent.setAction("huawei.intent.action.HSM_BOOTAPP_MANAGER");
                break;
            case 8:
                intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.systemmanager.optimize.process.ProtectActivity"));
                break;
            case 9:
                intent.setAction("android.settings.LOCATION_SOURCE_SETTINGS");
                break;
        }
        try {
            if (context.getPackageManager().resolveActivity(intent, 65536) != null) {
                context.startActivity(intent);
                return;
            }
            if (mBean.getType() == AutoFixBean.Type.OPPO_AUTO_START) {
                intent.setComponent(new ComponentName("com.color.safecenter", "com.color.safecenter.permission.startup.StartupAppListActivity"));
                if (context.getPackageManager().resolveActivity(intent, 65536) == null) {
                    intent = new Intent("android.settings.SETTINGS");
                }
            } else if (mBean.getType() == AutoFixBean.Type.OPPO_BACKGROUND_FREEZE) {
                intent.setComponent(ComponentName.unflattenFromString("com.color.safecenter/com.color.purebackground.PureBackgroundSettingActivity"));
                if (context.getPackageManager().resolveActivity(intent, 65536) == null) {
                    intent = new Intent("android.settings.SETTINGS");
                }
            } else {
                intent = new Intent("android.settings.SETTINGS");
            }
            context.startActivity(intent);
        } catch (Exception unused) {
            context.startActivity(new Intent("android.settings.SETTINGS"));
        }
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.SportSettingContract.IPresenter
    public void jumpBackground(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = Build.MANUFACTURER;
        Intrinsics.checkNotNull(str);
        AutoFixBean autoFixBean = null;
        if (StringsKt.startsWith$default(str, AssistUtils.BRAND_VIVO, false, 2, (Object) null)) {
            autoFixBean = new AutoFixBean("自启动管理", "设置自启动，允许后台继续运行", "前往查看", AutoFixBean.State.Jump, AutoFixBean.Type.VIVO_AUTO_START);
        } else if (StringsKt.startsWith$default(str, "Xiaomi", false, 2, (Object) null)) {
            autoFixBean = new AutoFixBean("自启动管理", "设置自启动，允许后台继续运行", "前往查看", AutoFixBean.State.Jump, AutoFixBean.Type.XIAOMI_AUTO_START);
        } else if (StringsKt.startsWith$default(str, BaseConstants.ROM_OPPO_UPPER_CONSTANT, false, 2, (Object) null)) {
            autoFixBean = new AutoFixBean("自启动管理", "设置自启动，允许后台继续运行", "前往查看", AutoFixBean.State.Jump, AutoFixBean.Type.OPPO_AUTO_START);
        } else if (StringsKt.startsWith$default(str, "HUAWEI", false, 2, (Object) null)) {
            autoFixBean = new AutoFixBean("自启动管理", "设置自启动，允许后台继续运行", "前往查看", AutoFixBean.State.Jump, AutoFixBean.Type.HUAWEI_AUTO_START);
        }
        jumpSetting(context, autoFixBean);
    }

    @Override // com.zjwh.android_wh_physicalfitness.mvi.me.SportSettingContract.IPresenter
    public void jumpSleeping(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = Build.MANUFACTURER;
        Intrinsics.checkNotNull(str);
        AutoFixBean autoFixBean = null;
        if (StringsKt.startsWith$default(str, AssistUtils.BRAND_VIVO, false, 2, (Object) null)) {
            autoFixBean = new AutoFixBean("后台高耗电管理", "允许后台继续运行，进行正常运动", "前往查看", AutoFixBean.State.Jump, AutoFixBean.Type.VIVO_BACKSTAGE_POWER);
        } else if (StringsKt.startsWith$default(str, "Xiaomi", false, 2, (Object) null)) {
            autoFixBean = new AutoFixBean("神隐模式管理", "神隐模式下，无法在后台使用GPS及网络", "前往查看", AutoFixBean.State.Jump, AutoFixBean.Type.XIAOMI_BATTERY);
        } else if (StringsKt.startsWith$default(str, BaseConstants.ROM_OPPO_UPPER_CONSTANT, false, 2, (Object) null)) {
            autoFixBean = new AutoFixBean("后台冻结", "允许后台继续运行，进行正常运动", "前往查看", AutoFixBean.State.Jump, AutoFixBean.Type.OPPO_BACKGROUND_FREEZE);
        } else if (StringsKt.startsWith$default(str, "Meizu", false, 2, (Object) null)) {
            autoFixBean = new AutoFixBean("后台管理", "保持后台运行，进行正常运动", "前往查看", AutoFixBean.State.Jump, AutoFixBean.Type.MEIZU_AUTO_START);
        } else if (StringsKt.startsWith$default(str, "HUAWEI", false, 2, (Object) null)) {
            autoFixBean = new AutoFixBean("锁屏管理", "保持后台运行，进行正常运动", "前往查看", AutoFixBean.State.Jump, AutoFixBean.Type.HUAWEI_LOCK);
        }
        jumpSetting(context, autoFixBean);
    }
}
