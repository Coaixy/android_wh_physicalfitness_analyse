package com.zjwh.android_wh_physicalfitness.othe;

import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.TextView;
import com.cdo.oaps.ad.OapsKey;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.hihonor.adsdk.base.g.j.e.a;
import com.huawei.openalliance.ad.constant.br;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u0000 #2\u00020\u0001:\u0004\"#$%B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\f\u001a\u00020\r2\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u000f\"\u00020\u000b¢\u0006\u0002\u0010\u0010J\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0012\u0010\u0011\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J*\u0010\u0014\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0016J\u0006\u0010\u001a\u001a\u00020\rJ*\u0010\u001b\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0006\u0010\u001d\u001a\u00020\rJ\u001f\u0010\u001e\u001a\u00020\r2\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\u000f\"\u00020\u000b¢\u0006\u0002\u0010\u0010J\u000e\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0005J\u0010\u0010!\u001a\u00020\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/othe/InputTextManager;", "Landroid/text/TextWatcher;", "view", "Landroid/view/View;", "alpha", "", "(Landroid/view/View;Z)V", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/othe/InputTextManager$OnInputTextListener;", "viewSet", "", "Landroid/widget/TextView;", "addViews", "", OapsKey.KEY_VIEWS, "", "([Landroid/widget/TextView;)V", "afterTextChanged", "s", "Landroid/text/Editable;", "beforeTextChanged", "", "start", "", a.Q0, TtmlNode.ANNOTATION_POSITION_AFTER, "notifyChanged", "onTextChanged", TtmlNode.ANNOTATION_POSITION_BEFORE, "removeAllViews", "removeViews", "setEnabled", "enabled", "setListener", "Builder", "Companion", "OnInputTextListener", "TextInputLifecycle", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class InputTextManager implements TextWatcher {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final boolean alpha;

    @Nullable
    private OnInputTextListener listener;

    @NotNull
    private final View view;

    @NotNull
    private List<TextView> viewSet;

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\rJ\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/othe/InputTextManager$Builder;", "", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "alpha", "", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/othe/InputTextManager$OnInputTextListener;", "view", "Landroid/view/View;", "viewSet", "", "Landroid/widget/TextView;", "addView", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "Lcom/zjwh/android_wh_physicalfitness/othe/InputTextManager;", "setAlpha", "setListener", "setMain", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {

        @NotNull
        private final Activity activity;
        private boolean alpha;

        @Nullable
        private OnInputTextListener listener;

        @Nullable
        private View view;

        @NotNull
        private final List<TextView> viewSet;

        public Builder(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.activity = activity;
            this.viewSet = new ArrayList();
        }

        @NotNull
        public final Builder addView(@Nullable TextView view) {
            if (view != null) {
                this.viewSet.add(view);
            }
            return this;
        }

        @NotNull
        public final InputTextManager build() {
            if (this.view == null) {
                throw new IllegalArgumentException("are you ok?");
            }
            View view = this.view;
            Intrinsics.checkNotNull(view);
            InputTextManager inputTextManager = new InputTextManager(view, this.alpha, null);
            inputTextManager.addViews(this.viewSet);
            inputTextManager.setListener(this.listener);
            TextInputLifecycle.INSTANCE.register(this.activity, inputTextManager);
            return inputTextManager;
        }

        @NotNull
        public final Builder setAlpha(boolean alpha) {
            this.alpha = alpha;
            return this;
        }

        @NotNull
        public final Builder setListener(@Nullable OnInputTextListener listener) {
            this.listener = listener;
            return this;
        }

        @NotNull
        public final Builder setMain(@NotNull View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.view = view;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/othe/InputTextManager$Companion;", "", "()V", JsonPOJOBuilder.DEFAULT_WITH_PREFIX, "Lcom/zjwh/android_wh_physicalfitness/othe/InputTextManager$Builder;", "activity", "Landroid/app/Activity;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Builder with(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return new Builder(activity);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/othe/InputTextManager$OnInputTextListener;", "", "onInputChange", "", "manager", "Lcom/zjwh/android_wh_physicalfitness/othe/InputTextManager;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface OnInputTextListener {
        boolean onInputChange(@Nullable InputTextManager manager);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u001b\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\nH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/othe/InputTextManager$TextInputLifecycle;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "activity", "Landroid/app/Activity;", "textHelper", "Lcom/zjwh/android_wh_physicalfitness/othe/InputTextManager;", "(Landroid/app/Activity;Lcom/zjwh/android_wh_physicalfitness/othe/InputTextManager;)V", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class TextInputLifecycle implements Application.ActivityLifecycleCallbacks {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @Nullable
        private Activity activity;

        @Nullable
        private InputTextManager textHelper;

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/othe/InputTextManager$TextInputLifecycle$Companion;", "", "()V", MiPushClient.COMMAND_REGISTER, "", "activity", "Landroid/app/Activity;", "helper", "Lcom/zjwh/android_wh_physicalfitness/othe/InputTextManager;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final void register(@NotNull Activity activity, @Nullable InputTextManager helper) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                TextInputLifecycle textInputLifecycle = new TextInputLifecycle(activity, helper, null);
                if (Build.VERSION.SDK_INT >= 29) {
                    activity.registerActivityLifecycleCallbacks(textInputLifecycle);
                } else {
                    activity.getApplication().registerActivityLifecycleCallbacks(textInputLifecycle);
                }
            }

            private Companion() {
            }
        }

        public /* synthetic */ TextInputLifecycle(Activity activity, InputTextManager inputTextManager, DefaultConstructorMarker defaultConstructorMarker) {
            this(activity, inputTextManager);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@NotNull Activity activity) {
            Application application;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (this.activity != activity) {
                return;
            }
            InputTextManager inputTextManager = this.textHelper;
            if (inputTextManager != null) {
                inputTextManager.removeAllViews();
            }
            if (Build.VERSION.SDK_INT >= 29) {
                Activity activity2 = this.activity;
                if (activity2 != null) {
                    activity2.unregisterActivityLifecycleCallbacks(this);
                }
            } else {
                Activity activity3 = this.activity;
                if (activity3 != null && (application = activity3.getApplication()) != null) {
                    application.unregisterActivityLifecycleCallbacks(this);
                }
            }
            this.textHelper = null;
            this.activity = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        private TextInputLifecycle(Activity activity, InputTextManager inputTextManager) {
            this.activity = activity;
            this.textHelper = inputTextManager;
        }
    }

    public /* synthetic */ InputTextManager(View view, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, z);
    }

    public final void addViews(@NotNull List<TextView> views) {
        Intrinsics.checkNotNullParameter(views, "views");
        this.viewSet.addAll(views);
        Iterator<TextView> it = views.iterator();
        while (it.hasNext()) {
            it.next().addTextChangedListener(this);
        }
        notifyChanged();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(@Nullable Editable s) {
        notifyChanged();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(@Nullable CharSequence s, int start, int count, int after) {
    }

    public final void notifyChanged() {
        Iterator<TextView> it = this.viewSet.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual("", it.next().getText().toString())) {
                setEnabled(false);
                return;
            }
        }
        OnInputTextListener onInputTextListener = this.listener;
        if (onInputTextListener == null) {
            setEnabled(true);
        } else {
            setEnabled(onInputTextListener.onInputChange(this));
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(@Nullable CharSequence s, int start, int before, int count) {
    }

    public final void removeAllViews() {
        Iterator<TextView> it = this.viewSet.iterator();
        while (it.hasNext()) {
            it.next().removeTextChangedListener(this);
        }
        this.viewSet.clear();
    }

    public final void removeViews(@NotNull TextView... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        if (this.viewSet.isEmpty()) {
            return;
        }
        for (TextView textView : views) {
            textView.removeTextChangedListener(this);
            this.viewSet.remove(textView);
        }
        notifyChanged();
    }

    public final void setEnabled(boolean enabled) {
        if (enabled == this.view.isEnabled()) {
            return;
        }
        if (enabled) {
            this.view.setEnabled(true);
            if (this.alpha) {
                this.view.setAlpha(1.0f);
                return;
            }
            return;
        }
        this.view.setEnabled(false);
        if (this.alpha) {
            this.view.setAlpha(0.5f);
        }
    }

    public final void setListener(@Nullable OnInputTextListener listener) {
        this.listener = listener;
    }

    private InputTextManager(View view, boolean z) {
        this.viewSet = new ArrayList();
        this.view = view;
        this.alpha = z;
    }

    public final void addViews(@NotNull TextView... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        for (TextView textView : views) {
            if (!this.viewSet.contains(textView)) {
                textView.addTextChangedListener(this);
                this.viewSet.add(textView);
            }
        }
        notifyChanged();
    }
}
