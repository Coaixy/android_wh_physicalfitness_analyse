package com.zjwh.android_wh_physicalfitness.view.refresh;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.scwang.smart.refresh.layout.api.RefreshFooter;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.view.refresh.RefreshFootView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000fH\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/view/refresh/RefreshFootView;", "Lcom/scwang/smart/refresh/layout/simple/SimpleComponent;", "Lcom/scwang/smart/refresh/layout/api/RefreshFooter;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "progressView", "Lcom/zjwh/android_wh_physicalfitness/view/refresh/MyProgressView;", "tvStatus", "Landroid/widget/TextView;", "onFinish", "", "refreshLayout", "Lcom/scwang/smart/refresh/layout/api/RefreshLayout;", "success", "", "onStateChanged", "", "oldState", "Lcom/scwang/smart/refresh/layout/constant/RefreshState;", "newState", "setNoMoreData", "noMoreData", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRefreshFootView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RefreshFootView.kt\ncom/zjwh/android_wh_physicalfitness/view/refresh/RefreshFootView\n+ 2 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,76:1\n470#2:77\n*S KotlinDebug\n*F\n+ 1 RefreshFootView.kt\ncom/zjwh/android_wh_physicalfitness/view/refresh/RefreshFootView\n*L\n25#1:77\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class RefreshFootView extends SimpleComponent implements RefreshFooter {

    @Nullable
    private MyProgressView progressView;

    @Nullable
    private TextView tvStatus;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RefreshState.values().length];
            try {
                iArr[RefreshState.LoadFinish.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RefreshState.Loading.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RefreshState.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RefreshFootView(@NotNull Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View inflate = LayoutInflater.from(context).inflate(R.layout.layout_refresh_loading_view, this);
        this.progressView = (MyProgressView) inflate.findViewById(R.id.progress);
        this.tvStatus = (TextView) inflate.findViewById(R.id.tv_statue);
        MyProgressView myProgressView = this.progressView;
        if (myProgressView != null) {
            myProgressView.setProcessColor(Color.parseColor("#000000"));
            myProgressView.setProcessStrokeWidth(AppExtendKt.getDp(3));
            myProgressView.setAnimatorSpeed(1.0f);
            myProgressView.setAnimatorAngleSpeed(2.0f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFinish$lambda$2(RefreshFootView this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        TextView textView = this$0.tvStatus;
        if (textView != null) {
            textView.setVisibility(8);
        }
        MyProgressView myProgressView = this$0.progressView;
        if (myProgressView == null) {
            return;
        }
        myProgressView.setVisibility(0);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshComponent
    public int onFinish(@NotNull RefreshLayout refreshLayout, boolean success) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        if (success) {
            return super.onFinish(refreshLayout, success);
        }
        MyProgressView myProgressView = this.progressView;
        if (myProgressView != null) {
            myProgressView.setVisibility(8);
        }
        TextView textView = this.tvStatus;
        if (textView != null) {
            textView.setText("加载失败");
            textView.setVisibility(0);
        }
        TextView textView2 = this.tvStatus;
        if (textView2 == null) {
            return 1000;
        }
        textView2.postDelayed(new Runnable() { // from class: do0
            @Override // java.lang.Runnable
            public final void run() {
                RefreshFootView.onFinish$lambda$2(RefreshFootView.this);
            }
        }, 1000L);
        return 1000;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.listener.OnStateChangedListener
    public void onStateChanged(@NotNull RefreshLayout refreshLayout, @NotNull RefreshState oldState, @NotNull RefreshState newState) {
        MyProgressView myProgressView;
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        int i = WhenMappings.$EnumSwitchMapping$0[newState.ordinal()];
        if (i == 1) {
            MyProgressView myProgressView2 = this.progressView;
            if (myProgressView2 != null) {
                myProgressView2.isShow(false);
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == 3 && (myProgressView = this.progressView) != null) {
                myProgressView.reset();
                return;
            }
            return;
        }
        MyProgressView myProgressView3 = this.progressView;
        if (myProgressView3 != null) {
            myProgressView3.isShow(true);
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, com.scwang.smart.refresh.layout.api.RefreshFooter
    public boolean setNoMoreData(boolean noMoreData) {
        if (!noMoreData) {
            TextView textView = this.tvStatus;
            if (textView != null) {
                textView.setVisibility(8);
            }
            MyProgressView myProgressView = this.progressView;
            if (myProgressView == null) {
                return true;
            }
            myProgressView.setVisibility(0);
            return true;
        }
        MyProgressView myProgressView2 = this.progressView;
        if (myProgressView2 != null) {
            myProgressView2.setVisibility(8);
        }
        TextView textView2 = this.tvStatus;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = this.tvStatus;
        if (textView3 == null) {
            return true;
        }
        textView3.setText("- 你碰到我的底线了哦！-");
        return true;
    }
}
