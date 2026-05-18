package com.yfanads.android.custom.view;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yfanads.android.custom.view.TopPushDialog;
import com.yfanads.android.libs.utils.Util;
import com.yfanads.android.utils.AdStateManager;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class TopPushDialog extends Dialog implements Application.ActivityLifecycleCallbacks {
    private static final String TAG = "TopPushAdDialog";
    private long actualExposureTime;
    public int checkTimes;
    private int closeId;
    private OnDismissListener dismissListener;
    private ScheduledExecutorService executorService;
    private int height;
    public boolean isClickClose;
    private boolean isExposureCallbackCalled;
    private boolean isPaused;
    private boolean isShutDown;
    private boolean isSwipeToDismissEnabled;
    private int layoutId;
    public Activity mActivity;
    private View mConvertView;
    private DialogBindData mDialogBindData;
    private int mOffsetTop;
    private ScheduledFuture<?> scheduledFuture;
    private long startTime;
    private int width;

    public static class Builder {
        public int closeId;
        private final Context context;
        public boolean isClickClose;
        public int layoutId;
        public int offsetTop;
        private boolean swipeToDismiss = true;
        private int width = -1;
        private int height = -2;
        public String tag = "default";

        public Builder(Context context) {
            this.context = context;
        }

        public TopPushDialog build() {
            TopPushDialog topPushDialog = new TopPushDialog(this.context);
            topPushDialog.setLayoutId(this.layoutId);
            topPushDialog.setCloseId(this.closeId);
            topPushDialog.isClickClose(this.isClickClose);
            topPushDialog.setWidth(this.width);
            topPushDialog.setHeight(this.height);
            topPushDialog.setOffsetTop(this.offsetTop);
            topPushDialog.setSwipeToDismissEnabled(this.swipeToDismiss);
            return topPushDialog;
        }

        public Builder setClickClose(boolean z) {
            this.isClickClose = z;
            return this;
        }

        public Builder setCloseId(int i) {
            this.closeId = i;
            return this;
        }

        public Builder setLayoutId(int i) {
            this.layoutId = i;
            return this;
        }

        public Builder setOffsetTop(int i) {
            this.offsetTop = i;
            return this;
        }

        public Builder setSize(int i, int i2) {
            this.width = i;
            this.height = i2;
            return this;
        }

        public Builder setSwipeToDismiss(boolean z) {
            this.swipeToDismiss = z;
            return this;
        }

        public Builder setTag(String str) {
            this.tag = str;
            return this;
        }
    }

    public static class CustomSwipeLayout extends FrameLayout {
        private static final int SWIPE_THRESHOLD = 100;
        private Runnable dismissListener;
        private boolean isSwiping;
        private float startY;

        public CustomSwipeLayout(Context context) {
            super(context);
            this.isSwiping = false;
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.startY = motionEvent.getY();
                this.isSwiping = false;
            } else if (action == 2 && !this.isSwiping && motionEvent.getY() - this.startY < -100.0f) {
                this.isSwiping = true;
                return true;
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            Runnable runnable;
            if (!this.isSwiping) {
                return super.onTouchEvent(motionEvent);
            }
            if (motionEvent.getAction() == 1 && (runnable = this.dismissListener) != null) {
                runnable.run();
            }
            return true;
        }

        public void setSwipeDismissListener(Runnable runnable) {
            this.dismissListener = runnable;
        }
    }

    public interface DialogBindData {
        void actualExposureTime();

        void bindViewData(View view);

        ViewGroup getRootView();
    }

    public interface OnDismissListener {
        void onDismiss();
    }

    public TopPushDialog(Context context) {
        super(context, R.style.Theme.DeviceDefault.Light.NoActionBar.TranslucentDecor);
        this.isSwipeToDismissEnabled = true;
        this.width = -1;
        this.height = -2;
        this.isExposureCallbackCalled = false;
        this.isPaused = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkWithWait() {
        Activity activity = this.mActivity;
        if (activity != null) {
            if (activity.getWindow() != null && this.mActivity.getWindow().getDecorView().getVisibility() == 0) {
                new StringBuilder("checkWithWait activity is visible and show, checkTimes: ").append(this.checkTimes);
                reallyShow();
                return;
            }
            new StringBuilder("checkWithWait activity is not visible and waite, checkTimes: ").append(this.checkTimes);
            int i = this.checkTimes;
            if (i >= 10) {
                this.mActivity.getApplication().registerActivityLifecycleCallbacks(this);
            } else {
                this.checkTimes = i + 1;
                Util.MAIN_HANDLER.postDelayed(new Runnable() { // from class: wy0
                    @Override // java.lang.Runnable
                    public final void run() {
                        TopPushDialog.this.checkWithWait();
                    }
                }, 100L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissWithAnimation() {
        Util.MAIN_HANDLER.post(new Runnable() { // from class: vy0
            @Override // java.lang.Runnable
            public final void run() {
                TopPushDialog.this.lambda$dismissWithAnimation$2();
            }
        });
    }

    private void ensureExecutorService() {
        ScheduledExecutorService scheduledExecutorService = this.executorService;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            this.executorService = Executors.newSingleThreadScheduledExecutor();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismissWithAnimation$2() {
        OnDismissListener onDismissListener = this.dismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        realDismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scheduleWithFixedDelay$1() {
        try {
            DialogBindData dialogBindData = this.mDialogBindData;
            if (dialogBindData != null) {
                dialogBindData.actualExposureTime();
            }
            shutdown();
        } catch (Exception e) {
            Log.e(TAG, "Error calling actualExposureTime callback", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void realDismiss() {
        AdStateManager.getInstance().setPushAdShowing(false);
        OnDismissListener onDismissListener = this.dismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
        if (this.mDialogBindData != null) {
            this.mDialogBindData = null;
        }
        shutdown();
        Activity activity = this.mActivity;
        if (activity != null) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this);
        }
        this.mActivity = null;
    }

    private void reallyShow() {
        new StringBuilder("reallyShow isClickClose ").append(this.isClickClose);
        try {
            show();
            if (this.isClickClose) {
                this.executorService = Executors.newSingleThreadScheduledExecutor();
                startDetection();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void removeFromParent(View view) {
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleWithFixedDelay() {
        if (isShowing()) {
            if (this.isPaused) {
                this.startTime = System.currentTimeMillis();
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            long j = currentTimeMillis - this.startTime;
            if (j > 0) {
                this.actualExposureTime += j;
            }
            this.startTime = currentTimeMillis;
            if (this.actualExposureTime < 1000 || this.isExposureCallbackCalled) {
                return;
            }
            this.isExposureCallbackCalled = true;
            if (this.mDialogBindData != null) {
                Util.MAIN_HANDLER.post(new Runnable() { // from class: ty0
                    @Override // java.lang.Runnable
                    public final void run() {
                        TopPushDialog.this.lambda$scheduleWithFixedDelay$1();
                    }
                });
            }
        }
    }

    private void setupSwipeToDismiss(View view) {
        if (this.isSwipeToDismissEnabled && (view instanceof ViewGroup)) {
            CustomSwipeLayout customSwipeLayout = new CustomSwipeLayout(view.getContext());
            customSwipeLayout.setSwipeDismissListener(new Runnable() { // from class: uy0
                @Override // java.lang.Runnable
                public final void run() {
                    TopPushDialog.this.dismissWithAnimation();
                }
            });
            ViewGroup viewGroup = (ViewGroup) this.mConvertView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.mConvertView);
                customSwipeLayout.addView(this.mConvertView);
                viewGroup.addView(customSwipeLayout);
            }
        }
    }

    public TopPushDialog bindData(DialogBindData dialogBindData) {
        this.mDialogBindData = dialogBindData;
        return this;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.mConvertView == null) {
            realDismiss();
            super.dismiss();
        } else {
            Animation loadAnimation = AnimationUtils.loadAnimation(getContext(), com.yfanads.ads.libs.R.anim.slide_out_to_top_notification);
            loadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.yfanads.android.custom.view.TopPushDialog.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    TopPushDialog.this.realDismiss();
                    TopPushDialog.super.dismiss();
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
            this.mConvertView.startAnimation(loadAnimation);
        }
    }

    public void isClickClose(boolean z) {
        this.isClickClose = z;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
        if (activity == this.mActivity) {
            pauseDetection();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
        Activity activity2 = this.mActivity;
        if (activity == activity2) {
            try {
                activity2.getApplication().unregisterActivityLifecycleCallbacks(this);
                resumeDetection();
                reallyShow();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        View findViewById;
        View view;
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(49);
            window.clearFlags(2);
            window.setBackgroundDrawableResource(R.color.transparent);
            window.setFlags(32, 32);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = this.width;
            attributes.height = this.height;
            attributes.gravity = 49;
            attributes.y = this.mOffsetTop;
            window.setAttributes(attributes);
        }
        if (this.layoutId > 0) {
            View inflate = LayoutInflater.from(getContext()).inflate(this.layoutId, (ViewGroup) null);
            this.mConvertView = inflate;
            if (inflate != null) {
                DialogBindData dialogBindData = this.mDialogBindData;
                if (dialogBindData != null) {
                    ViewGroup rootView = dialogBindData.getRootView();
                    if (rootView != null) {
                        removeFromParent(this.mConvertView);
                        ViewGroup.LayoutParams layoutParams = this.mConvertView.getLayoutParams();
                        rootView.addView(this.mConvertView);
                        if (layoutParams != null) {
                            this.mConvertView.setLayoutParams(layoutParams);
                        }
                        this.mDialogBindData.bindViewData(rootView);
                        view = rootView;
                    } else {
                        this.mDialogBindData.bindViewData(this.mConvertView);
                        view = this.mConvertView;
                    }
                    setContentView(view);
                }
                setupSwipeToDismiss(this.mConvertView);
                int i = this.closeId;
                if (i <= 0 || (findViewById = this.mConvertView.findViewById(i)) == null) {
                    return;
                }
                findViewById.setOnClickListener(new View.OnClickListener() { // from class: xy0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TopPushDialog.this.lambda$onCreate$0(view2);
                    }
                });
            }
        }
    }

    public void pauseDetection() {
        if (!this.isClickClose || this.isShutDown) {
            return;
        }
        this.isPaused = true;
        ScheduledFuture<?> scheduledFuture = this.scheduledFuture;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            return;
        }
        this.scheduledFuture.cancel(false);
        this.scheduledFuture = null;
    }

    public void resumeDetection() {
        if (!this.isClickClose || this.isShutDown) {
            return;
        }
        this.isPaused = false;
        ScheduledFuture<?> scheduledFuture = this.scheduledFuture;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            startDetection();
        }
        ensureExecutorService();
        startDetection();
    }

    public void setCloseId(int i) {
        this.closeId = i;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setLayoutId(int i) {
        this.layoutId = i;
    }

    public void setOffsetTop(int i) {
        this.mOffsetTop = i;
    }

    public void setOnDismissListener(OnDismissListener onDismissListener) {
        this.dismissListener = onDismissListener;
    }

    public void setSwipeToDismissEnabled(boolean z) {
        this.isSwipeToDismissEnabled = z;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    @Override // android.app.Dialog
    public void show() {
        AdStateManager.getInstance().setPushAdShowing(true);
        super.show();
        if (this.mConvertView != null) {
            this.mConvertView.startAnimation(AnimationUtils.loadAnimation(getContext(), com.yfanads.ads.libs.R.anim.slide_in_from_top_notification));
        }
    }

    public void shutdown() {
        ScheduledExecutorService scheduledExecutorService;
        try {
            this.isExposureCallbackCalled = true;
            this.isPaused = true;
            ScheduledFuture<?> scheduledFuture = this.scheduledFuture;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
                this.scheduledFuture = null;
            }
            if (this.isClickClose && (scheduledExecutorService = this.executorService) != null) {
                scheduledExecutorService.shutdownNow();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.isShutDown = true;
    }

    public void startDetection() {
        ScheduledFuture<?> scheduledFuture = this.scheduledFuture;
        if (scheduledFuture == null || scheduledFuture.isCancelled()) {
            ScheduledExecutorService scheduledExecutorService = this.executorService;
            if (scheduledExecutorService != null) {
                this.scheduledFuture = scheduledExecutorService.scheduleWithFixedDelay(new Runnable() { // from class: yy0
                    @Override // java.lang.Runnable
                    public final void run() {
                        TopPushDialog.this.scheduleWithFixedDelay();
                    }
                }, 0L, 100L, TimeUnit.MILLISECONDS);
            }
            this.startTime = System.currentTimeMillis();
            this.isPaused = false;
        }
    }

    public TopPushDialog(Context context, int i) {
        super(context, i);
        this.isSwipeToDismissEnabled = true;
        this.width = -1;
        this.height = -2;
        this.isExposureCallbackCalled = false;
        this.isPaused = false;
    }

    public void show(Activity activity) {
        this.mActivity = activity;
        checkWithWait();
    }
}
