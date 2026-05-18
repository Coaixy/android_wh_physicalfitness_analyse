package com.zjwh.android_wh_physicalfitness.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000v\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a:\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\t\u001aD\u0010\u0000\u001a\u00020\u0001*\u00020\n2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\r\u001a<\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u000e2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001aD\u0010\u0010\u001a\u00020\u0011*\u00020\n2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0013\u001a:\u0010\u0014\u001a\u00020\u0015*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0016\u001aD\u0010\u0014\u001a\u00020\u0017*\u00020\n2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0018\u001a<\u0010\u0014\u001a\u0004\u0018\u00010\u0015*\u00020\u000e2\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0019\u001a\n\u0010\u001a\u001a\u00020\u0007*\u00020\u001b\u001a\n\u0010\u001c\u001a\u00020\u0007*\u00020\u001d\u001a\n\u0010\u001e\u001a\u00020\u0007*\u00020\u001f\u001a\u001e\u0010 \u001a\u00020\u001d*\u00020\n2\b\b\u0001\u0010!\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\f\u001a\n\u0010#\u001a\u00020\u0007*\u00020\u001d\u001a\"\u0010$\u001a\u00020\u0007*\u00020\u00172\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*\u001a\n\u0010+\u001a\u00020\u0007*\u00020\u001d\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006,"}, d2 = {"ConstraintLayout", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "style", "", "init", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "(Landroid/content/Context;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/view/ViewGroup;", "autoAdd", "", "(Landroid/view/ViewGroup;Ljava/lang/Integer;ZLkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/widget/ConstraintLayout;", "ImageView", "Landroid/widget/ImageView;", "Landroidx/appcompat/widget/AppCompatImageView;", "(Landroid/view/ViewGroup;Ljava/lang/Integer;ZLkotlin/jvm/functions/Function1;)Landroid/widget/ImageView;", "TextView", "Landroidx/appcompat/widget/AppCompatTextView;", "(Landroid/content/Context;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/widget/TextView;", "(Landroid/view/ViewGroup;Ljava/lang/Integer;ZLkotlin/jvm/functions/Function1;)Landroid/widget/TextView;", "(Landroidx/fragment/app/Fragment;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)Landroidx/appcompat/widget/AppCompatTextView;", "cleanLongClickWindow", "Lcom/google/android/material/tabs/TabLayout;", "gone", "Landroid/view/View;", "hideOverScroll", "Landroidx/viewpager2/widget/ViewPager2;", "inflate", "layoutId", "attachToRoot", "invisible", "typeWrite", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "text", "", "intervalMs", "", "visible", "sportsword_1_3_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/zjwh/android_wh_physicalfitness/utils/ViewExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,177:1\n1#2:178\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class ViewExtKt {
    @NotNull
    public static final ConstraintLayout ConstraintLayout(@NotNull Context context, @Nullable Integer num, @NotNull Function1<? super ConstraintLayout, Unit> init) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        ConstraintLayout constraintLayout = num != null ? new ConstraintLayout(new ContextThemeWrapper(context, num.intValue())) : new ConstraintLayout(context);
        init.invoke(constraintLayout);
        return constraintLayout;
    }

    public static /* synthetic */ ConstraintLayout ConstraintLayout$default(Context context, Integer num, Function1 init, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        ConstraintLayout constraintLayout = num != null ? new ConstraintLayout(new ContextThemeWrapper(context, num.intValue())) : new ConstraintLayout(context);
        init.invoke(constraintLayout);
        return constraintLayout;
    }

    @NotNull
    public static final ImageView ImageView(@NotNull ViewGroup viewGroup, @Nullable Integer num, boolean z, @NotNull Function1<? super AppCompatImageView, Unit> init) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        AppCompatImageView appCompatImageView = num != null ? new AppCompatImageView(new ContextThemeWrapper(viewGroup.getContext(), num.intValue())) : new AppCompatImageView(viewGroup.getContext());
        init.invoke(appCompatImageView);
        if (z) {
            viewGroup.addView(appCompatImageView);
        }
        return appCompatImageView;
    }

    public static /* synthetic */ ImageView ImageView$default(ViewGroup viewGroup, Integer num, boolean z, Function1 init, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        AppCompatImageView appCompatImageView = num != null ? new AppCompatImageView(new ContextThemeWrapper(viewGroup.getContext(), num.intValue())) : new AppCompatImageView(viewGroup.getContext());
        init.invoke(appCompatImageView);
        if (z) {
            viewGroup.addView(appCompatImageView);
        }
        return appCompatImageView;
    }

    @NotNull
    public static final AppCompatTextView TextView(@NotNull Context context, @Nullable Integer num, @NotNull Function1<? super AppCompatTextView, Unit> init) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        AppCompatTextView appCompatTextView = num != null ? new AppCompatTextView(new ContextThemeWrapper(context, num.intValue())) : new AppCompatTextView(context);
        init.invoke(appCompatTextView);
        return appCompatTextView;
    }

    public static /* synthetic */ AppCompatTextView TextView$default(Context context, Integer num, Function1 init, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        AppCompatTextView appCompatTextView = num != null ? new AppCompatTextView(new ContextThemeWrapper(context, num.intValue())) : new AppCompatTextView(context);
        init.invoke(appCompatTextView);
        return appCompatTextView;
    }

    public static final void cleanLongClickWindow(@NotNull TabLayout tabLayout) {
        TabLayout.TabView tabView;
        Intrinsics.checkNotNullParameter(tabLayout, "<this>");
        int tabCount = tabLayout.getTabCount();
        for (int i = 0; i < tabCount; i++) {
            TabLayout.Tab tabAt = tabLayout.getTabAt(i);
            if (tabAt != null && (tabView = tabAt.view) != null) {
                tabView.setLongClickable(false);
                tabView.setTooltipText("");
            }
        }
    }

    public static final void gone(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(8);
    }

    public static final void hideOverScroll(@NotNull ViewPager2 viewPager2) {
        Intrinsics.checkNotNullParameter(viewPager2, "<this>");
        View childAt = viewPager2.getChildAt(0);
        if (childAt instanceof RecyclerView) {
            ((RecyclerView) childAt).setOverScrollMode(2);
        }
    }

    @NotNull
    public static final View inflate(@NotNull ViewGroup viewGroup, @LayoutRes int i, boolean z) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        if (i == -1) {
            return viewGroup;
        }
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup, z);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return inflate;
    }

    public static /* synthetic */ View inflate$default(ViewGroup viewGroup, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = true;
        }
        return inflate(viewGroup, i, z);
    }

    public static final void invisible(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(4);
    }

    public static final void typeWrite(@NotNull TextView textView, @NotNull LifecycleOwner lifecycleOwner, @NotNull String text, long j) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(text, "text");
        textView.setText("");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new ViewExtKt$typeWrite$1(text, j, textView, null), 3, null);
    }

    public static final void visible(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setVisibility(0);
    }

    @Nullable
    public static final ConstraintLayout ConstraintLayout(@NotNull Fragment fragment, @Nullable Integer num, @NotNull Function1<? super ConstraintLayout, Unit> init) {
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        Context context = fragment.getContext();
        if (context == null) {
            return null;
        }
        if (num != null) {
            constraintLayout = new ConstraintLayout(new ContextThemeWrapper(context, num.intValue()));
        } else {
            constraintLayout = new ConstraintLayout(context);
        }
        init.invoke(constraintLayout);
        return constraintLayout;
    }

    @Nullable
    public static final AppCompatTextView TextView(@NotNull Fragment fragment, @Nullable Integer num, @NotNull Function1<? super AppCompatTextView, Unit> init) {
        AppCompatTextView appCompatTextView;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        Context context = fragment.getContext();
        if (context == null) {
            return null;
        }
        if (num != null) {
            appCompatTextView = new AppCompatTextView(new ContextThemeWrapper(context, num.intValue()));
        } else {
            appCompatTextView = new AppCompatTextView(context);
        }
        init.invoke(appCompatTextView);
        return appCompatTextView;
    }

    public static /* synthetic */ ConstraintLayout ConstraintLayout$default(Fragment fragment, Integer num, Function1 init, int i, Object obj) {
        ConstraintLayout constraintLayout = null;
        if ((i & 1) != 0) {
            num = null;
        }
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        Context context = fragment.getContext();
        if (context != null) {
            if (num != null) {
                constraintLayout = new ConstraintLayout(new ContextThemeWrapper(context, num.intValue()));
            } else {
                constraintLayout = new ConstraintLayout(context);
            }
            init.invoke(constraintLayout);
        }
        return constraintLayout;
    }

    public static /* synthetic */ AppCompatTextView TextView$default(Fragment fragment, Integer num, Function1 init, int i, Object obj) {
        AppCompatTextView appCompatTextView = null;
        if ((i & 1) != 0) {
            num = null;
        }
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        Context context = fragment.getContext();
        if (context != null) {
            if (num != null) {
                appCompatTextView = new AppCompatTextView(new ContextThemeWrapper(context, num.intValue()));
            } else {
                appCompatTextView = new AppCompatTextView(context);
            }
            init.invoke(appCompatTextView);
        }
        return appCompatTextView;
    }

    @NotNull
    public static final ConstraintLayout ConstraintLayout(@NotNull ViewGroup viewGroup, @Nullable Integer num, boolean z, @NotNull Function1<? super ConstraintLayout, Unit> init) {
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        if (num != null) {
            constraintLayout = new ConstraintLayout(new ContextThemeWrapper(viewGroup.getContext(), num.intValue()));
        } else {
            constraintLayout = new ConstraintLayout(viewGroup.getContext());
        }
        init.invoke(constraintLayout);
        if (z) {
            viewGroup.addView(constraintLayout);
        }
        return constraintLayout;
    }

    @NotNull
    public static final TextView TextView(@NotNull ViewGroup viewGroup, @Nullable Integer num, boolean z, @NotNull Function1<? super AppCompatTextView, Unit> init) {
        AppCompatTextView appCompatTextView;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        if (num != null) {
            appCompatTextView = new AppCompatTextView(new ContextThemeWrapper(viewGroup.getContext(), num.intValue()));
        } else {
            appCompatTextView = new AppCompatTextView(viewGroup.getContext());
        }
        init.invoke(appCompatTextView);
        if (z) {
            viewGroup.addView(appCompatTextView);
        }
        return appCompatTextView;
    }

    public static /* synthetic */ ConstraintLayout ConstraintLayout$default(ViewGroup viewGroup, Integer num, boolean z, Function1 init, int i, Object obj) {
        ConstraintLayout constraintLayout;
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        if (num != null) {
            constraintLayout = new ConstraintLayout(new ContextThemeWrapper(viewGroup.getContext(), num.intValue()));
        } else {
            constraintLayout = new ConstraintLayout(viewGroup.getContext());
        }
        init.invoke(constraintLayout);
        if (z) {
            viewGroup.addView(constraintLayout);
        }
        return constraintLayout;
    }

    public static /* synthetic */ TextView TextView$default(ViewGroup viewGroup, Integer num, boolean z, Function1 init, int i, Object obj) {
        AppCompatTextView appCompatTextView;
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        if (num != null) {
            appCompatTextView = new AppCompatTextView(new ContextThemeWrapper(viewGroup.getContext(), num.intValue()));
        } else {
            appCompatTextView = new AppCompatTextView(viewGroup.getContext());
        }
        init.invoke(appCompatTextView);
        if (z) {
            viewGroup.addView(appCompatTextView);
        }
        return appCompatTextView;
    }
}
