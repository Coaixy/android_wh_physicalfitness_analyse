package com.kwad.components.core.t;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class l {
    private static final WeakHashMap<a, ViewTreeObserver.OnGlobalLayoutListener> ali = new WeakHashMap<>();

    public interface a {
        void bp(int i);

        void vb();
    }

    public static void a(@NonNull Window window, @NonNull final a aVar) {
        WeakHashMap<a, ViewTreeObserver.OnGlobalLayoutListener> weakHashMap = ali;
        if (weakHashMap.get(aVar) != null) {
            return;
        }
        final View decorView = window.getDecorView();
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.kwad.components.core.t.l.1
            private int Wa;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Rect rect = new Rect();
                decorView.getWindowVisibleDisplayFrame(rect);
                int height = rect.height();
                int i = this.Wa;
                if (i == 0) {
                    this.Wa = height;
                    return;
                }
                if (i == height) {
                    return;
                }
                int height2 = decorView.getHeight() / 4;
                int i2 = this.Wa;
                if (i2 - height > height2) {
                    aVar.bp(i2 - height);
                    this.Wa = height;
                } else if (height - i2 > height2) {
                    aVar.vb();
                    this.Wa = height;
                }
            }
        };
        decorView.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        weakHashMap.put(aVar, onGlobalLayoutListener);
    }

    public static void b(@NonNull Window window, @NonNull a aVar) {
        window.getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(ali.remove(aVar));
    }
}
