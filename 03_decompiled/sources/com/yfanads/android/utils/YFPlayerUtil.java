package com.yfanads.android.utils;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class YFPlayerUtil {
    public static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());
    public static final ExecutorService EXECUTOR = Executors.newScheduledThreadPool(4);
}
