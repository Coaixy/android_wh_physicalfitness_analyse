package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.app.Activity;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityCheckMyPhoneNumBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0014J\b\u0010\u0007\u001a\u00020\u0005H\u0014¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/CheckMyPhoneNumActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityCheckMyPhoneNumBinding;", "()V", "checkInfo", "", a.c, "initView", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckMyPhoneNumActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckMyPhoneNumActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/CheckMyPhoneNumActivity\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,76:1\n107#2:77\n79#2,22:78\n*S KotlinDebug\n*F\n+ 1 CheckMyPhoneNumActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/CheckMyPhoneNumActivity\n*L\n36#1:77\n36#1:78,22\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CheckMyPhoneNumActivity extends BaseActivity<ActivityCheckMyPhoneNumBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/CheckMyPhoneNumActivity$Companion;", "", "()V", "start", "", "activity", "Landroid/app/Activity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final native void start(@NotNull Activity activity);

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void checkInfo();

    @JvmStatic
    public static final native void start(@NotNull Activity activity);

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initView();
}
