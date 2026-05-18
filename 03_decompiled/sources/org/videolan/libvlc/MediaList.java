package org.videolan.libvlc;

import android.os.Handler;
import android.util.SparseArray;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;
import org.videolan.libvlc.VLCEvent;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class MediaList extends VLCObject<Event> {
    private static final String TAG = s.d(new byte[]{121, 90, 82, 51, 46, 114, 78, 40, 87, 84, 94, 7, 121, 90, 67, 17}, "530eb1");
    private int mCount;
    private boolean mLocked;
    private final SparseArray<Media> mMediaArray;

    public static class Event extends VLCEvent {
        public static final int EndReached = 516;
        public static final int ItemAdded = 512;
        public static final int ItemDeleted = 514;
        public final int index;
        public final Media media;
        private final boolean retain;

        public Event(int i, Media media, boolean z, int i2) {
            super(i);
            if (z && (media == null || !media.retain())) {
                throw new IllegalStateException(s.d(new byte[]{94, 89, 79, 88, 91, 91, 5, 69, 95, 85, 83, 15, 86, Ascii.ETB, 75, 92, 81, 87, 19, 0, 92, 83, 82}, "779972"));
            }
            this.media = media;
            this.retain = z;
            this.index = i2;
        }

        @Override // org.videolan.libvlc.VLCEvent
        public void release() {
            if (this.retain) {
                this.media.release();
            }
        }
    }

    public interface EventListener extends VLCEvent.Listener<Event> {
    }

    public MediaList(LibVLC libVLC) {
        super(libVLC);
        this.mCount = 0;
        this.mMediaArray = new SparseArray<>();
        this.mLocked = false;
        nativeNewFromLibVlc(libVLC);
        init();
    }

    private void init() {
        lock();
        this.mCount = nativeGetCount();
        for (int i = 0; i < this.mCount; i++) {
            this.mMediaArray.put(i, new Media(this, i));
        }
        unlock();
    }

    private synchronized Media insertMediaFromEvent(int i) {
        Media media;
        try {
            int i2 = this.mCount;
            this.mCount = i2 + 1;
            while (i2 >= i) {
                SparseArray<Media> sparseArray = this.mMediaArray;
                sparseArray.put(i2 + 1, sparseArray.valueAt(i2));
                i2--;
            }
            media = new Media(this, i);
            this.mMediaArray.put(i, media);
        } catch (Throwable th) {
            throw th;
        }
        return media;
    }

    private synchronized void lock() {
        if (this.mLocked) {
            throw new IllegalStateException(s.d(new byte[]{83, 93, Ascii.ETB, 84, 3, 2, Ascii.CAN, 69, 94, 95, 84, 13, 87, 85}, "21e1bf"));
        }
        this.mLocked = true;
        nativeLock();
    }

    private native int nativeGetCount();

    private native void nativeLock();

    private native void nativeNewFromLibVlc(LibVLC libVLC);

    private native void nativeNewFromMedia(Media media);

    private native void nativeNewFromMediaDiscoverer(MediaDiscoverer mediaDiscoverer);

    private native void nativeRelease();

    private native void nativeUnlock();

    private synchronized Media removeMediaFromEvent(int i) {
        Media media;
        try {
            this.mCount--;
            media = this.mMediaArray.get(i);
            if (media != null) {
                media.release();
            }
            while (i < this.mCount) {
                SparseArray<Media> sparseArray = this.mMediaArray;
                int i2 = i + 1;
                sparseArray.put(i, sparseArray.valueAt(i2));
                i = i2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return media;
    }

    private synchronized void unlock() {
        if (!this.mLocked) {
            throw new IllegalStateException(s.d(new byte[]{90, 89, Ascii.ETB, 16, 10, 93, 2, 14, 87, 84}, "46c0f2"));
        }
        this.mLocked = false;
        nativeUnlock();
    }

    public synchronized int getCount() {
        return this.mCount;
    }

    public synchronized Media getMediaAt(int i) {
        Media media;
        if (i >= 0) {
            if (i < getCount()) {
                media = this.mMediaArray.get(i);
                media.retain();
            }
        }
        throw new IndexOutOfBoundsException();
        return media;
    }

    public synchronized boolean isLocked() {
        return this.mLocked;
    }

    @Override // org.videolan.libvlc.VLCObject
    public /* bridge */ /* synthetic */ boolean isReleased() {
        return super.isReleased();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.videolan.libvlc.VLCObject
    public synchronized Event onEventNative(int i, long j, long j2, long j3, long j4, float f, String str) {
        Event event;
        try {
            if (this.mLocked) {
                throw new IllegalStateException(s.d(new byte[]{85, 14, 17, 86, 5, 81, Ascii.CAN, 69, 94, 95, 84, 13, 81, 6, 67, 85, Ascii.SYN, 90, 12, 69, 87, 70, 82, 8, SignedBytes.MAX_POWER_OF_TWO, 66, 0, 82, 8, 89, 3, 4, 81, 91}, "4bc3d5"));
            }
            this.mLocked = true;
            event = null;
            if (i == 512) {
                int i2 = (int) j;
                if (i2 != -1) {
                    event = new Event(i, insertMediaFromEvent(i2), true, i2);
                }
            } else if (i == 514) {
                int i3 = (int) j;
                if (i3 != -1) {
                    event = new Event(i, removeMediaFromEvent(i3), false, i3);
                }
            } else if (i == 516) {
                event = new Event(i, null, false, -1);
            }
            this.mLocked = false;
        } catch (Throwable th) {
            throw th;
        }
        return event;
    }

    @Override // org.videolan.libvlc.VLCObject
    public void onReleaseNative() {
        for (int i = 0; i < this.mMediaArray.size(); i++) {
            Media media = this.mMediaArray.get(i);
            if (media != null) {
                media.release();
            }
        }
        nativeRelease();
    }

    public void setEventListener(EventListener eventListener, Handler handler) {
        super.setEventListener((VLCEvent.Listener) eventListener, handler);
    }

    public MediaList(Media media) {
        super(media);
        this.mCount = 0;
        this.mMediaArray = new SparseArray<>();
        this.mLocked = false;
        nativeNewFromMedia(media);
        init();
    }

    public MediaList(MediaDiscoverer mediaDiscoverer) {
        super(mediaDiscoverer);
        this.mCount = 0;
        this.mMediaArray = new SparseArray<>();
        this.mLocked = false;
        nativeNewFromMediaDiscoverer(mediaDiscoverer);
        init();
    }
}
