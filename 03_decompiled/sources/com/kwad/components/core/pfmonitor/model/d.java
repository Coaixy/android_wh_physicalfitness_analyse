package com.kwad.components.core.pfmonitor.model;

import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    private final boolean ahS;
    private final File file;
    private final String fileName;
    private final String filePath;
    private final long size;

    public d(File file, long j, boolean z) {
        this.file = file;
        this.size = j;
        this.ahS = z;
        this.fileName = file.getName();
        this.filePath = file.getAbsolutePath();
    }

    public final File getFile() {
        return this.file;
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final boolean isDirectory() {
        return this.ahS;
    }

    public final String toString() {
        return String.format("%s%s - %s", this.ahS ? "[DIR] " : "[FILE] ", this.filePath, com.kwad.components.core.pfmonitor.d.M(this.size));
    }
}
