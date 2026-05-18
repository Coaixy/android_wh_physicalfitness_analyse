package com.yfanads.android.utils.log.writer;

import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class Writer {
    public abstract void appendLog(String str);

    public abstract boolean close();

    public abstract File getOpenedFile();

    public abstract String getOpenedFileName();

    public abstract boolean isOpened();

    public abstract boolean open(File file);
}
