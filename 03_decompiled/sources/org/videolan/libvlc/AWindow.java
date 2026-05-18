package org.videolan.libvlc;

import android.annotation.TargetApi;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.videolan.libvlc.IVLCVout;
import org.videolan.libvlc.util.AndroidUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class AWindow implements IVLCVout {
    private static final int AWINDOW_REGISTER_ERROR = 0;
    private static final int AWINDOW_REGISTER_FLAGS_HAS_VIDEO_LAYOUT_LISTENER = 2;
    private static final int AWINDOW_REGISTER_FLAGS_SUCCESS = 1;
    private static final int ID_MAX = 2;
    private static final int ID_SUBTITLES = 1;
    private static final int ID_VIDEO = 0;
    private static final int SURFACE_STATE_ATTACHED = 1;
    private static final int SURFACE_STATE_INIT = 0;
    private static final int SURFACE_STATE_READY = 2;
    private static final String TAG = s.d(new byte[]{116, 53, 80, 12, 5, 93, Ascii.SYN}, "5b9ba2");
    private final NativeLock mNativeLock;
    private SurfaceCallback mSurfaceCallback;
    private final SurfaceHelper[] mSurfaceHelpers;
    private SurfaceTextureThread mSurfaceTextureThread;
    private final Surface[] mSurfaces;
    private final AtomicInteger mSurfacesState = new AtomicInteger(0);
    private IVLCVout.OnNewVideoLayoutListener mOnNewVideoLayoutListener = null;
    private ArrayList<IVLCVout.Callback> mIVLCVoutCallbacks = new ArrayList<>();
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private long mCallbackNativeHandle = 0;
    private int mMouseAction = -1;
    private int mMouseButton = -1;
    private int mMouseX = -1;
    private int mMouseY = -1;
    private int mWindowWidth = -1;
    private int mWindowHeight = -1;

    public class NamelessClass_1 implements SurfaceHolder.Callback {
        private SurfaceHelper surfaceHelper;

        public NamelessClass_1(SurfaceHelper surfaceHelper) {
            this.surfaceHelper = surfaceHelper;
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (surfaceHolder != this.surfaceHelper.mSurfaceHolder) {
                Log.e(s.d(new byte[]{118, 102, 13, 13, 0, 12, Ascii.SYN}, "71dcdc"), s.d(new byte[]{71, 17, SignedBytes.MAX_POWER_OF_TWO, 7, 3, 87, 4, 38, SignedBytes.MAX_POWER_OF_TWO, 85, 86, Ascii.DC2, 81, 0, 8, 65, 43, 88, 13, 0, 85, 81, 91, 53, SignedBytes.MAX_POWER_OF_TWO, 5, 70, 4, 39, 76, 2, 0, 66, 68, 94, 9, 90, 94, Ascii.DC2, 9, 13, 88, 5, 0, SignedBytes.MAX_POWER_OF_TWO, 67, Ascii.ETB, 7, 70, 1, Ascii.DC2, 5, 11, 82, 7, 0, SignedBytes.MAX_POWER_OF_TWO, 85, 89, Ascii.DC2}, "4d2ab4"));
            } else {
                this.surfaceHelper.setSurface(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            s.d(new byte[]{119, 97, 11, 90, 5, 92, Ascii.SYN}, "66b4a3");
            s.d(new byte[]{70, 69, SignedBytes.MAX_POWER_OF_TWO, 7, 88, 1, 4, 33, 87, 67, 67, Ascii.DC4, 90, 73, 87, 5, Ascii.EM, 1, 0, 9, 94, 85, 83}, "502a9b");
            AWindow.this.onSurfaceDestroyed();
        }
    }

    public static class NativeLock {
        private boolean buffersGeometryAbort;
        private boolean buffersGeometryConfigured;

        private NativeLock() {
            this.buffersGeometryConfigured = false;
            this.buffersGeometryAbort = false;
        }
    }

    public interface SurfaceCallback {
        void onSurfacesCreated(AWindow aWindow);

        void onSurfacesDestroyed(AWindow aWindow);
    }

    @TargetApi(16)
    public static class SurfaceTextureThread implements Runnable, SurfaceTexture.OnFrameAvailableListener {
        private boolean mDoRelease;
        private boolean mFrameAvailable;
        private boolean mIsAttached;
        private Looper mLooper;
        private Surface mSurface;
        private SurfaceTexture mSurfaceTexture;
        private Thread mThread;

        private SurfaceTextureThread() {
            this.mSurfaceTexture = null;
            this.mSurface = null;
            this.mFrameAvailable = false;
            this.mLooper = null;
            this.mThread = null;
            this.mIsAttached = false;
            this.mDoRelease = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized boolean attachToGLContext(int i) {
            if (this.mSurfaceTexture == null) {
                Thread thread = new Thread(this);
                this.mThread = thread;
                thread.start();
                while (this.mSurfaceTexture == null) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                        return false;
                    }
                }
                this.mSurface = new Surface(this.mSurfaceTexture);
            }
            this.mSurfaceTexture.attachToGLContext(i);
            this.mFrameAvailable = false;
            this.mIsAttached = true;
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void detachFromGLContext() {
            if (this.mDoRelease) {
                this.mLooper.quit();
                this.mLooper = null;
                try {
                    this.mThread.join();
                } catch (InterruptedException unused) {
                }
                this.mThread = null;
                Surface surface = this.mSurface;
                if (surface != null) {
                    surface.release();
                    this.mSurface = null;
                }
                SurfaceTexture surfaceTexture = this.mSurfaceTexture;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                    this.mSurfaceTexture = null;
                }
                this.mDoRelease = false;
            } else {
                this.mSurfaceTexture.detachFromGLContext();
            }
            this.mIsAttached = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized Surface getSurface() {
            return this.mSurface;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public synchronized void release() {
            try {
                if (this.mSurfaceTexture != null) {
                    if (this.mIsAttached) {
                        this.mDoRelease = true;
                    } else {
                        Surface surface = this.mSurface;
                        if (surface != null) {
                            surface.release();
                            this.mSurface = null;
                        }
                        this.mSurfaceTexture.release();
                        this.mSurfaceTexture = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean waitAndUpdateTexImage(float[] fArr) {
            synchronized (this) {
                while (!this.mFrameAvailable) {
                    try {
                        try {
                            wait(500L);
                        } catch (InterruptedException unused) {
                        }
                        if (!this.mFrameAvailable) {
                            return false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.mFrameAvailable = false;
                this.mSurfaceTexture.updateTexImage();
                this.mSurfaceTexture.getTransformMatrix(fArr);
                return true;
            }
        }

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public synchronized void onFrameAvailable(SurfaceTexture surfaceTexture) {
            if (surfaceTexture == this.mSurfaceTexture) {
                if (this.mFrameAvailable) {
                    Log.e(s.d(new byte[]{34, 54, 13, 8, 85, 90, Ascii.SYN}, "cadf15"), s.d(new byte[]{93, 90, 119, 71, 82, 15, 4, 36, 68, 81, 94, 10, 83, 86, 93, 80, 9, 66, 40, 9, 94, 85, 80, 7, 94, 103, 69, 84, 71, 7, 36, Ascii.GS, 81, 85, 71, Ascii.DC2, 91, 91, 95, 15, 19, 35, 15, 69, 83, 70, 86, 15, 94, 85, 83, 89, 86, 66, 7, Ascii.ETB, 83, 93, 82, 70, 69, 85, 66, Ascii.NAK, 93, 13, Ascii.NAK, 69, 71, SignedBytes.MAX_POWER_OF_TWO, 83, 7, 70, 81, 85}, "24153b"));
                } else {
                    this.mFrameAvailable = true;
                    notify();
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Looper.prepare();
            synchronized (this) {
                this.mLooper = Looper.myLooper();
                SurfaceTexture surfaceTexture = new SurfaceTexture(0);
                this.mSurfaceTexture = surfaceTexture;
                surfaceTexture.detachFromGLContext();
                this.mSurfaceTexture.setOnFrameAvailableListener(this);
                notify();
            }
            Looper.loop();
        }
    }

    public AWindow(SurfaceCallback surfaceCallback) {
        this.mSurfaceCallback = null;
        this.mSurfaceTextureThread = AndroidUtil.isJellyBeanOrLater ? new SurfaceTextureThread() : null;
        this.mNativeLock = new NativeLock();
        this.mSurfaceCallback = surfaceCallback;
        this.mSurfaceHelpers = new SurfaceHelper[]{null, null};
        this.mSurfaces = new Surface[]{null, null};
    }

    private void SurfaceTexture_detachFromGLContext() {
        this.mSurfaceTextureThread.detachFromGLContext();
    }

    private Surface SurfaceTexture_getSurface() {
        return this.mSurfaceTextureThread.getSurface();
    }

    private boolean SurfaceTexture_waitAndUpdateTexImage(float[] fArr) {
        return this.mSurfaceTextureThread.waitAndUpdateTexImage(fArr);
    }

    private void ensureInitState() {
        if (this.mSurfacesState.get() != 0) {
            Log.e(TAG, s.d(new byte[]{85, 88, 69, 65, 67, 81, 40, 11, 91, 68, 100, Ascii.DC2, 81, 66, 83, 14, 17, 125, 13, 9, 87, 87, 86, 10, 99, 66, 87, SignedBytes.MAX_POWER_OF_TWO, 84, 113, Ascii.EM, 6, 87, SignedBytes.MAX_POWER_OF_TWO, 67, 15, 95, 88, 12, Ascii.DC4, 66, SignedBytes.MAX_POWER_OF_TWO, 0, 17, 87, 16, 94, Ascii.NAK, 16, 65, 68, 91, 95, 83}, "066414"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Surface getNativeSurface(int i) {
        Surface surface;
        synchronized (this.mNativeLock) {
            surface = this.mSurfaces[i];
        }
        return surface;
    }

    private Surface getSubtitlesSurface() {
        return getNativeSurface(1);
    }

    private Surface getVideoSurface() {
        return getNativeSurface(0);
    }

    private static native void nativeOnMouseEvent(long j, int i, int i2, int i3, int i4);

    private static native void nativeOnWindowSize(long j, int i, int i2);

    /* JADX INFO: Access modifiers changed from: private */
    public void onSurfaceCreated() {
        String str;
        String d;
        if (this.mSurfacesState.get() != 1) {
            str = TAG;
            d = s.d(new byte[]{91, 90, 97, 19, 19, 87, 0, 6, 87, 115, 69, 3, 85, SignedBytes.MAX_POWER_OF_TWO, 87, 2, 91, 17, 40, 9, 94, 85, 80, 7, 88, 117, SignedBytes.MAX_POWER_OF_TWO, 1, Ascii.DC4, 92, 4, 11, 70, 117, 79, 5, 81, 68, 70, 15, 14, 95, 91, 69, 91, 94, 65, 7, 88, 93, 86, 70, Ascii.DC2, 69, 0, 17, 87}, "442fa1");
        } else {
            SurfaceHelper[] surfaceHelperArr = this.mSurfaceHelpers;
            SurfaceHelper surfaceHelper = surfaceHelperArr[0];
            SurfaceHelper surfaceHelper2 = surfaceHelperArr[1];
            if (surfaceHelper != null) {
                if (surfaceHelper.isReady()) {
                    if (surfaceHelper2 == null || surfaceHelper2.isReady()) {
                        this.mSurfacesState.set(2);
                        synchronized (this.mIVLCVoutCallbacks) {
                            Iterator<IVLCVout.Callback> it = this.mIVLCVoutCallbacks.iterator();
                            while (it.hasNext()) {
                                it.next().onSurfacesCreated(this);
                            }
                        }
                        SurfaceCallback surfaceCallback = this.mSurfaceCallback;
                        if (surfaceCallback != null) {
                            surfaceCallback.onSurfacesCreated(this);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            str = TAG;
            d = s.d(new byte[]{90, 90, 101, SignedBytes.MAX_POWER_OF_TWO, Ascii.DC4, 95, 0, 6, 87, 115, 69, 3, 84, SignedBytes.MAX_POWER_OF_TWO, 83, 81, 92, Ascii.EM, 47, 16, 94, 92, 103, 9, 92, 90, 66, 80, Ascii.DC4, 124, Ascii.EM, 6, 87, SignedBytes.MAX_POWER_OF_TWO, 67, 15, 90, 90, 12, Ascii.NAK, 16, 80, 5, 0, 93, 120, 82, 10, 69, 81, 68, Ascii.NAK, Ascii.NAK, 81, 14, 16, 94, 84, 89, 65, 65, Ascii.DC4, 84, 80, 70, 87, Ascii.DC4, 9, 94, 16, 95, 3, 71, 81}, "5465f9");
        }
        Log.e(str, d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSurfaceDestroyed() {
        detachViews();
    }

    private int registerNative(long j) {
        int i;
        int i2 = 3;
        if (j == 0) {
            Log.e(TAG, s.d(new byte[]{Ascii.DC4, 6, 6, 92, Ascii.DC2, 77, 4, Ascii.ETB, 124, 81, 67, 15, 16, 6, 91, Ascii.NAK, 40, 85, 13, 0, 85, 81, 91, 39, Ascii.DC4, 4, Ascii.DC4, 88, 4, 87, Ascii.NAK, 32, 74, 83, 82, Ascii.SYN, Ascii.DC2, 10, 14, 91, 91, Ascii.EM, 15, 4, 70, 89, 65, 3, 46, 2, 15, 81, 13, 92, 65, 12, 65, 16, 89, 19, 10, 15}, "fca5a9"));
            return 0;
        }
        synchronized (this.mNativeLock) {
            try {
                if (this.mCallbackNativeHandle != 0) {
                    return 0;
                }
                this.mCallbackNativeHandle = j;
                int i3 = this.mMouseAction;
                if (i3 != -1) {
                    nativeOnMouseEvent(j, i3, this.mMouseButton, this.mMouseX, this.mMouseY);
                }
                int i4 = this.mWindowWidth;
                if (i4 != -1 && (i = this.mWindowHeight) != -1) {
                    nativeOnWindowSize(this.mCallbackNativeHandle, i4, i);
                }
                if (this.mOnNewVideoLayoutListener == null) {
                    i2 = 1;
                }
                return i2;
            } finally {
            }
        }
    }

    private boolean setBuffersGeometry(Surface surface, int i, int i2, int i3) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNativeSurface(int i, Surface surface) {
        synchronized (this.mNativeLock) {
            this.mSurfaces[i] = surface;
        }
    }

    private void setSurface(int i, Surface surface, SurfaceHolder surfaceHolder) {
        ensureInitState();
        if (!surface.isValid() && surfaceHolder == null) {
            Log.e(TAG, s.d(new byte[]{71, 3, 71, 98, 76, 19, 7, 4, 81, 85, 13, 70, 125, 10, 95, 84, 94, 0, 13, 54, 70, 81, 67, 3, 113, Ascii.RS, 80, 84, 73, Ascii.NAK, 8, 10, 92, 10, Ascii.ETB, Ascii.NAK, 65, Ascii.DC4, 85, 80, 90, 4, 65, 12, 65, 16, 89, 9, SignedBytes.MAX_POWER_OF_TWO, 70, 82, 69, 77, 0, 2, 13, 87, 84, Ascii.ETB, 7, 90, 2, 19, 89, 86, 13, 5, 0, SignedBytes.MAX_POWER_OF_TWO, 16, 94, Ascii.NAK, Ascii.DC4, 8, 70, 93, 85}, "4f319a"));
            return;
        }
        SurfaceHelper surfaceHelper = this.mSurfaceHelpers[i];
        if (surfaceHelper != null) {
            surfaceHelper.release();
        }
        this.mSurfaceHelpers[i] = new SurfaceHelper(i, surface, surfaceHolder);
    }

    private void setVideoLayout(final int i, final int i2, final int i3, final int i4, final int i5, final int i6) {
        this.mHandler.post(new Runnable() { // from class: org.videolan.libvlc.AWindow.1
            @Override // java.lang.Runnable
            public void run() {
                synchronized (AWindow.this.mNativeLock) {
                    try {
                        if (AWindow.this.mOnNewVideoLayoutListener != null) {
                            AWindow.this.mOnNewVideoLayoutListener.onNewVideoLayout(AWindow.this, i, i2, i3, i4, i5, i6);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    private void setView(int i, SurfaceView surfaceView) {
        ensureInitState();
        if (surfaceView == null) {
            Log.e(TAG, s.d(new byte[]{Ascii.DC2, 92, 76, 51, 89, 83, Ascii.SYN, 95, Ascii.DC2, 126, 66, 10, 13, 105, 87, 12, 94, 66, 4, Ascii.ETB, 119, 72, 84, 3, 17, 77, 81, 10, 94, 12, 65, 19, 91, 85, SignedBytes.MAX_POWER_OF_TWO, 70, 8, 74, Ascii.CAN, 11, 69, 90, 13}, "a98e06"));
            return;
        }
        SurfaceHelper surfaceHelper = this.mSurfaceHelpers[i];
        if (surfaceHelper != null) {
            surfaceHelper.release();
        }
        this.mSurfaceHelpers[i] = new SurfaceHelper(i, surfaceView);
    }

    private void unregisterNative() {
        synchronized (this.mNativeLock) {
            try {
                if (this.mCallbackNativeHandle == 0) {
                    Log.e(TAG, s.d(new byte[]{70, 95, SignedBytes.MAX_POWER_OF_TWO, 83, 5, 93, Ascii.DC2, 17, 87, 66, 121, 7, 71, 88, 68, 83, 88, Ascii.DC4, 40, 9, 94, 85, 80, 7, 95, 112, SignedBytes.MAX_POWER_OF_TWO, 81, Ascii.ETB, 89, 4, 11, 70, 117, 79, 5, 86, 65, 70, 95, 13, 90, 91, 69, 71, 94, 69, 3, 84, 88, 65, 66, 7, 70, 65, 6, 83, 92, 91, 3, 87, 17, 69, 94, 7, 90, 65, 11, 93, 68, Ascii.ETB, Ascii.DC4, 86, 86, 91, 69, Ascii.SYN, 81, 19, 0, 86}, "3126b4"));
                } else {
                    this.mCallbackNativeHandle = 0L;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean SurfaceTexture_attachToGLContext(int i) {
        return AndroidUtil.isJellyBeanOrLater && this.mSurfaceTextureThread.attachToGLContext(i);
    }

    @Override // org.videolan.libvlc.IVLCVout
    public void addCallback(IVLCVout.Callback callback) {
        synchronized (this.mIVLCVoutCallbacks) {
            try {
                if (!this.mIVLCVoutCallbacks.contains(callback)) {
                    this.mIVLCVoutCallbacks.add(callback);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean areSurfacesWaiting() {
        return this.mSurfacesState.get() == 1;
    }

    @Override // org.videolan.libvlc.IVLCVout
    public boolean areViewsAttached() {
        return this.mSurfacesState.get() != 0;
    }

    @Override // org.videolan.libvlc.IVLCVout
    public void attachViews() {
        attachViews(null);
    }

    @Override // org.videolan.libvlc.IVLCVout
    public synchronized void detachViews() {
        synchronized (this) {
            try {
                if (this.mSurfacesState.get() != 0) {
                    this.mSurfacesState.set(0);
                    this.mHandler.removeCallbacksAndMessages(null);
                    synchronized (this.mNativeLock) {
                        this.mOnNewVideoLayoutListener = null;
                        this.mNativeLock.buffersGeometryAbort = true;
                        this.mNativeLock.notifyAll();
                    }
                    for (int i = 0; i < 2; i++) {
                        SurfaceHelper surfaceHelper = this.mSurfaceHelpers[i];
                        if (surfaceHelper != null) {
                            surfaceHelper.release();
                        }
                        this.mSurfaceHelpers[i] = null;
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append(s.d(new byte[]{1, 92, 76, 5, 80, 81, 55, 12, 87, 71, 68, 92, 69, 84, 113, 50, Byte.MAX_VALUE, 122, 55, 10, 71, 68, 116, 7, 9, 85, 90, 5, 80, 82, Ascii.DC2, 75, 65, 89, 77, 3, 95}, "e98d39"));
                    sb.append(this.mIVLCVoutCallbacks.size());
                    sb.append(s.d(new byte[]{26, Ascii.CAN, 93, 50, 17, 69, 7, 4, 81, 85, 116, 7, 90, 84, 82, 0, 7, 92, 91}, "680ad7"));
                    sb.append(this.mSurfaceCallback);
                    synchronized (this.mIVLCVoutCallbacks) {
                        Iterator<IVLCVout.Callback> it = this.mIVLCVoutCallbacks.iterator();
                        while (it.hasNext()) {
                            it.next().onSurfacesDestroyed(this);
                        }
                    }
                    SurfaceCallback surfaceCallback = this.mSurfaceCallback;
                    if (surfaceCallback != null) {
                        surfaceCallback.onSurfacesDestroyed(this);
                        this.mSurfaceCallback = null;
                    }
                    if (AndroidUtil.isJellyBeanOrLater) {
                        this.mSurfaceTextureThread.release();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.videolan.libvlc.IVLCVout
    public void removeCallback(IVLCVout.Callback callback) {
        synchronized (this.mIVLCVoutCallbacks) {
            this.mIVLCVoutCallbacks.remove(callback);
        }
    }

    @Override // org.videolan.libvlc.IVLCVout
    public void sendMouseEvent(int i, int i2, int i3, int i4) {
        synchronized (this.mNativeLock) {
            try {
                long j = this.mCallbackNativeHandle;
                if (j != 0) {
                    if (this.mMouseAction == i) {
                        if (this.mMouseButton == i2) {
                            if (this.mMouseX == i3) {
                                if (this.mMouseY != i4) {
                                }
                            }
                        }
                    }
                    nativeOnMouseEvent(j, i, i2, i3, i4);
                }
                this.mMouseAction = i;
                this.mMouseButton = i2;
                this.mMouseX = i3;
                this.mMouseY = i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.videolan.libvlc.IVLCVout
    @TargetApi(14)
    public void setSubtitlesSurface(SurfaceTexture surfaceTexture) {
        setSurface(1, new Surface(surfaceTexture), null);
    }

    @Override // org.videolan.libvlc.IVLCVout
    public void setSubtitlesView(SurfaceView surfaceView) {
        setView(1, surfaceView);
    }

    @Override // org.videolan.libvlc.IVLCVout
    @TargetApi(14)
    public void setVideoSurface(SurfaceTexture surfaceTexture) {
        setSurface(0, new Surface(surfaceTexture), null);
    }

    @Override // org.videolan.libvlc.IVLCVout
    public void setVideoView(SurfaceView surfaceView) {
        setView(0, surfaceView);
    }

    @Override // org.videolan.libvlc.IVLCVout
    public void setWindowSize(int i, int i2) {
        synchronized (this.mNativeLock) {
            try {
                long j = this.mCallbackNativeHandle;
                if (j != 0) {
                    if (this.mWindowWidth == i) {
                        if (this.mWindowHeight != i2) {
                        }
                    }
                    nativeOnWindowSize(j, i, i2);
                }
                this.mWindowWidth = i;
                this.mWindowHeight = i2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public class SurfaceHelper {
        private final int mId;
        private Surface mSurface;
        private final SurfaceHolder mSurfaceHolder;
        private final SurfaceHolder.Callback mSurfaceHolderCallback;
        private final TextureView.SurfaceTextureListener mSurfaceTextureListener;
        private final SurfaceView mSurfaceView;
        private final TextureView mTextureView;

        private SurfaceHelper(int i, Surface surface, SurfaceHolder surfaceHolder) {
            this.mSurfaceHolderCallback = AWindow.this.new NamelessClass_1(this);
            this.mSurfaceTextureListener = createSurfaceTextureListener();
            this.mId = i;
            this.mSurfaceView = null;
            this.mTextureView = null;
            this.mSurfaceHolder = surfaceHolder;
            this.mSurface = surface;
        }

        private void attachSurface() {
            SurfaceHolder surfaceHolder = this.mSurfaceHolder;
            if (surfaceHolder != null) {
                surfaceHolder.addCallback(this.mSurfaceHolderCallback);
            }
            setSurface(this.mSurface);
        }

        private void attachSurfaceView() {
            this.mSurfaceHolder.addCallback(this.mSurfaceHolderCallback);
            setSurface(this.mSurfaceHolder.getSurface());
        }

        @TargetApi(14)
        private void attachTextureView() {
            this.mTextureView.setSurfaceTextureListener(this.mSurfaceTextureListener);
            setSurface(new Surface(this.mTextureView.getSurfaceTexture()));
        }

        @TargetApi(14)
        private TextureView.SurfaceTextureListener createSurfaceTextureListener() {
            return new TextureView.SurfaceTextureListener() { // from class: org.videolan.libvlc.AWindow.SurfaceHelper.1
                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
                    SurfaceHelper.this.setSurface(new Surface(surfaceTexture));
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                    AWindow.this.onSurfaceDestroyed();
                    return true;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                }
            };
        }

        @TargetApi(14)
        private void releaseTextureView() {
            TextureView textureView = this.mTextureView;
            if (textureView != null) {
                textureView.setSurfaceTextureListener(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSurface(Surface surface) {
            if (surface.isValid() && AWindow.this.getNativeSurface(this.mId) == null) {
                this.mSurface = surface;
                AWindow.this.setNativeSurface(this.mId, surface);
                AWindow.this.onSurfaceCreated();
            }
        }

        public void attach() {
            if (this.mSurfaceView != null) {
                attachSurfaceView();
                return;
            }
            if (this.mTextureView != null) {
                attachTextureView();
            } else if (this.mSurface == null) {
                Log.e(s.d(new byte[]{37, 50, 80, 88, 82, 87, Ascii.SYN}, "de9668"), s.d(new byte[]{84, 76, Ascii.DC2, 2, 0, 93, 91, 69, 123, 92, 91, 3, 82, 89, 10, 48, Ascii.ETB, 84, Ascii.NAK, 0, 119, 72, 84, 3, 69, 76, 15, 12, 13, 15, 65, 10, 80, 90, 82, 5, 65, Ascii.CAN, 15, 16, 67, 91, Ascii.DC4, 9, 94}, "58fcc5"));
            } else {
                attachSurface();
            }
        }

        public Surface getSurface() {
            return this.mSurface;
        }

        public SurfaceHolder getSurfaceHolder() {
            return this.mSurfaceHolder;
        }

        public boolean isReady() {
            return this.mSurfaceView == null || this.mSurface != null;
        }

        public void release() {
            this.mSurface = null;
            AWindow.this.setNativeSurface(this.mId, null);
            SurfaceHolder surfaceHolder = this.mSurfaceHolder;
            if (surfaceHolder != null) {
                surfaceHolder.removeCallback(this.mSurfaceHolderCallback);
            }
            releaseTextureView();
        }

        private SurfaceHelper(int i, SurfaceView surfaceView) {
            this.mSurfaceHolderCallback = AWindow.this.new NamelessClass_1(this);
            this.mSurfaceTextureListener = createSurfaceTextureListener();
            this.mId = i;
            this.mTextureView = null;
            this.mSurfaceView = surfaceView;
            this.mSurfaceHolder = surfaceView.getHolder();
        }

        private SurfaceHelper(int i, TextureView textureView) {
            this.mSurfaceHolderCallback = AWindow.this.new NamelessClass_1(this);
            this.mSurfaceTextureListener = createSurfaceTextureListener();
            this.mId = i;
            this.mSurfaceView = null;
            this.mSurfaceHolder = null;
            this.mTextureView = textureView;
        }
    }

    private void setView(int i, TextureView textureView) {
        ensureInitState();
        if (textureView == null) {
            Log.e(TAG, s.d(new byte[]{66, 4, Ascii.SYN, 99, 15, 93, Ascii.SYN, 95, Ascii.DC2, 126, 66, 10, 93, 49, 13, 92, 8, 76, 4, Ascii.ETB, 119, 72, 84, 3, 65, Ascii.NAK, 11, 90, 8, 2, 65, 19, 91, 85, SignedBytes.MAX_POWER_OF_TWO, 70, 88, Ascii.DC2, 66, 91, 19, 84, 13}, "1ab5f8"));
            return;
        }
        SurfaceHelper surfaceHelper = this.mSurfaceHelpers[i];
        if (surfaceHelper != null) {
            surfaceHelper.release();
        }
        this.mSurfaceHelpers[i] = new SurfaceHelper(i, textureView);
    }

    @Override // org.videolan.libvlc.IVLCVout
    public void attachViews(IVLCVout.OnNewVideoLayoutListener onNewVideoLayoutListener) {
        if (this.mSurfacesState.get() != 0 || this.mSurfaceHelpers[0] == null) {
            Log.e(TAG, s.d(new byte[]{2, 65, Ascii.SYN, 83, 82, 88, 55, 12, 87, 71, 68, 92, 67, 124, 14, 94, 84, 87, 0, 9, 97, 68, 86, Ascii.DC2, 6, 112, 26, 81, 84, SignedBytes.MAX_POWER_OF_TWO, Ascii.NAK, 12, 93, 94, 13, 70, 2, 89, 16, 87, 80, 84, Ascii.CAN, 69, 83, 68, 67, 7, 0, 93, 7, 86, 17, 95, 19, 69, 68, 89, 83, 3, 12, Ascii.NAK, Ascii.DC4, 91, 84, 71, 65, 11, 93, 68, Ascii.ETB, 5, 12, 91, 4, 91, 86, 69, 19, 0, 86}, "c5b210"));
            return;
        }
        this.mSurfacesState.set(1);
        synchronized (this.mNativeLock) {
            this.mOnNewVideoLayoutListener = onNewVideoLayoutListener;
            this.mNativeLock.buffersGeometryConfigured = false;
            this.mNativeLock.buffersGeometryAbort = false;
        }
        for (int i = 0; i < 2; i++) {
            SurfaceHelper surfaceHelper = this.mSurfaceHelpers[i];
            if (surfaceHelper != null) {
                surfaceHelper.attach();
            }
        }
    }

    @Override // org.videolan.libvlc.IVLCVout
    public void setSubtitlesSurface(Surface surface, SurfaceHolder surfaceHolder) {
        setSurface(1, surface, surfaceHolder);
    }

    @Override // org.videolan.libvlc.IVLCVout
    public void setSubtitlesView(TextureView textureView) {
        setView(1, textureView);
    }

    @Override // org.videolan.libvlc.IVLCVout
    public void setVideoSurface(Surface surface, SurfaceHolder surfaceHolder) {
        setSurface(0, surface, surfaceHolder);
    }

    @Override // org.videolan.libvlc.IVLCVout
    public void setVideoView(TextureView textureView) {
        setView(0, textureView);
    }
}
