package com.byazt.us;

import android.graphics.SurfaceTexture;
import android.util.SparseArray;
import android.view.SurfaceHolder;
import com.byazt.us.lg;
import com.byazt.zx.ATSKeep;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 176, 98})
@ATSKeep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class v implements lg, Function {
    public lg ix;
    public Function st;

    public v(lg lgVar) {
        this.ix = lgVar;
    }

    @Override // com.byazt.us.lg
    public void addIVideoPlayerCallback(lg.st stVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 32);
        if (stVar != null) {
            stVar = new m(stVar);
        }
        sparseArray.put(1, stVar);
        this.st.apply(sparseArray);
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                Object obj2 = sparseArray.get(1);
                if (obj2 != null) {
                    obj2 = new e((Function) obj2);
                }
                this.ix.setDataSource((ek) obj2);
                return null;
            case 2:
                this.ix.setQuietPlay(((Boolean) sparseArray.get(1)).booleanValue());
                return null;
            case 3:
                this.ix.setSeekMode(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 4:
                this.ix.start(((Boolean) sparseArray.get(1)).booleanValue(), ((Long) sparseArray.get(2)).longValue(), ((Boolean) sparseArray.get(3)).booleanValue());
                return null;
            case 5:
                this.ix.restart();
                return null;
            case 6:
                this.ix.play();
                return null;
            case 7:
                this.ix.pause();
                return null;
            case 8:
                this.ix.stop();
                return null;
            case 9:
                this.ix.reset();
                return null;
            case 10:
                this.ix.release();
                return null;
            case 11:
                this.ix.seekTo(((Long) sparseArray.get(1)).longValue());
                return null;
            case 12:
                return Boolean.valueOf(this.ix.isFirstFrameSuccess());
            case 13:
                this.ix.setSurfaceValid(((Boolean) sparseArray.get(1)).booleanValue());
                return null;
            case 14:
                this.ix.setDisplay((SurfaceHolder) sparseArray.get(1));
                return null;
            case 15:
                return this.ix.getSurfaceHolder();
            case 16:
                this.ix.setSurface((SurfaceTexture) sparseArray.get(1));
                return null;
            case 17:
                return this.ix.getSurfaceTexture();
            case 18:
                return Boolean.valueOf(this.ix.isCompleted());
            case 19:
                return Boolean.valueOf(this.ix.isPrepared());
            case 20:
                return Boolean.valueOf(this.ix.isStarted());
            case 21:
                return Integer.valueOf(this.ix.getVideoWidth());
            case 22:
                return Integer.valueOf(this.ix.getVideoHeight());
            case 23:
                return Boolean.valueOf(this.ix.isPlaying());
            case 24:
                return Boolean.valueOf(this.ix.isPaused());
            case 25:
                return Boolean.valueOf(this.ix.isReleased());
            case 26:
                return Long.valueOf(this.ix.getTotalBufferTime());
            case 27:
                return Integer.valueOf(this.ix.getBufferCount());
            case 28:
                return Long.valueOf(this.ix.getVideoDuration());
            case 29:
                return Long.valueOf(this.ix.getCurrentPosition());
            case 30:
                this.ix.setLoop(((Boolean) sparseArray.get(1)).booleanValue());
                return null;
            case 31:
                return Boolean.valueOf(this.ix.isLooping());
            case 32:
                Object obj3 = sparseArray.get(1);
                if (obj3 != null) {
                    obj3 = new m((Function) obj3);
                }
                this.ix.addIVideoPlayerCallback((lg.st) obj3);
                return null;
            case 33:
                Object obj4 = sparseArray.get(1);
                if (obj4 != null) {
                    obj4 = new m((Function) obj4);
                }
                this.ix.removeIVideoPlayerCallback((lg.st) obj4);
                return null;
            case 34:
                this.ix.setUpdateProgressInterval(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 35:
                return Integer.valueOf(this.ix.getUpdateProgressInterval());
            case 36:
                this.ix.setPlaySpeedRatio(((Float) sparseArray.get(1)).floatValue());
                return null;
            case 37:
                return this.ix.getCodec();
            default:
                return null;
        }
    }

    @Override // com.byazt.us.lg
    public int getBufferCount() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 27);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.lg
    public String getCodec() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 37);
        return (String) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public long getCurrentPosition() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 29);
        return ((Long) this.st.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.us.lg
    public SurfaceHolder getSurfaceHolder() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        return (SurfaceHolder) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public SurfaceTexture getSurfaceTexture() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        return (SurfaceTexture) this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public long getTotalBufferTime() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 26);
        return ((Long) this.st.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.us.lg
    public int getUpdateProgressInterval() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 35);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.lg
    public long getVideoDuration() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 28);
        return ((Long) this.st.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.us.lg
    public int getVideoHeight() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 22);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.lg
    public int getVideoWidth() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 21);
        return ((Integer) this.st.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.us.lg
    public boolean isCompleted() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 18);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.us.lg
    public boolean isFirstFrameSuccess() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.us.lg
    public boolean isLooping() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 31);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.us.lg
    public boolean isPaused() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 24);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.us.lg
    public boolean isPlaying() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 23);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.us.lg
    public boolean isPrepared() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 19);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.us.lg
    public boolean isReleased() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 25);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.us.lg
    public boolean isStarted() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 20);
        return ((Boolean) this.st.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.us.lg
    public void pause() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void play() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void release() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void removeIVideoPlayerCallback(lg.st stVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 33);
        if (stVar != null) {
            stVar = new m(stVar);
        }
        sparseArray.put(1, stVar);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void reset() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void restart() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void seekTo(long j) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        sparseArray.put(1, Long.valueOf(j));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void setDataSource(ek ekVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        if (ekVar != null) {
            ekVar = new e(ekVar);
        }
        sparseArray.put(1, ekVar);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void setDisplay(SurfaceHolder surfaceHolder) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        sparseArray.put(1, surfaceHolder);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void setLoop(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 30);
        sparseArray.put(1, Boolean.valueOf(z));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void setPlaySpeedRatio(float f) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 36);
        sparseArray.put(1, Float.valueOf(f));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void setQuietPlay(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, Boolean.valueOf(z));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void setSeekMode(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void setSurface(SurfaceTexture surfaceTexture) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        sparseArray.put(1, surfaceTexture);
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void setSurfaceValid(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        sparseArray.put(1, Boolean.valueOf(z));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void setUpdateProgressInterval(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 34);
        sparseArray.put(1, Integer.valueOf(i));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void start(boolean z, long j, boolean z2) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, Boolean.valueOf(z));
        sparseArray.put(2, Long.valueOf(j));
        sparseArray.put(4, Boolean.valueOf(z2));
        this.st.apply(sparseArray);
    }

    @Override // com.byazt.us.lg
    public void stop() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        this.st.apply(sparseArray);
    }

    public v(Function function) {
        this.st = function;
    }
}
