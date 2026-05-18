package com.zjwh.android_wh_physicalfitness.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.view.View;
import com.zjwh.android_wh_physicalfitness.R;
import java.util.ArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class StarView extends View {
    public static final int MAX_NUM = 30;
    ValueAnimator animator;
    private Context context;
    Matrix matrix;
    int[] picRes;
    long prevTime;
    private int starNums;
    ArrayList<Star> stars;
    long startTime;

    public StarView(Context context) {
        super(context);
        this.starNums = 0;
        this.stars = new ArrayList<>();
        this.matrix = new Matrix();
        this.picRes = new int[]{R.drawable.gift_1, R.drawable.gift_2, R.drawable.gift_3, R.drawable.gift_4, R.drawable.gift_5, R.drawable.gift_6, R.drawable.gift_7, R.drawable.gift_8};
        this.context = context;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.animator = ofFloat;
        ofFloat.setRepeatCount(-1);
        this.animator.setDuration(500L);
        this.animator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.zjwh.android_wh_physicalfitness.view.StarView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator arg0) {
                float f = (r0 - r6.prevTime) / 1000.0f;
                StarView.this.prevTime = System.currentTimeMillis();
                for (int i = 0; i < StarView.this.starNums; i++) {
                    Star star = StarView.this.stars.get(i);
                    float f2 = star.y + (star.speed * f);
                    star.y = f2;
                    if (f2 > StarView.this.getHeight()) {
                        star.y = 0 - star.height;
                    }
                    star.rotation += star.rotationSpeed * f;
                }
                StarView.this.invalidate();
            }
        });
    }

    public void addStars(int quantity) {
        if (this.starNums <= 30) {
            for (int i = 0; i < quantity; i++) {
                ArrayList<Star> arrayList = this.stars;
                float width = getWidth();
                int[] iArr = this.picRes;
                arrayList.add(Star.createStar(width, iArr[i % iArr.length], this.context));
            }
            this.starNums += quantity;
        }
    }

    public int getStarNums() {
        return this.starNums;
    }

    public boolean isRunning() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator == null) {
            return false;
        }
        return valueAnimator.isRunning();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        for (int i = 0; i < this.starNums; i++) {
            Star star = this.stars.get(i);
            this.matrix.setTranslate((-star.width) / 2, (-star.height) / 2);
            this.matrix.postRotate(star.rotation);
            this.matrix.postTranslate((star.width / 2) + star.x, (star.height / 2) + star.y);
            canvas.drawBitmap(star.bitmap, this.matrix, null);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.stars.clear();
        this.starNums = 0;
        addStars(0);
        this.animator.cancel();
        long currentTimeMillis = System.currentTimeMillis();
        this.startTime = currentTimeMillis;
        this.prevTime = currentTimeMillis;
        this.animator.start();
    }

    public void pause() {
        if (this.animator.isRunning()) {
            this.animator.cancel();
        }
    }

    public void start() {
        long currentTimeMillis = System.currentTimeMillis();
        this.startTime = currentTimeMillis;
        this.prevTime = currentTimeMillis;
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            return;
        }
        this.animator.start();
    }

    public void stop() {
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            if (valueAnimator.isRunning()) {
                this.animator.cancel();
            }
            this.animator.removeAllUpdateListeners();
            this.animator = null;
        }
    }
}
