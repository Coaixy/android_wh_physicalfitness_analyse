package org.videolan.libvlc;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public class RendererItem extends VLCObject<Event> {
    public static final int LIBVLC_RENDERER_CAN_AUDIO = 1;
    public static final int LIBVLC_RENDERER_CAN_VIDEO = 2;
    public final String displayName;
    public final int flags;
    public final String iconUrl;
    public final String name;
    private final long ref;
    public final String type;

    public static class Event extends VLCEvent {
        public Event(int i) {
            super(i);
        }
    }

    public RendererItem(String str, String str2, String str3, int i, long j) {
        int lastIndexOf = str.lastIndexOf(45);
        this.name = str;
        this.displayName = lastIndexOf != -1 ? str.substring(0, lastIndexOf).replace('-', ' ') : str;
        this.type = str2;
        this.iconUrl = str3;
        this.flags = i;
        this.ref = j;
    }

    private native RendererItem nativeNewItem(RendererDiscoverer rendererDiscoverer, long j);

    private native void nativeReleaseItem();

    public boolean equals(Object obj) {
        return (obj instanceof RendererItem) && this.ref == ((RendererItem) obj).ref;
    }

    @Override // org.videolan.libvlc.VLCObject
    public /* bridge */ /* synthetic */ boolean isReleased() {
        return super.isReleased();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.videolan.libvlc.VLCObject
    public Event onEventNative(int i, long j, long j2, long j3, long j4, float f, String str) {
        return new Event(i);
    }

    @Override // org.videolan.libvlc.VLCObject
    public void onReleaseNative() {
        nativeReleaseItem();
    }

    public RendererItem(RendererDiscoverer rendererDiscoverer, long j) {
        super(rendererDiscoverer);
        RendererItem nativeNewItem = nativeNewItem(rendererDiscoverer, j);
        this.name = nativeNewItem == null ? null : nativeNewItem.name;
        this.displayName = nativeNewItem == null ? null : nativeNewItem.displayName;
        this.type = nativeNewItem == null ? null : nativeNewItem.type;
        this.iconUrl = nativeNewItem != null ? nativeNewItem.iconUrl : null;
        this.flags = nativeNewItem == null ? 0 : nativeNewItem.flags;
        this.ref = nativeNewItem != null ? nativeNewItem.ref : j;
    }
}
