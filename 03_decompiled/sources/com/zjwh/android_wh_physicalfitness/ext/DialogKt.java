package com.zjwh.android_wh_physicalfitness.ext;

import android.view.View;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.angcyo.tablayout.DslTabLayout;
import com.angcyo.tablayout.DslTabLayoutConfig;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.PagerSlidingTabBean;
import com.zjwh.android_wh_physicalfitness.ext.DialogEmpty;
import com.zjwh.android_wh_physicalfitness.ext.DialogKt;
import com.zjwh.android_wh_physicalfitness.utils.ViewExtKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001aS\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u0002H\u000228\u0010\u0004\u001a4\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005¢\u0006\u0002\u0010\u000b\u001a\u0018\u0010\f\u001a\u00020\r*\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¨\u0006\u0012"}, d2 = {"noShowDialog", "Lcom/zjwh/android_wh_physicalfitness/ext/DialogEmpty;", "VB", "Landroidx/viewbinding/ViewBinding;", "block", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "dialog", "vb", "Landroid/view/View;", "(Landroidx/viewbinding/ViewBinding;Lkotlin/jvm/functions/Function2;)Lcom/zjwh/android_wh_physicalfitness/ext/DialogEmpty;", "setAddTab", "", "Lcom/angcyo/tablayout/DslTabLayout;", "item", "", "Lcom/zjwh/android_wh_physicalfitness/entity/PagerSlidingTabBean;", "sportsword_1_3_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Dialog.kt\ncom/zjwh/android_wh_physicalfitness/ext/DialogKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,141:1\n1864#2,3:142\n*S KotlinDebug\n*F\n+ 1 Dialog.kt\ncom/zjwh/android_wh_physicalfitness/ext/DialogKt\n*L\n100#1:142,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class DialogKt {
    @NotNull
    public static final <VB extends ViewBinding> DialogEmpty noShowDialog(@NotNull VB vb, @NotNull Function2<? super DialogEmpty, ? super VB, ? extends View> block) {
        Intrinsics.checkNotNullParameter(vb, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        View root = vb.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        final DialogEmpty dialogEmpty = new DialogEmpty(root, 0, 2, null);
        View invoke = block.invoke(dialogEmpty, vb);
        if (invoke != null) {
            invoke.setOnClickListener(new View.OnClickListener() { // from class: vg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DialogKt.noShowDialog$lambda$0(DialogEmpty.this, view);
                }
            });
        }
        return dialogEmpty;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void noShowDialog$lambda$0(DialogEmpty dialog, View view) {
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        dialog.dismiss();
    }

    public static final void setAddTab(@NotNull DslTabLayout dslTabLayout, @NotNull List<PagerSlidingTabBean> item) {
        Intrinsics.checkNotNullParameter(dslTabLayout, "<this>");
        Intrinsics.checkNotNullParameter(item, "item");
        int i = 0;
        for (Object obj : item) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            PagerSlidingTabBean pagerSlidingTabBean = item.get(i);
            pagerSlidingTabBean.getType();
            View inflate = ViewExtKt.inflate(dslTabLayout, R.layout.layout_tab_view, false);
            TextView textView = (TextView) inflate.findViewById(R.id.tab_text);
            String text = pagerSlidingTabBean.getText();
            if (text == null) {
                text = "";
            }
            textView.setText(text);
            dslTabLayout.addView(inflate);
            i = i2;
        }
        dslTabLayout.configTabLayoutConfig(new Function1<DslTabLayoutConfig, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.ext.DialogKt$setAddTab$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DslTabLayoutConfig dslTabLayoutConfig) {
                invoke2(dslTabLayoutConfig);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DslTabLayoutConfig configTabLayoutConfig) {
                Intrinsics.checkNotNullParameter(configTabLayoutConfig, "$this$configTabLayoutConfig");
                configTabLayoutConfig.setOnSelectViewChange(new Function4<View, List<? extends View>, Boolean, Boolean, Unit>() { // from class: com.zjwh.android_wh_physicalfitness.ext.DialogKt$setAddTab$2.1
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(View view, List<? extends View> list, Boolean bool, Boolean bool2) {
                        invoke(view, list, bool.booleanValue(), bool2.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(@Nullable View view, @NotNull List<? extends View> selectViewList, boolean z, boolean z2) {
                        Intrinsics.checkNotNullParameter(selectViewList, "selectViewList");
                    }
                });
            }
        });
    }
}
