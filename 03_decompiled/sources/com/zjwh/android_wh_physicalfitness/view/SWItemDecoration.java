package com.zjwh.android_wh_physicalfitness.view;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SWItemDecoration extends RecyclerView.ItemDecoration {
    private int bottom;
    private int left;
    private int right;

    /* renamed from: top, reason: collision with root package name */
    private int f12600top;

    public SWItemDecoration(int left, int top2, int right, int bottom) {
        this.left = left;
        this.f12600top = top2;
        this.right = right;
        this.bottom = bottom;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        outRect.set(this.left, this.f12600top, this.right, this.bottom);
    }
}
