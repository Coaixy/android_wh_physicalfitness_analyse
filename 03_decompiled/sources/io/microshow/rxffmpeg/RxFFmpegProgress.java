package io.microshow.rxffmpeg;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class RxFFmpegProgress {
    public int progress;
    public long progressTime;
    public int state;

    public RxFFmpegProgress(int i, int i2, long j) {
        this.state = i;
        this.progress = i2;
        this.progressTime = j;
    }

    public RxFFmpegProgress(int i) {
        this(i, 0, 0L);
    }
}
