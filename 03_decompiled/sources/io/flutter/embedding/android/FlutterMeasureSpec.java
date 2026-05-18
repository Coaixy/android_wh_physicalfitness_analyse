package io.flutter.embedding.android;

import android.view.View;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
class FlutterMeasureSpec {

    public interface MeasureCallback {
        void onMeasure(int i, int i2);
    }

    public static void onMeasure(int i, int i2, MeasureCallback measureCallback) {
        int mode = View.MeasureSpec.getMode(i);
        measureCallback.onMeasure(Math.max(View.MeasureSpec.getSize(i), mode == 0 ? 1 : 0), Math.max(View.MeasureSpec.getSize(i2), View.MeasureSpec.getMode(i2) == 0 ? 1 : 0));
    }
}
