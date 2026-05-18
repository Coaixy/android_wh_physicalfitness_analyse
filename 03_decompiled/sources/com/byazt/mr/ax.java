package com.byazt.mr;

import android.graphics.Bitmap;
import android.widget.ImageView;
import java.util.concurrent.ExecutorService;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public interface ax {
    ax cache(ix ixVar);

    ax cacheDir(String str);

    ax config(Bitmap.Config config);

    ax converter(m mVar);

    ax from(String str);

    ax headers(boolean z);

    ax height(int i);

    ax key(String str);

    ax loadSetp(g gVar);

    ax maxHeight(int i);

    ax maxWidth(int i);

    ax requestTime(boolean z);

    ax runIn(ExecutorService executorService);

    ax scaleType(ImageView.ScaleType scaleType);

    ax sync(boolean z);

    sl to(ImageView imageView);

    sl to(x xVar);

    sl to(x xVar, int i);

    ax track(z zVar);

    ax type(int i);

    ax width(int i);
}
