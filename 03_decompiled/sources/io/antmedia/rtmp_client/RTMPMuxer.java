package io.antmedia.rtmp_client;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class RTMPMuxer {
    static {
        System.loadLibrary("rtmp-jni");
    }

    public native int close();

    public native void file_close();

    public native void file_open(String str);

    public native boolean isConnected();

    public native int open(String str, int i, int i2);

    public native int read(byte[] bArr, int i, int i2);

    public native int writeAudio(byte[] bArr, int i, int i2, long j);

    public native int writeVideo(byte[] bArr, int i, int i2, long j);

    public native void write_flv_header(boolean z, boolean z2);
}
