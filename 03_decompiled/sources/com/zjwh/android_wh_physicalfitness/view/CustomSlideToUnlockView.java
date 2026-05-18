package com.zjwh.android_wh_physicalfitness.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.github.florent37.viewanimator.AnimationListener;
import com.github.florent37.viewanimator.ViewAnimator;
import com.nineoldandroids.view.ViewHelper;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.utils.AppExtendKt;
import com.zjwh.android_wh_physicalfitness.utils.log.Log;
import com.zjwh.android_wh_physicalfitness.view.CustomSlideToUnlockView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class CustomSlideToUnlockView extends RelativeLayout {
    private static final long DEAFULT_DURATIN_LONG = 200;
    private static final long DEAFULT_DURATIN_SHORT = 100;
    private static int DISTANCE_LIMIT = 600;
    private static final boolean LOG = true;
    private static final String TAG = "CustomSlideToUnlockView";
    private static float THRESHOLD = 0.6f;
    private ImageView iv_slide;
    private int mActionDownX;
    private CallBack mCallBack;
    protected Context mContext;
    private int mInitialSlideMargin;
    private boolean mIsUnLocked;
    private int mLastX;
    private int mMaxSlideDistance;
    private int mSlidedDistance;
    private RelativeLayout rl_root;
    private RelativeLayout rl_slide;
    private int slideImageViewResId;
    private int slideImageViewResIdAfter;
    private int slideImageViewWidth;
    private int textColorResId;
    private String textHint;
    private int textSize;
    private TextView tv_hint;
    private int viewBackgroundResId;

    public interface CallBack {
        void onSlide(int distance);

        void onUnlocked();
    }

    public CustomSlideToUnlockView(Context mContext) {
        super(mContext);
        this.mContext = mContext;
        initView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void calculateMaxSlideDistance() {
        int width = this.rl_slide.getWidth();
        int width2 = this.iv_slide.getWidth();
        this.mMaxSlideDistance = (width - width2) - (this.rl_slide.getPaddingLeft() + this.rl_slide.getPaddingRight());
        this.mInitialSlideMargin = ((ViewGroup.MarginLayoutParams) this.rl_slide.getLayoutParams()).leftMargin;
        logI(TAG, "容器宽度: " + width + ", 滑块宽度: " + width2 + ", 最大滑动距离: " + this.mMaxSlideDistance);
    }

    private void init(TypedArray mTypedArray) {
        this.slideImageViewWidth = (int) mTypedArray.getDimension(R.styleable.SlideToUnlockView_slideImageViewWidth, AppExtendKt.getDp(50));
        this.slideImageViewResId = mTypedArray.getResourceId(R.styleable.SlideToUnlockView_slideImageViewResId, -1);
        this.slideImageViewResIdAfter = mTypedArray.getResourceId(R.styleable.SlideToUnlockView_slideImageViewResIdAfter, R.drawable.run_lock_icon);
        this.viewBackgroundResId = mTypedArray.getResourceId(R.styleable.SlideToUnlockView_viewBackgroundResId, -1);
        this.textHint = mTypedArray.getString(R.styleable.SlideToUnlockView_textHint);
        this.textSize = mTypedArray.getInteger(R.styleable.SlideToUnlockView_textSize, 7);
        this.textColorResId = mTypedArray.getColor(R.styleable.SlideToUnlockView_textColorResId, getResources().getColor(android.R.color.white));
        THRESHOLD = mTypedArray.getFloat(R.styleable.SlideToUnlockView_slideThreshold, 0.5f);
        mTypedArray.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$scrollToRight$0() {
        logI(TAG, "scrollToRight动画结束, 滑块位置:" + ViewHelper.getTranslationX(this.iv_slide));
        this.mSlidedDistance = this.mMaxSlideDistance;
        this.tv_hint.setAlpha(0.0f);
        this.mIsUnLocked = true;
        int i = this.slideImageViewResIdAfter;
        if (i > 0) {
            this.iv_slide.setImageResource(i);
        }
        CallBack callBack = this.mCallBack;
        if (callBack != null) {
            callBack.onUnlocked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logI(String tag, String content) {
        Log.i(tag, content);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetTextViewAlpha(int distance) {
        if (this.mMaxSlideDistance <= 0) {
            return;
        }
        if (Math.abs(distance) >= this.mMaxSlideDistance) {
            this.tv_hint.setAlpha(0.0f);
        } else {
            this.tv_hint.setAlpha(1.0f - ((Math.abs(distance) * 1.0f) / this.mMaxSlideDistance));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollToLeft() {
        logI(TAG, "scrollToLeft, 当前滑块位置：" + ViewHelper.getTranslationX(this.iv_slide));
        ViewAnimator.animate(this.iv_slide).translationX(ViewHelper.getTranslationX(this.iv_slide), 0.0f).interpolator(new AccelerateInterpolator()).duration(200L).onStop(new AnimationListener.Stop() { // from class: com.zjwh.android_wh_physicalfitness.view.CustomSlideToUnlockView.3
            @Override // com.github.florent37.viewanimator.AnimationListener.Stop
            public void onStop() {
                CustomSlideToUnlockView.this.logI(CustomSlideToUnlockView.TAG, "scrollToLeft动画结束, 滑块位置:" + ViewHelper.getTranslationX(CustomSlideToUnlockView.this.iv_slide));
                CustomSlideToUnlockView.this.mSlidedDistance = 0;
                CustomSlideToUnlockView.this.tv_hint.setAlpha(1.0f);
                CustomSlideToUnlockView.this.mIsUnLocked = false;
                if (CustomSlideToUnlockView.this.mCallBack != null) {
                    CustomSlideToUnlockView.this.mCallBack.onSlide(CustomSlideToUnlockView.this.mSlidedDistance);
                }
                CustomSlideToUnlockView.this.setImageDefault();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scrollToRight() {
        logI(TAG, "scrollToRight, 当前滑块位置：" + ViewHelper.getTranslationX(this.iv_slide));
        ViewAnimator.animate(this.iv_slide).translationX(ViewHelper.getTranslationX(this.iv_slide), (float) this.mMaxSlideDistance).interpolator(new AccelerateInterpolator()).duration(100L).onStop(new AnimationListener.Stop() { // from class: sa
            @Override // com.github.florent37.viewanimator.AnimationListener.Stop
            public final void onStop() {
                CustomSlideToUnlockView.this.lambda$scrollToRight$0();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImageDefault() {
        int i = this.slideImageViewResId;
        if (i > 0) {
            this.iv_slide.setImageResource(i);
        }
    }

    public CallBack getmCallBack() {
        return this.mCallBack;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void initView() {
        LayoutInflater.from(this.mContext).inflate(R.layout.layout_view_slide_to_unlock, (ViewGroup) this, true);
        this.rl_root = (RelativeLayout) findViewById(R.id.rl_root);
        this.rl_slide = (RelativeLayout) findViewById(R.id.rl_slide);
        this.iv_slide = (ImageView) findViewById(R.id.iv_slide);
        this.tv_hint = (TextView) findViewById(R.id.tv_hint);
        setImageDefault();
        int i = this.viewBackgroundResId;
        if (i > 0) {
            this.rl_slide.setBackgroundResource(i);
        }
        post(new Runnable() { // from class: com.zjwh.android_wh_physicalfitness.view.CustomSlideToUnlockView.1
            @Override // java.lang.Runnable
            public void run() {
                CustomSlideToUnlockView.this.calculateMaxSlideDistance();
            }
        });
        this.iv_slide.setOnTouchListener(new View.OnTouchListener() { // from class: com.zjwh.android_wh_physicalfitness.view.CustomSlideToUnlockView.2
            /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
            
                if (r6 != 3) goto L28;
             */
            @Override // android.view.View.OnTouchListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
                /*
                    Method dump skipped, instructions count: 335
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.view.CustomSlideToUnlockView.AnonymousClass2.onTouch(android.view.View, android.view.MotionEvent):boolean");
            }
        });
    }

    public void resetView() {
        this.mIsUnLocked = false;
        this.mSlidedDistance = 0;
        setImageDefault();
        ViewHelper.setTranslationX(this.iv_slide, 0.0f);
        this.tv_hint.setAlpha(1.0f);
        CallBack callBack = this.mCallBack;
        if (callBack != null) {
            callBack.onSlide(0);
        }
    }

    public void setmCallBack(CallBack mCallBack) {
        this.mCallBack = mCallBack;
    }

    public CustomSlideToUnlockView(Context mContext, AttributeSet attrs) {
        super(mContext, attrs);
        this.mContext = mContext;
        init(mContext.obtainStyledAttributes(attrs, R.styleable.SlideToUnlockView));
        initView();
    }

    public CustomSlideToUnlockView(Context mContext, AttributeSet attrs, int defStyleAttr) {
        super(mContext, attrs, defStyleAttr);
        this.mContext = mContext;
        init(mContext.obtainStyledAttributes(attrs, R.styleable.SlideToUnlockView));
        initView();
    }
}
