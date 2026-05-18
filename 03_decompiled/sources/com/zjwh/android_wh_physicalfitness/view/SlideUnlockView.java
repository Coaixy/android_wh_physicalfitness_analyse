package com.zjwh.android_wh_physicalfitness.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.zjwh.android_wh_physicalfitness.R;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SlideUnlockView extends View {
    public static final int STATE_LOCK = 1;
    public static final int STATE_MOVING = 3;
    public static final int STATE_UNLOCK = 2;
    private static final String TAG = "SlideUnlockView";
    private int blockBackgroundWidth;
    private int blockHeight;
    private int blockWidth;
    public int currentState;
    private boolean downOnBlock;
    Handler handler;
    private OnUnLockListener onUnLockListener;
    private Bitmap slideUnlockBlock;
    private float x;
    private float y;

    public interface OnUnLockListener {
        void move(float x);

        void setUnLocked(boolean lock);
    }

    public SlideUnlockView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.handler = new Handler(Looper.getMainLooper()) { // from class: com.zjwh.android_wh_physicalfitness.view.SlideUnlockView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                if (msg.what == 0) {
                    if (SlideUnlockView.this.x > 0.0f) {
                        SlideUnlockView.this.x -= (SlideUnlockView.this.blockBackgroundWidth * 1.0f) / 50.0f;
                        SlideUnlockView.this.postInvalidate();
                        SlideUnlockView.this.handler.sendEmptyMessageDelayed(0, 10L);
                    } else {
                        SlideUnlockView.this.handler.removeCallbacksAndMessages(null);
                        SlideUnlockView.this.currentState = 1;
                    }
                    if (SlideUnlockView.this.onUnLockListener != null) {
                        SlideUnlockView.this.onUnLockListener.move(SlideUnlockView.this.x);
                    }
                }
            }
        };
        this.currentState = 2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.SlideUnlockView);
        setSlideUnlockBlock(obtainStyledAttributes.getResourceId(R.styleable.SlideUnlockView_slideUnlockBlockResource, R.drawable.run_lock_icon));
        obtainStyledAttributes.recycle();
        postInvalidate();
    }

    public boolean isDownOnBlock(float x1, float x2, float y1, float y2) {
        float f = x1 - x2;
        float f2 = y1 - y2;
        return Math.sqrt((double) ((Math.abs(f) * Math.abs(f)) + (Math.abs(f2) * Math.abs(f2)))) <= ((double) (this.blockWidth >> 1));
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float height = (getHeight() - this.blockHeight) / 2.0f;
        int i = this.currentState;
        if (i == 1) {
            canvas.drawBitmap(this.slideUnlockBlock, 0.0f, height, (Paint) null);
            return;
        }
        if (i == 2) {
            canvas.drawBitmap(this.slideUnlockBlock, this.blockBackgroundWidth - this.blockWidth, height, (Paint) null);
        } else {
            if (i != 3) {
                return;
            }
            float f = this.x;
            if (f < 0.0f) {
                this.x = 0.0f;
            } else {
                int i2 = this.blockBackgroundWidth;
                int i3 = this.blockWidth;
                if (f > i2 - i3) {
                    this.x = i2 - i3;
                }
            }
            canvas.drawBitmap(this.slideUnlockBlock, this.x, height, (Paint) null);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        super.onLayout(changed, left, top2, right, bottom);
        this.blockBackgroundWidth = getWidth();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && this.downOnBlock) {
                    this.x = event.getX();
                    this.y = event.getY();
                    this.currentState = 3;
                    OnUnLockListener onUnLockListener = this.onUnLockListener;
                    if (onUnLockListener != null) {
                        onUnLockListener.move(this.x);
                    }
                    postInvalidate();
                }
            } else if (this.currentState == 3) {
                if (this.x < ((this.blockBackgroundWidth - this.blockWidth) >> 1)) {
                    this.handler.sendEmptyMessageDelayed(0, 10L);
                    OnUnLockListener onUnLockListener2 = this.onUnLockListener;
                    if (onUnLockListener2 != null) {
                        onUnLockListener2.setUnLocked(false);
                    }
                } else {
                    this.currentState = 2;
                    OnUnLockListener onUnLockListener3 = this.onUnLockListener;
                    if (onUnLockListener3 != null) {
                        onUnLockListener3.setUnLocked(true);
                    }
                }
                this.downOnBlock = false;
                postInvalidate();
            }
        } else if (this.currentState != 3) {
            this.x = event.getX();
            float y = event.getY();
            this.y = y;
            this.downOnBlock = isDownOnBlock((this.blockWidth * 1.0f) / 2.0f, this.x, (this.blockHeight * 1.0f) / 2.0f, y);
            postInvalidate();
        }
        return true;
    }

    public void reset() {
        this.currentState = 1;
        postInvalidate();
    }

    public void setOnUnLockListener(OnUnLockListener onUnLockListener) {
        this.onUnLockListener = onUnLockListener;
    }

    public void setSlideUnlockBlock(int slideUnlockBlockResource) {
        Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), slideUnlockBlockResource);
        this.slideUnlockBlock = decodeResource;
        this.blockWidth = decodeResource.getWidth();
        this.blockHeight = this.slideUnlockBlock.getHeight();
    }

    public SlideUnlockView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public SlideUnlockView(Context context) {
        this(context, null);
    }
}
