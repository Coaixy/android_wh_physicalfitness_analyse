package com.hihonor.adsdk.base.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class BaseItemDecoration extends RecyclerView.ItemDecoration {
    private final Paint hnadsa;
    private final int hnadsb;
    private int hnadsc;
    private float hnadsd;

    public BaseItemDecoration(int i) {
        this.hnadsc = 855638016;
        this.hnadsd = 1.0f;
        this.hnadsa = new Paint();
        this.hnadsb = i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        super.getItemOffsets(rect, view, recyclerView, state);
        rect.set(0, 0, 1, 1);
    }

    public void hnadsa(float f) {
        this.hnadsd = f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void onDrawOver(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
        super.onDrawOver(canvas, recyclerView, state);
        int childCount = recyclerView.getChildCount();
        int i = 0;
        while (true) {
            int i2 = 1;
            if (i >= childCount - 1) {
                return;
            }
            View childAt = recyclerView.getChildAt(i);
            childAt.getLocationOnScreen(new int[2]);
            int i3 = (int) this.hnadsd;
            if (i3 > 0) {
                i2 = i3;
            }
            int left = childAt.getLeft() + i2 + this.hnadsb;
            int bottom = childAt.getBottom();
            int right = (childAt.getRight() + i2) - this.hnadsb;
            int bottom2 = childAt.getBottom() + i2;
            this.hnadsa.setStyle(Paint.Style.STROKE);
            this.hnadsa.setStrokeWidth(this.hnadsd);
            this.hnadsa.setColor(this.hnadsc);
            canvas.drawRect(left, bottom, right, bottom2, this.hnadsa);
            i++;
        }
    }

    public BaseItemDecoration(int i, int i2) {
        this.hnadsd = 1.0f;
        this.hnadsb = i;
        this.hnadsc = i2;
        this.hnadsa = new Paint();
    }

    public BaseItemDecoration(int i, float f) {
        this.hnadsc = 855638016;
        this.hnadsd = 1.0f;
        this.hnadsa = new Paint();
        this.hnadsb = i;
        this.hnadsd = f;
    }
}
