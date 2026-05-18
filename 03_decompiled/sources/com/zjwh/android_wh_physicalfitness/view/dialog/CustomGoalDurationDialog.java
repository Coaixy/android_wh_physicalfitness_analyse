package com.zjwh.android_wh_physicalfitness.view.dialog;

import android.content.Context;
import android.text.Editable;
import android.text.InputFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.openalliance.ad.constant.br;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.common.BaseDialog;
import com.zjwh.android_wh_physicalfitness.common.action.AnimAction;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.dialog.CustomGoalDurationDialog;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/CustomGoalDurationDialog;", "", "()V", "Builder", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CustomGoalDurationDialog {
    private static final int MAX_TOTAL_SECONDS = 86340;
    private static final int MIN_TOTAL_SECONDS = 60;

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J)\u0010\u0017\u001a\u00020\u00002!\u0010\u0018\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00140\u000fJ!\u0010\u0019\u001a\u00020\u00142\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u001b\"\u00020\u000bH\u0002¢\u0006\u0002\u0010\u001cR\u0016\u0010\u0005\u001a\n \u0007*\u0004\u0018\u00010\u00060\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\u000e\u001a\u001f\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n \u0007*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/dialog/CustomGoalDurationDialog$Builder;", "Lcom/zjwh/android_wh_physicalfitness/common/BaseDialog$Builder;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "btnConfirm", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "dialogClose", "Landroid/view/View;", "etHour", "Landroid/widget/EditText;", "etMinute", "etSecond", "onConfirm", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "value", "", "root", "tvRangeHint", "setOnConfirm", br.f.s, "setupFocusTextColor", "edits", "", "([Landroid/widget/EditText;)V", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCustomGoalDurationDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomGoalDurationDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/CustomGoalDurationDialog$Builder\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n13309#2,2:96\n1#3:98\n*S KotlinDebug\n*F\n+ 1 CustomGoalDurationDialog.kt\ncom/zjwh/android_wh_physicalfitness/view/dialog/CustomGoalDurationDialog$Builder\n*L\n84#1:96,2\n*E\n"})
    public static final class Builder extends BaseDialog.Builder<Builder> {
        private final TextView btnConfirm;

        @NotNull
        private final Context context;
        private final View dialogClose;

        @NotNull
        private final EditText etHour;

        @NotNull
        private final EditText etMinute;

        @NotNull
        private final EditText etSecond;

        @Nullable
        private Function1<? super String, Unit> onConfirm;
        private final View root;

        @NotNull
        private final TextView tvRangeHint;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Builder(@NotNull Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            View inflate = LayoutInflater.from(context).inflate(R.layout.dialog_custom_goal_duration, (ViewGroup) new FrameLayout(context), false);
            this.root = inflate;
            View findViewById = inflate.findViewById(R.id.et_hour);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            EditText editText = (EditText) findViewById;
            this.etHour = editText;
            View findViewById2 = inflate.findViewById(R.id.et_minute);
            Intrinsics.checkNotNullExpressionValue(findViewById2, "findViewById(...)");
            EditText editText2 = (EditText) findViewById2;
            this.etMinute = editText2;
            View findViewById3 = inflate.findViewById(R.id.et_second);
            Intrinsics.checkNotNullExpressionValue(findViewById3, "findViewById(...)");
            EditText editText3 = (EditText) findViewById3;
            this.etSecond = editText3;
            View dialogClose = inflate.findViewById(R.id.dialog_close);
            this.dialogClose = dialogClose;
            TextView btnConfirm = (TextView) inflate.findViewById(R.id.btn_confirm);
            this.btnConfirm = btnConfirm;
            View findViewById4 = inflate.findViewById(R.id.tv_range_hint);
            Intrinsics.checkNotNullExpressionValue(findViewById4, "findViewById(...)");
            this.tvRangeHint = (TextView) findViewById4;
            setContentView(inflate);
            setAnimStyle(AnimAction.INSTANCE.getANIM_BOTTOM());
            setCancelable(true);
            setCanceledOnTouchOutside(true);
            editText.setText("00");
            editText2.setText(HiAnalyticsConstant.KeyAndValue.NUMBER_01);
            editText3.setText("00");
            editText.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(2)});
            editText2.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(2)});
            editText3.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(2)});
            setupFocusTextColor(editText, editText2, editText3);
            Intrinsics.checkNotNullExpressionValue(dialogClose, "dialogClose");
            AppExtendKt.setOnClickListen$default(dialogClose, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.CustomGoalDurationDialog.Builder.1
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
                    Builder.this.dismiss();
                }
            }, 1, null);
            Intrinsics.checkNotNullExpressionValue(btnConfirm, "btnConfirm");
            AppExtendKt.setOnClickListen$default(btnConfirm, 0L, new Function0<Unit>() { // from class: com.zjwh.android_wh_physicalfitness.view.dialog.CustomGoalDurationDialog.Builder.2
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
                    String obj;
                    String obj2;
                    Integer intOrNull;
                    String obj3;
                    String obj4;
                    Integer intOrNull2;
                    String obj5;
                    String obj6;
                    Integer intOrNull3;
                    Builder.this.tvRangeHint.setVisibility(8);
                    Editable text = Builder.this.etHour.getText();
                    int intValue = (text == null || (obj5 = text.toString()) == null || (obj6 = StringsKt.trim((CharSequence) obj5).toString()) == null || (intOrNull3 = StringsKt.toIntOrNull(obj6)) == null) ? 0 : intOrNull3.intValue();
                    Editable text2 = Builder.this.etMinute.getText();
                    int intValue2 = (text2 == null || (obj3 = text2.toString()) == null || (obj4 = StringsKt.trim((CharSequence) obj3).toString()) == null || (intOrNull2 = StringsKt.toIntOrNull(obj4)) == null) ? 0 : intOrNull2.intValue();
                    Editable text3 = Builder.this.etSecond.getText();
                    int intValue3 = (text3 == null || (obj = text3.toString()) == null || (obj2 = StringsKt.trim((CharSequence) obj).toString()) == null || (intOrNull = StringsKt.toIntOrNull(obj2)) == null) ? 0 : intOrNull.intValue();
                    if (intValue3 >= 60) {
                        intValue2 += intValue3 / 60;
                        intValue3 %= 60;
                    }
                    if (intValue2 >= 60) {
                        intValue += intValue2 / 60;
                        intValue2 %= 60;
                    }
                    int i = (intValue * 3600) + (intValue2 * 60) + intValue3;
                    if (intValue < 0 || intValue >= 24 || intValue2 < 0 || intValue2 >= 60 || intValue3 < 0 || intValue3 >= 60 || i < 60 || i > CustomGoalDurationDialog.MAX_TOTAL_SECONDS) {
                        Builder.this.tvRangeHint.setVisibility(0);
                        return;
                    }
                    String format = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(intValue), Integer.valueOf(intValue2), Integer.valueOf(intValue3)}, 3));
                    Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                    Function1 function1 = Builder.this.onConfirm;
                    if (function1 != null) {
                        function1.invoke(format);
                    }
                    Builder.this.dismiss();
                }
            }, 1, null);
        }

        private final void setupFocusTextColor(EditText... edits) {
            final int color = ContextCompat.getColor(this.context, R.color.color_primary);
            final int color2 = ContextCompat.getColor(this.context, R.color.color_text_bright);
            for (final EditText editText : edits) {
                editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ma
                    @Override // android.view.View.OnFocusChangeListener
                    public final void onFocusChange(View view, boolean z) {
                        CustomGoalDurationDialog.Builder.setupFocusTextColor$lambda$2$lambda$1(editText, color, color2, view, z);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setupFocusTextColor$lambda$2$lambda$1(final EditText et, int i, int i2, View view, boolean z) {
            Intrinsics.checkNotNullParameter(et, "$et");
            if (!z) {
                i = i2;
            }
            et.setTextColor(i);
            if (z) {
                et.post(new Runnable() { // from class: la
                    @Override // java.lang.Runnable
                    public final void run() {
                        CustomGoalDurationDialog.Builder.setupFocusTextColor$lambda$2$lambda$1$lambda$0(et);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void setupFocusTextColor$lambda$2$lambda$1$lambda$0(EditText et) {
            Intrinsics.checkNotNullParameter(et, "$et");
            et.selectAll();
        }

        @NotNull
        public final Builder setOnConfirm(@NotNull Function1<? super String, Unit> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.onConfirm = listener;
            return this;
        }
    }
}
