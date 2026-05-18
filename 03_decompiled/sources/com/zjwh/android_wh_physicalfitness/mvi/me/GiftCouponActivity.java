package com.zjwh.android_wh_physicalfitness.mvi.me;

import android.content.Context;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.umeng.socialize.tracker.a;
import com.zjwh.android_wh_physicalfitness.adapter.GiftCouponAdapter;
import com.zjwh.android_wh_physicalfitness.adapter.UserInfoTagAdapter;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.databinding.ActivityGiftCouponBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\tH\u0002J\b\u0010\u000f\u001a\u00020\fH\u0014J\b\u0010\u0010\u001a\u00020\fH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/GiftCouponActivity;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "Lcom/zjwh/android_wh_physicalfitness/databinding/ActivityGiftCouponBinding;", "()V", "adapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/GiftCouponAdapter;", "mAdapter", "Lcom/zjwh/android_wh_physicalfitness/adapter/UserInfoTagAdapter;", "mUid", "", "selectedId", "getData", "", "getShowData", "position", a.c, "initView", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GiftCouponActivity extends BaseActivity<ActivityGiftCouponBinding> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private int mUid = -1;
    private int selectedId = -1;

    @NotNull
    private final GiftCouponAdapter adapter = new GiftCouponAdapter();

    @NotNull
    private UserInfoTagAdapter mAdapter = new UserInfoTagAdapter();

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/me/GiftCouponActivity$Companion;", "", "()V", "start", "", "context", "Landroid/content/Context;", "uid", "", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nGiftCouponActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GiftCouponActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/GiftCouponActivity$Companion\n+ 2 AppExtend.kt\ncom/zjwh/android_wh_physicalfitness/utils/AppExtendKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,144:1\n325#2,4:145\n329#2,11:150\n340#2,2:162\n13309#3:149\n13310#3:161\n*S KotlinDebug\n*F\n+ 1 GiftCouponActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/me/GiftCouponActivity$Companion\n*L\n37#1:145,4\n37#1:150,11\n37#1:162,2\n37#1:149\n37#1:161\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final native void start(@NotNull Context context, int uid);

        private Companion() {
        }
    }

    private final native void getShowData(int position);

    /* JADX INFO: Access modifiers changed from: private */
    public static final native void initData$lambda$0(GiftCouponActivity giftCouponActivity, BaseQuickAdapter baseQuickAdapter, View view, int i);

    public final native void getData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public native void initData();

    @Override // com.zjwh.android_wh_physicalfitness.common.BaseActivity
    public void initView() {
    }
}
