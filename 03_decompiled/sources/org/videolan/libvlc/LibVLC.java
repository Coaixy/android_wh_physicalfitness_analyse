package org.videolan.libvlc;

import android.content.Context;
import android.util.Log;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import ijiami_1011.s.s.s;
import java.util.ArrayList;
import java.util.Iterator;
import org.videolan.libvlc.util.HWDecoderUtil;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class LibVLC extends VLCObject<Event> {
    private static final String TAG = s.d(new byte[]{98, 123, 39, Ascii.RS, 122, 92, 3, 51, 126, 115}, "47d165");
    private static boolean sLoaded = false;
    public final Context mAppContext;

    public static class Event extends VLCEvent {
        public Event(int i) {
            super(i);
        }
    }

    public LibVLC(Context context) {
        this(context, null);
    }

    public static synchronized void loadLibraries() {
        synchronized (LibVLC.class) {
            if (!sLoaded) {
                sLoaded = true;
                try {
                    try {
                        System.loadLibrary(s.d(new byte[]{4, 86, 15, Ascii.DC4, 0, 81, 62, 3, 93, 66, 104, 11, 11, SignedBytes.MAX_POWER_OF_TWO, 14, 5, Ascii.FS, 83, 19, Ascii.SYN, 86, 91}, "b0bde6"));
                        System.loadLibrary(s.d(new byte[]{65, 13, 6, 93, 11, 8}, "7ae7ea"));
                        System.loadLibrary(s.d(new byte[]{14, 11, 95, 95, 94, 80, 5, 0, SignedBytes.MAX_POWER_OF_TWO}, "de6311"));
                    } catch (SecurityException e) {
                        Log.e(TAG, s.d(new byte[]{124, 13, 86, 95, 67, 92, Ascii.NAK, 0, SignedBytes.MAX_POWER_OF_TWO, 85, 83, 70, 88, 67, 70, 85, 85, 71, 19, 12, 70, 73, Ascii.ETB, 15, 74, 16, SignedBytes.MAX_POWER_OF_TWO, 85, Ascii.SYN, 69, 9, 0, 92, 16, 91, 9, 88, 7, 92, 94, 81, Ascii.DC2, Ascii.ETB, 9, 81, 90, 89, 15, Ascii.EM, 15, 92, 82, 68, 83, 19, Ascii.FS, 8, 16}, "9c5062") + e);
                        System.exit(1);
                    }
                } catch (UnsatisfiedLinkError e2) {
                    Log.e(TAG, s.d(new byte[]{116, 2, 89, 67, 67, 65, 13, 10, 83, 84, Ascii.ETB, 16, 91, 0, 93, 10, 94, 65, 13, 12, 80, 66, 86, Ascii.DC4, 78, 89, Ascii.ETB}, "7c7d7a") + e2);
                    System.exit(1);
                }
            }
        }
    }

    private native void nativeNew(String[] strArr, String str);

    private native void nativeRelease();

    private native void nativeSetUserAgent(String str, String str2);

    public native String changeset();

    public native String compiler();

    @Override // org.videolan.libvlc.VLCObject
    public /* bridge */ /* synthetic */ boolean isReleased() {
        return super.isReleased();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.videolan.libvlc.VLCObject
    public Event onEventNative(int i, long j, long j2, long j3, long j4, float f, String str) {
        return null;
    }

    @Override // org.videolan.libvlc.VLCObject
    public void onReleaseNative() {
        nativeRelease();
    }

    public void setUserAgent(String str, String str2) {
        nativeSetUserAgent(str, str2);
    }

    public native String version();

    public LibVLC(Context context, ArrayList<String> arrayList) {
        this.mAppContext = context.getApplicationContext();
        loadLibraries();
        arrayList = arrayList == null ? new ArrayList<>() : arrayList;
        Iterator<String> it = arrayList.iterator();
        boolean z = true;
        boolean z2 = true;
        while (it.hasNext()) {
            String next = it.next();
            z = next.startsWith(s.d(new byte[]{76, 72, 7, 10, 70, Ascii.DC2, 92}, "aefe3f")) ? false : z;
            z2 = next.startsWith(s.d(new byte[]{Ascii.NAK, 73, 7, 8, 6, 16, 14, 12, 86, Ascii.GS, 83, 15, 75, Ascii.DC4, 10, 7, Ascii.ESC, 79, 2, 13, SignedBytes.MAX_POWER_OF_TWO, 95, 90, 7}, "8dffbb")) ? false : z2;
            if (!z && !z2) {
                break;
            }
        }
        if (z || z2) {
            if (z) {
                arrayList.add(HWDecoderUtil.getAudioOutputFromDevice() == HWDecoderUtil.AudioOutput.OPENSLES ? s.d(new byte[]{Ascii.RS, Ascii.CAN, 80, 93, 69, 16, 92, 10, 66, 85, 89, Ascii.NAK, 95, 80, 66}, "35120d") : s.d(new byte[]{Ascii.US, Ascii.DC4, 89, 9, 16, Ascii.NAK, 92, 4, 92, 84, 69, 9, 91, 93, 103, 7, 16, 5, 8, 10, 70, 66, 86, 5, 89}, "298fea"));
            }
            if (z2) {
                arrayList.add(s.d(new byte[]{72, 73, 84, 12, 84, 65, 14, 12, 86, Ascii.GS, 83, 15, Ascii.SYN, Ascii.DC4, 89, 3, 73, Ascii.RS, 2, 13, SignedBytes.MAX_POWER_OF_TWO, 95, 90, 7}, "ed5b03"));
                arrayList.add(s.d(new byte[]{51, 51, 8, 7}, "ae9143"));
            }
        }
        nativeNew((String[]) arrayList.toArray(new String[arrayList.size()]), context.getDir(s.d(new byte[]{66, 91, 91}, "478136"), 0).getAbsolutePath());
    }
}
