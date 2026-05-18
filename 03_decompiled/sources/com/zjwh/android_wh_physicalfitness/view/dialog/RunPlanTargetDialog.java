package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.hihonor.adsdk.base.g.j.e.a;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.manager.PickerLayoutManager;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/RunPlanTargetDialog;", "", "()V", "Builder", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RunPlanTargetDialog {

    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010#\n\u0002\b\u001a\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001XB\u009f\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012<\u0010\u000f\u001a8\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\n0\t¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u0010¢\u0006\u0002\u0010\u0016J(\u0010L\u001a\u0012\u0012\u0004\u0012\u00020\u00070+j\b\u0012\u0004\u0012\u00020\u0007`,2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0002J\b\u0010M\u001a\u00020\u0015H\u0002J\u001a\u0010N\u001a\u00020\u00152\u0006\u0010O\u001a\u00020\n2\b\u0010P\u001a\u0004\u0018\u00010\u0018H\u0002J\b\u0010Q\u001a\u00020\u0015H\u0002J\b\u0010R\u001a\u00020\u0015H\u0002J\u001a\u0010S\u001a\u00020\u00152\u0006\u0010O\u001a\u00020\n2\b\u0010P\u001a\u0004\u0018\u00010\u0018H\u0002J\"\u0010T\u001a\u00020\u00152\u0006\u0010O\u001a\u00020\n2\b\u0010P\u001a\u0004\u0018\u00010\u00182\u0006\u0010U\u001a\u00020\u0005H\u0002J\b\u0010V\u001a\u00020\u0015H\u0002J\b\u0010W\u001a\u00020\u0015H\u0002R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\u001f\u0010 R\u001d\u0010\"\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b#\u0010\u001aR\u001d\u0010%\u001a\u0004\u0018\u00010\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b&\u0010 R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010*\u001a\u0012\u0012\u0004\u0012\u00020\u00070+j\b\u0012\u0004\u0012\u00020\u0007`,X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010/\u001a\u0004\u0018\u0001008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\u001c\u001a\u0004\b1\u00102R\u001d\u00104\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u001c\u001a\u0004\b5\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u00107\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u001c\u001a\u0004\b8\u0010\u001aRD\u0010\u000f\u001a8\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\n0\t¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010:\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\u001c\u001a\u0004\b;\u0010\u001aR\u000e\u0010=\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010>\u001a\b\u0012\u0004\u0012\u00020\n0?X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010@\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010\u001c\u001a\u0004\bA\u0010\u001aR\u001d\u0010C\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\u001c\u001a\u0004\bD\u0010\u001aR\u001d\u0010F\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\u001c\u001a\u0004\bG\u0010\u001aR\u001d\u0010I\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010\u001c\u001a\u0004\bJ\u0010\u001a¨\u0006Y"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/RunPlanTargetDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "context", "Landroid/content/Context;", "isDetailMode", "", "defaultDistance", "", "defaultWeekdays", "", "", "availableWeekdays", "minDistance", "maxDistance", "minWeekdays", "onConfirm", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "distance", "weekdays", "", "(Landroid/content/Context;ZLjava/lang/String;Ljava/util/List;Ljava/util/List;IIILkotlin/jvm/functions/Function2;)V", "availableWeekdaysTip", "Landroid/widget/TextView;", "getAvailableWeekdaysTip", "()Landroid/widget/TextView;", "availableWeekdaysTip$delegate", "Lkotlin/Lazy;", "closeView", "Landroid/view/View;", "getCloseView", "()Landroid/view/View;", "closeView$delegate", "confirmView", "getConfirmView", "confirmView$delegate", "dailyDistanceLayout", "getDailyDistanceLayout", "dailyDistanceLayout$delegate", "distanceAdapter", "Lcom/zjwh/android_wh_physicalfitness/view/dialog/RunPlanTargetDialog$Builder$DistanceAdapter;", "distanceData", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "distanceManager", "Lcom/zjwh/android_wh_physicalfitness/manager/PickerLayoutManager;", "distanceView", "Landroidx/recyclerview/widget/RecyclerView;", "getDistanceView", "()Landroidx/recyclerview/widget/RecyclerView;", "distanceView$delegate", "fridayBtn", "getFridayBtn", "fridayBtn$delegate", "mondayBtn", "getMondayBtn", "mondayBtn$delegate", "saturdayBtn", "getSaturdayBtn", "saturdayBtn$delegate", "selectedDistance", "selectedWeekdays", "", "sundayBtn", "getSundayBtn", "sundayBtn$delegate", "thursdayBtn", "getThursdayBtn", "thursdayBtn$delegate", "tuesdayBtn", "getTuesdayBtn", "tuesdayBtn$delegate", "wednesdayBtn", "getWednesdayBtn", "wednesdayBtn$delegate", "generateDistanceOptions", "setupClickListeners", "toggleWeekday", "weekday", a.hnadsk, "updateAvailableWeekdaysTip", "updateConfirmButtonState", "updateWeekdayButton", "updateWeekdayButtonWithAvailability", "isAvailable", "updateWeekdayButtons", "updateWeekdayButtonsWithAvailableDays", "DistanceAdapter", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nRunPlanTargetDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RunPlanTargetDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/RunPlanTargetDialog$Builder\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,303:1\n766#2:304\n857#2,2:305\n1549#2:307\n1620#2,3:308\n*S KotlinDebug\n*F\n+ 1 RunPlanTargetDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/RunPlanTargetDialog$Builder\n*L\n238#1:304\n238#1:305,2\n242#1:307\n242#1:308,3\n*E\n"})
    public static final class Builder extends BaseDialog.Builder<Builder> {

        @NotNull
        private final List<Integer> availableWeekdays;

        /* renamed from: availableWeekdaysTip$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy availableWeekdaysTip;

        /* renamed from: closeView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy closeView;

        /* renamed from: confirmView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy confirmView;

        /* renamed from: dailyDistanceLayout$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy dailyDistanceLayout;

        @NotNull
        private final String defaultDistance;

        @NotNull
        private final List<Integer> defaultWeekdays;

        @NotNull
        private final DistanceAdapter distanceAdapter;

        @NotNull
        private final ArrayList<String> distanceData;

        @NotNull
        private final PickerLayoutManager distanceManager;

        /* renamed from: distanceView$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy distanceView;

        /* renamed from: fridayBtn$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy fridayBtn;
        private final boolean isDetailMode;
        private final int maxDistance;
        private final int minDistance;
        private final int minWeekdays;

        /* renamed from: mondayBtn$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy mondayBtn;

        @NotNull
        private final Function2<String, List<Integer>, Unit> onConfirm;

        /* renamed from: saturdayBtn$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy saturdayBtn;

        @NotNull
        private String selectedDistance;

        @NotNull
        private final Set<Integer> selectedWeekdays;

        /* renamed from: sundayBtn$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy sundayBtn;

        /* renamed from: thursdayBtn$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy thursdayBtn;

        /* renamed from: tuesdayBtn$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy tuesdayBtn;

        /* renamed from: wednesdayBtn$delegate, reason: from kotlin metadata */
        @NotNull
        private final Lazy wednesdayBtn;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0014¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/RunPlanTargetDialog$Builder$DistanceAdapter;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "()V", "convert", "", "holder", "item", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class DistanceAdapter extends BaseQuickAdapter<String, BaseViewHolder> {
            public DistanceAdapter() {
                super(R.layout.item_picker, null, 2, null);
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter
            public void convert(@NotNull BaseViewHolder holder, @Nullable String item) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                holder.setText(R.id.tv_picker_name, item);
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Builder(@NotNull Context context, @NotNull Function2<? super String, ? super List<Integer>, Unit> onConfirm) {
            this(context, false, null, null, null, 0, 0, 0, onConfirm, MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE, null);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        }

        private final ArrayList<String> generateDistanceOptions(int minDistance, int maxDistance) {
            ArrayList<String> arrayList = new ArrayList<>();
            if (minDistance <= maxDistance) {
                while (true) {
                    arrayList.add(minDistance + "km");
                    if (minDistance == maxDistance) {
                        break;
                    }
                    minDistance++;
                }
            }
            return arrayList;
        }

        private final TextView getAvailableWeekdaysTip() {
            return (TextView) this.availableWeekdaysTip.getValue();
        }

        private final View getCloseView() {
            return (View) this.closeView.getValue();
        }

        private final TextView getConfirmView() {
            return (TextView) this.confirmView.getValue();
        }

        private final View getDailyDistanceLayout() {
            return (View) this.dailyDistanceLayout.getValue();
        }

        private final RecyclerView getDistanceView() {
            return (RecyclerView) this.distanceView.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TextView getFridayBtn() {
            return (TextView) this.fridayBtn.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TextView getMondayBtn() {
            return (TextView) this.mondayBtn.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TextView getSaturdayBtn() {
            return (TextView) this.saturdayBtn.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TextView getSundayBtn() {
            return (TextView) this.sundayBtn.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TextView getThursdayBtn() {
            return (TextView) this.thursdayBtn.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TextView getTuesdayBtn() {
            return (TextView) this.tuesdayBtn.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final TextView getWednesdayBtn() {
            return (TextView) this.wednesdayBtn.getValue();
        }

        private final void setupClickListeners() {
            View closeView = getCloseView();
            if (closeView != null) {
                AppExtendKt.setOnClickListen$default(closeView, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$setupClickListeners$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        RunPlanTargetDialog.Builder.this.dismiss();
                    }
                }, 1, null);
            }
            TextView confirmView = getConfirmView();
            if (confirmView != null) {
                AppExtendKt.setOnClickListen$default(confirmView, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$setupClickListeners$2
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Set set;
                        int i;
                        boolean z;
                        Function2 function2;
                        String str;
                        Set set2;
                        Function2 function22;
                        String str2;
                        Set set3;
                        int i2;
                        set = RunPlanTargetDialog.Builder.this.selectedWeekdays;
                        int size = set.size();
                        i = RunPlanTargetDialog.Builder.this.minWeekdays;
                        if (size < i) {
                            Context contextBuilder = RunPlanTargetDialog.Builder.this.getContextBuilder();
                            i2 = RunPlanTargetDialog.Builder.this.minWeekdays;
                            Toast.makeText(contextBuilder, "最少选择" + i2 + "天", 0).show();
                            return;
                        }
                        z = RunPlanTargetDialog.Builder.this.isDetailMode;
                        if (z) {
                            function22 = RunPlanTargetDialog.Builder.this.onConfirm;
                            str2 = RunPlanTargetDialog.Builder.this.defaultDistance;
                            set3 = RunPlanTargetDialog.Builder.this.selectedWeekdays;
                            function22.invoke(str2, CollectionsKt.sorted(CollectionsKt.toList(set3)));
                        } else {
                            function2 = RunPlanTargetDialog.Builder.this.onConfirm;
                            str = RunPlanTargetDialog.Builder.this.selectedDistance;
                            set2 = RunPlanTargetDialog.Builder.this.selectedWeekdays;
                            function2.invoke(str, CollectionsKt.sorted(CollectionsKt.toList(set2)));
                        }
                        RunPlanTargetDialog.Builder.this.dismiss();
                    }
                }, 1, null);
            }
            TextView mondayBtn = getMondayBtn();
            if (mondayBtn != null) {
                AppExtendKt.setOnClickListen$default(mondayBtn, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$setupClickListeners$3
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        TextView mondayBtn2;
                        RunPlanTargetDialog.Builder builder = RunPlanTargetDialog.Builder.this;
                        mondayBtn2 = builder.getMondayBtn();
                        builder.toggleWeekday(1, mondayBtn2);
                    }
                }, 1, null);
            }
            TextView tuesdayBtn = getTuesdayBtn();
            if (tuesdayBtn != null) {
                AppExtendKt.setOnClickListen$default(tuesdayBtn, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$setupClickListeners$4
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        TextView tuesdayBtn2;
                        RunPlanTargetDialog.Builder builder = RunPlanTargetDialog.Builder.this;
                        tuesdayBtn2 = builder.getTuesdayBtn();
                        builder.toggleWeekday(2, tuesdayBtn2);
                    }
                }, 1, null);
            }
            TextView wednesdayBtn = getWednesdayBtn();
            if (wednesdayBtn != null) {
                AppExtendKt.setOnClickListen$default(wednesdayBtn, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$setupClickListeners$5
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        TextView wednesdayBtn2;
                        RunPlanTargetDialog.Builder builder = RunPlanTargetDialog.Builder.this;
                        wednesdayBtn2 = builder.getWednesdayBtn();
                        builder.toggleWeekday(3, wednesdayBtn2);
                    }
                }, 1, null);
            }
            TextView thursdayBtn = getThursdayBtn();
            if (thursdayBtn != null) {
                AppExtendKt.setOnClickListen$default(thursdayBtn, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$setupClickListeners$6
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        TextView thursdayBtn2;
                        RunPlanTargetDialog.Builder builder = RunPlanTargetDialog.Builder.this;
                        thursdayBtn2 = builder.getThursdayBtn();
                        builder.toggleWeekday(4, thursdayBtn2);
                    }
                }, 1, null);
            }
            TextView fridayBtn = getFridayBtn();
            if (fridayBtn != null) {
                AppExtendKt.setOnClickListen$default(fridayBtn, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$setupClickListeners$7
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        TextView fridayBtn2;
                        RunPlanTargetDialog.Builder builder = RunPlanTargetDialog.Builder.this;
                        fridayBtn2 = builder.getFridayBtn();
                        builder.toggleWeekday(5, fridayBtn2);
                    }
                }, 1, null);
            }
            TextView saturdayBtn = getSaturdayBtn();
            if (saturdayBtn != null) {
                AppExtendKt.setOnClickListen$default(saturdayBtn, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$setupClickListeners$8
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        TextView saturdayBtn2;
                        RunPlanTargetDialog.Builder builder = RunPlanTargetDialog.Builder.this;
                        saturdayBtn2 = builder.getSaturdayBtn();
                        builder.toggleWeekday(6, saturdayBtn2);
                    }
                }, 1, null);
            }
            TextView sundayBtn = getSundayBtn();
            if (sundayBtn != null) {
                AppExtendKt.setOnClickListen$default(sundayBtn, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$setupClickListeners$9
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        TextView sundayBtn2;
                        RunPlanTargetDialog.Builder builder = RunPlanTargetDialog.Builder.this;
                        sundayBtn2 = builder.getSundayBtn();
                        builder.toggleWeekday(7, sundayBtn2);
                    }
                }, 1, null);
            }
            this.distanceManager.setOnPickerListener(new PickerLayoutManager.OnPickerListener() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$setupClickListeners$10
                @Override // com.zjwh.android_wh_physicalfitness.manager.PickerLayoutManager.OnPickerListener
                public void onPicked(@NotNull RecyclerView recyclerView, int position) {
                    ArrayList arrayList;
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    RunPlanTargetDialog.Builder builder = RunPlanTargetDialog.Builder.this;
                    arrayList = builder.distanceData;
                    Object obj = arrayList.get(position);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    builder.selectedDistance = (String) obj;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void toggleWeekday(int weekday, TextView button) {
            if (this.selectedWeekdays.contains(Integer.valueOf(weekday))) {
                this.selectedWeekdays.remove(Integer.valueOf(weekday));
            } else {
                this.selectedWeekdays.add(Integer.valueOf(weekday));
            }
            updateWeekdayButton(weekday, button);
            if (!this.availableWeekdays.isEmpty() && !this.availableWeekdays.contains(Integer.valueOf(weekday))) {
            }
            updateWeekdayButtonsWithAvailableDays();
            updateConfirmButtonState();
        }

        private final void updateAvailableWeekdaysTip() {
            TextView availableWeekdaysTip = getAvailableWeekdaysTip();
            if (availableWeekdaysTip != null) {
                List listOf = CollectionsKt.listOf((Object[]) new String[]{"周一", "周二", "周三", "周四", "周五", "周六", "周日"});
                if (!this.availableWeekdays.isEmpty()) {
                    List list = CollectionsKt.toList(new IntRange(1, 7));
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (!this.availableWeekdays.contains(Integer.valueOf(((Number) obj).intValue()))) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            arrayList2.add((String) listOf.get(((Number) it.next()).intValue() - 1));
                        }
                        availableWeekdaysTip.setText("校方规定" + CollectionsKt.joinToString$default(arrayList2, "、", null, null, 0, null, null, 62, null) + " 跑步不计入成绩，但仍可进行自由跑");
                    } else {
                        availableWeekdaysTip.setText("所有星期均可跑步");
                    }
                }
                availableWeekdaysTip.setVisibility(0);
            }
        }

        private final void updateConfirmButtonState() {
            TextView confirmView = getConfirmView();
            if (confirmView != null) {
                if (this.selectedWeekdays.size() >= this.minWeekdays) {
                    confirmView.setEnabled(true);
                    confirmView.setAlpha(1.0f);
                    confirmView.setText("确定");
                    confirmView.setTextColor(ContextCompat.getColor(getContextBuilder(), R.color.white));
                    return;
                }
                confirmView.setEnabled(false);
                confirmView.setAlpha(0.5f);
                confirmView.setText("最少选择" + this.minWeekdays + "天");
                confirmView.setTextColor(ContextCompat.getColor(getContextBuilder(), R.color.color_text_secondary));
            }
        }

        private final void updateWeekdayButton(int weekday, TextView button) {
            if (button != null) {
                if (this.selectedWeekdays.contains(Integer.valueOf(weekday))) {
                    button.setBackgroundResource(R.drawable.bg_calendar_day_un_selected);
                    button.setTextColor(getContextBuilder().getColor(R.color.color_primary));
                } else {
                    button.setBackgroundResource(R.drawable.bg_card_tow);
                    button.setTextColor(getContextBuilder().getColor(R.color.color_text_secondary));
                }
            }
        }

        private final void updateWeekdayButtonWithAvailability(int weekday, TextView button, boolean isAvailable) {
            if (button == null) {
                return;
            }
            button.setEnabled(true);
            if (this.availableWeekdays.isEmpty() || this.availableWeekdays.contains(Integer.valueOf(weekday))) {
                button.setAlpha(1.0f);
                updateWeekdayButton(weekday, button);
                return;
            }
            button.setAlpha(0.6f);
            if (this.selectedWeekdays.contains(Integer.valueOf(weekday))) {
                button.setBackgroundResource(R.drawable.bg_calendar_day_un_selected);
                button.setTextColor(ContextCompat.getColor(getContextBuilder(), R.color.color_primary));
            } else {
                button.setBackgroundResource(R.drawable.bg_week_normal);
                button.setTextColor(ContextCompat.getColor(getContextBuilder(), R.color.color_text_secondary));
            }
        }

        private final void updateWeekdayButtons() {
            updateWeekdayButton(1, getMondayBtn());
            updateWeekdayButton(2, getTuesdayBtn());
            updateWeekdayButton(3, getWednesdayBtn());
            updateWeekdayButton(4, getThursdayBtn());
            updateWeekdayButton(5, getFridayBtn());
            updateWeekdayButton(6, getSaturdayBtn());
            updateWeekdayButton(7, getSundayBtn());
        }

        private final void updateWeekdayButtonsWithAvailableDays() {
            updateWeekdayButtonWithAvailability(1, getMondayBtn(), true);
            updateWeekdayButtonWithAvailability(2, getTuesdayBtn(), true);
            updateWeekdayButtonWithAvailability(3, getWednesdayBtn(), true);
            updateWeekdayButtonWithAvailability(4, getThursdayBtn(), true);
            updateWeekdayButtonWithAvailability(5, getFridayBtn(), true);
            updateWeekdayButtonWithAvailability(6, getSaturdayBtn(), true);
            updateWeekdayButtonWithAvailability(7, getSundayBtn(), true);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Builder(@NotNull Context context, boolean z, @NotNull String defaultDistance, @NotNull List<Integer> defaultWeekdays, @NotNull List<Integer> availableWeekdays, int i, int i2, @NotNull Function2<? super String, ? super List<Integer>, Unit> onConfirm) {
            this(context, z, defaultDistance, defaultWeekdays, availableWeekdays, i, i2, 0, onConfirm, 128, null);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(defaultDistance, "defaultDistance");
            Intrinsics.checkNotNullParameter(defaultWeekdays, "defaultWeekdays");
            Intrinsics.checkNotNullParameter(availableWeekdays, "availableWeekdays");
            Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Builder(@NotNull Context context, boolean z, @NotNull String defaultDistance, @NotNull List<Integer> defaultWeekdays, @NotNull List<Integer> availableWeekdays, int i, @NotNull Function2<? super String, ? super List<Integer>, Unit> onConfirm) {
            this(context, z, defaultDistance, defaultWeekdays, availableWeekdays, i, 0, 0, onConfirm, 192, null);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(defaultDistance, "defaultDistance");
            Intrinsics.checkNotNullParameter(defaultWeekdays, "defaultWeekdays");
            Intrinsics.checkNotNullParameter(availableWeekdays, "availableWeekdays");
            Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Builder(@NotNull Context context, boolean z, @NotNull String defaultDistance, @NotNull List<Integer> defaultWeekdays, @NotNull List<Integer> availableWeekdays, @NotNull Function2<? super String, ? super List<Integer>, Unit> onConfirm) {
            this(context, z, defaultDistance, defaultWeekdays, availableWeekdays, 0, 0, 0, onConfirm, 224, null);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(defaultDistance, "defaultDistance");
            Intrinsics.checkNotNullParameter(defaultWeekdays, "defaultWeekdays");
            Intrinsics.checkNotNullParameter(availableWeekdays, "availableWeekdays");
            Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Builder(@NotNull Context context, boolean z, @NotNull String defaultDistance, @NotNull List<Integer> defaultWeekdays, @NotNull Function2<? super String, ? super List<Integer>, Unit> onConfirm) {
            this(context, z, defaultDistance, defaultWeekdays, null, 0, 0, 0, onConfirm, 240, null);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(defaultDistance, "defaultDistance");
            Intrinsics.checkNotNullParameter(defaultWeekdays, "defaultWeekdays");
            Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Builder(@NotNull Context context, boolean z, @NotNull String defaultDistance, @NotNull Function2<? super String, ? super List<Integer>, Unit> onConfirm) {
            this(context, z, defaultDistance, null, null, 0, 0, 0, onConfirm, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, null);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(defaultDistance, "defaultDistance");
            Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public Builder(@NotNull Context context, boolean z, @NotNull Function2<? super String, ? super List<Integer>, Unit> onConfirm) {
            this(context, z, null, null, null, 0, 0, 0, onConfirm, MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF, null);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        }

        public /* synthetic */ Builder(Context context, boolean z, String str, List list, List list2, int i, int i2, int i3, Function2 function2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, (i4 & 2) != 0 ? false : z, (i4 & 4) != 0 ? "" : str, (i4 & 8) != 0 ? CollectionsKt.emptyList() : list, (i4 & 16) != 0 ? CollectionsKt.emptyList() : list2, (i4 & 32) != 0 ? 1 : i, (i4 & 64) != 0 ? 10 : i2, (i4 & 128) != 0 ? 1 : i3, function2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        @JvmOverloads
        public Builder(@NotNull Context context, boolean z, @NotNull String defaultDistance, @NotNull List<Integer> defaultWeekdays, @NotNull List<Integer> availableWeekdays, int i, int i2, int i3, @NotNull Function2<? super String, ? super List<Integer>, Unit> onConfirm) {
            super(context);
            RecyclerView distanceView;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(defaultDistance, "defaultDistance");
            Intrinsics.checkNotNullParameter(defaultWeekdays, "defaultWeekdays");
            Intrinsics.checkNotNullParameter(availableWeekdays, "availableWeekdays");
            Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
            this.isDetailMode = z;
            this.defaultDistance = defaultDistance;
            this.defaultWeekdays = defaultWeekdays;
            this.availableWeekdays = availableWeekdays;
            this.minDistance = i;
            this.maxDistance = i2;
            this.minWeekdays = i3;
            this.onConfirm = onConfirm;
            this.distanceView = LazyKt.lazy(new Function0<RecyclerView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$distanceView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final RecyclerView invoke() {
                    return (RecyclerView) RunPlanTargetDialog.Builder.this.findViewById(R.id.rv_daily_distance);
                }
            });
            this.closeView = LazyKt.lazy(new Function0<View>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$closeView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final View invoke() {
                    return RunPlanTargetDialog.Builder.this.findViewById(R.id.dialog_close);
                }
            });
            this.confirmView = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$confirmView$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) RunPlanTargetDialog.Builder.this.findViewById(R.id.dialog_confirm);
                }
            });
            this.availableWeekdaysTip = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$availableWeekdaysTip$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) RunPlanTargetDialog.Builder.this.findViewById(R.id.tv_available_weekdays_tip);
                }
            });
            this.mondayBtn = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$mondayBtn$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) RunPlanTargetDialog.Builder.this.findViewById(R.id.btn_monday);
                }
            });
            this.tuesdayBtn = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$tuesdayBtn$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) RunPlanTargetDialog.Builder.this.findViewById(R.id.btn_tuesday);
                }
            });
            this.wednesdayBtn = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$wednesdayBtn$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) RunPlanTargetDialog.Builder.this.findViewById(R.id.btn_wednesday);
                }
            });
            this.thursdayBtn = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$thursdayBtn$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) RunPlanTargetDialog.Builder.this.findViewById(R.id.btn_thursday);
                }
            });
            this.fridayBtn = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$fridayBtn$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) RunPlanTargetDialog.Builder.this.findViewById(R.id.btn_friday);
                }
            });
            this.saturdayBtn = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$saturdayBtn$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) RunPlanTargetDialog.Builder.this.findViewById(R.id.btn_saturday);
                }
            });
            this.sundayBtn = LazyKt.lazy(new Function0<TextView>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$sundayBtn$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final TextView invoke() {
                    return (TextView) RunPlanTargetDialog.Builder.this.findViewById(R.id.btn_sunday);
                }
            });
            this.dailyDistanceLayout = LazyKt.lazy(new Function0<View>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.RunPlanTargetDialog$Builder$dailyDistanceLayout$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final View invoke() {
                    return RunPlanTargetDialog.Builder.this.findViewById(R.id.layout_daily_distance);
                }
            });
            ArrayList<String> generateDistanceOptions = generateDistanceOptions(i, i2);
            this.distanceData = generateDistanceOptions;
            this.selectedDistance = defaultDistance;
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            this.selectedWeekdays = linkedHashSet;
            setContentView(R.layout.dialog_run_plan_target);
            if (z) {
                RecyclerView distanceView2 = getDistanceView();
                if (distanceView2 != null) {
                    distanceView2.setVisibility(8);
                }
                View dailyDistanceLayout = getDailyDistanceLayout();
                if (dailyDistanceLayout != null) {
                    dailyDistanceLayout.setVisibility(8);
                }
            } else {
                RecyclerView distanceView3 = getDistanceView();
                if (distanceView3 != null) {
                    distanceView3.setVisibility(0);
                }
                View dailyDistanceLayout2 = getDailyDistanceLayout();
                if (dailyDistanceLayout2 != null) {
                    dailyDistanceLayout2.setVisibility(0);
                }
            }
            DistanceAdapter distanceAdapter = new DistanceAdapter();
            this.distanceAdapter = distanceAdapter;
            PickerLayoutManager build = new PickerLayoutManager.Builder(context).build();
            this.distanceManager = build;
            RecyclerView distanceView4 = getDistanceView();
            if (distanceView4 != null) {
                distanceView4.setLayoutManager(build);
            }
            RecyclerView distanceView5 = getDistanceView();
            if (distanceView5 != null) {
                distanceView5.setAdapter(distanceAdapter);
            }
            distanceAdapter.setList(generateDistanceOptions);
            int indexOf = generateDistanceOptions.indexOf(defaultDistance);
            if (indexOf >= 0 && (distanceView = getDistanceView()) != null) {
                distanceView.scrollToPosition(indexOf);
            }
            linkedHashSet.addAll(defaultWeekdays);
            List list = CollectionsKt.toList(linkedHashSet);
            StringBuilder sb = new StringBuilder();
            sb.append("设置默认选中: selectedWeekdays=");
            sb.append(list);
            updateWeekdayButtonsWithAvailableDays();
            updateAvailableWeekdaysTip();
            setupClickListeners();
            updateConfirmButtonState();
        }
    }
}
