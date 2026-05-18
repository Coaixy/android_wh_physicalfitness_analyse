package io.flutter.embedding.android;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.Window;
import android.view.WindowInsets;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import io.flutter.embedding.engine.renderer.FlutterRenderer;
import io.flutter.util.ViewUtils;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class FlutterViewDelegate {
    @RequiresApi(api = 35)
    public List<Rect> getCaptionBarInsets(Context context) {
        int captionBar;
        WindowInsets windowInsets = getWindowInsets(context);
        if (windowInsets == null) {
            return Collections.emptyList();
        }
        captionBar = WindowInsets.Type.captionBar();
        return windowInsets.getBoundingRects(captionBar);
    }

    @RequiresApi(api = 23)
    @VisibleForTesting
    public WindowInsets getWindowInsets(Context context) {
        Window window;
        Activity activity = ViewUtils.getActivity(context);
        if (activity == null || (window = activity.getWindow()) == null) {
            return null;
        }
        return window.getDecorView().getRootWindowInsets();
    }

    @RequiresApi(api = 35)
    public void growViewportMetricsToCaptionBar(Context context, FlutterRenderer.ViewportMetrics viewportMetrics) {
        List<Rect> captionBarInsets = getCaptionBarInsets(context);
        int i = viewportMetrics.viewPaddingTop;
        Iterator<Rect> it = captionBarInsets.iterator();
        while (it.hasNext()) {
            i = Math.max(i, it.next().bottom);
        }
        viewportMetrics.viewPaddingTop = i;
    }
}
