package com.yfanads.android.adx.thirdpart.filedownload.message;

import android.os.Parcel;
import android.os.Parcelable;
import com.yfanads.android.adx.thirdpart.filedownload.util.FileDownloadUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class MessageSnapshot implements IMessageSnapshot, Parcelable {
    public static final Parcelable.Creator<MessageSnapshot> CREATOR = new Parcelable.Creator<MessageSnapshot>() { // from class: com.yfanads.android.adx.thirdpart.filedownload.message.MessageSnapshot.1
        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
        @Override // android.os.Parcelable.Creator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.yfanads.android.adx.thirdpart.filedownload.message.MessageSnapshot createFromParcel(android.os.Parcel r5) {
            /*
                r4 = this;
                byte r0 = r5.readByte()
                r1 = 1
                if (r0 != r1) goto L9
                r0 = r1
                goto La
            L9:
                r0 = 0
            La:
                byte r2 = r5.readByte()
                r3 = -4
                if (r2 == r3) goto L84
                r3 = -3
                if (r2 == r3) goto L76
                r3 = -1
                if (r2 == r3) goto L68
                if (r2 == r1) goto L5a
                r1 = 2
                if (r2 == r1) goto L4c
                r1 = 3
                if (r2 == r1) goto L3e
                r1 = 5
                if (r2 == r1) goto L30
                r1 = 6
                if (r2 == r1) goto L28
                r5 = 0
                goto L92
            L28:
                com.yfanads.android.adx.thirdpart.filedownload.message.MessageSnapshot$StartedMessageSnapshot r1 = new com.yfanads.android.adx.thirdpart.filedownload.message.MessageSnapshot$StartedMessageSnapshot
                r1.<init>(r5)
            L2d:
                r5 = r1
                goto L92
            L30:
                if (r0 == 0) goto L38
                com.yfanads.android.adx.thirdpart.filedownload.message.LargeMessageSnapshot$RetryMessageSnapshot r1 = new com.yfanads.android.adx.thirdpart.filedownload.message.LargeMessageSnapshot$RetryMessageSnapshot
                r1.<init>(r5)
                goto L2d
            L38:
                com.yfanads.android.adx.thirdpart.filedownload.message.SmallMessageSnapshot$RetryMessageSnapshot r1 = new com.yfanads.android.adx.thirdpart.filedownload.message.SmallMessageSnapshot$RetryMessageSnapshot
                r1.<init>(r5)
                goto L2d
            L3e:
                if (r0 == 0) goto L46
                com.yfanads.android.adx.thirdpart.filedownload.message.LargeMessageSnapshot$ProgressMessageSnapshot r1 = new com.yfanads.android.adx.thirdpart.filedownload.message.LargeMessageSnapshot$ProgressMessageSnapshot
                r1.<init>(r5)
                goto L2d
            L46:
                com.yfanads.android.adx.thirdpart.filedownload.message.SmallMessageSnapshot$ProgressMessageSnapshot r1 = new com.yfanads.android.adx.thirdpart.filedownload.message.SmallMessageSnapshot$ProgressMessageSnapshot
                r1.<init>(r5)
                goto L2d
            L4c:
                if (r0 == 0) goto L54
                com.yfanads.android.adx.thirdpart.filedownload.message.LargeMessageSnapshot$ConnectedMessageSnapshot r1 = new com.yfanads.android.adx.thirdpart.filedownload.message.LargeMessageSnapshot$ConnectedMessageSnapshot
                r1.<init>(r5)
                goto L2d
            L54:
                com.yfanads.android.adx.thirdpart.filedownload.message.SmallMessageSnapshot$ConnectedMessageSnapshot r1 = new com.yfanads.android.adx.thirdpart.filedownload.message.SmallMessageSnapshot$ConnectedMessageSnapshot
                r1.<init>(r5)
                goto L2d
            L5a:
                if (r0 == 0) goto L62
                com.yfanads.android.adx.thirdpart.filedownload.message.LargeMessageSnapshot$PendingMessageSnapshot r1 = new com.yfanads.android.adx.thirdpart.filedownload.message.LargeMessageSnapshot$PendingMessageSnapshot
                r1.<init>(r5)
                goto L2d
            L62:
                com.yfanads.android.adx.thirdpart.filedownload.message.SmallMessageSnapshot$PendingMessageSnapshot r1 = new com.yfanads.android.adx.thirdpart.filedownload.message.SmallMessageSnapshot$PendingMessageSnapshot
                r1.<init>(r5)
                goto L2d
            L68:
                if (r0 == 0) goto L70
                com.yfanads.android.adx.thirdpart.filedownload.message.LargeMessageSnapshot$ErrorMessageSnapshot r1 = new com.yfanads.android.adx.thirdpart.filedownload.message.LargeMessageSnapshot$ErrorMessageSnapshot
                r1.<init>(r5)
                goto L2d
            L70:
                com.yfanads.android.adx.thirdpart.filedownload.message.SmallMessageSnapshot$ErrorMessageSnapshot r1 = new com.yfanads.android.adx.thirdpart.filedownload.message.SmallMessageSnapshot$ErrorMessageSnapshot
                r1.<init>(r5)
                goto L2d
            L76:
                if (r0 == 0) goto L7e
                com.yfanads.android.adx.thirdpart.filedownload.message.LargeMessageSnapshot$CompletedSnapshot r1 = new com.yfanads.android.adx.thirdpart.filedownload.message.LargeMessageSnapshot$CompletedSnapshot
                r1.<init>(r5)
                goto L2d
            L7e:
                com.yfanads.android.adx.thirdpart.filedownload.message.SmallMessageSnapshot$CompletedSnapshot r1 = new com.yfanads.android.adx.thirdpart.filedownload.message.SmallMessageSnapshot$CompletedSnapshot
                r1.<init>(r5)
                goto L2d
            L84:
                if (r0 == 0) goto L8c
                com.yfanads.android.adx.thirdpart.filedownload.message.LargeMessageSnapshot$WarnMessageSnapshot r1 = new com.yfanads.android.adx.thirdpart.filedownload.message.LargeMessageSnapshot$WarnMessageSnapshot
                r1.<init>(r5)
                goto L2d
            L8c:
                com.yfanads.android.adx.thirdpart.filedownload.message.SmallMessageSnapshot$WarnMessageSnapshot r1 = new com.yfanads.android.adx.thirdpart.filedownload.message.SmallMessageSnapshot$WarnMessageSnapshot
                r1.<init>(r5)
                goto L2d
            L92:
                if (r5 == 0) goto L97
                r5.isLargeFile = r0
                return r5
            L97:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Can't restore the snapshot because unknown status: "
                r0.<init>(r1)
                r0.append(r2)
                java.lang.String r0 = r0.toString()
                r5.<init>(r0)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.yfanads.android.adx.thirdpart.filedownload.message.MessageSnapshot.AnonymousClass1.createFromParcel(android.os.Parcel):com.yfanads.android.adx.thirdpart.filedownload.message.MessageSnapshot");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public MessageSnapshot[] newArray(int i) {
            return new MessageSnapshot[i];
        }
    };
    private final int id;
    protected boolean isLargeFile;

    public interface IWarnMessageSnapshot {
        MessageSnapshot turnToPending();
    }

    public static class NoFieldException extends IllegalStateException {
        public NoFieldException(String str, MessageSnapshot messageSnapshot) {
            super(FileDownloadUtils.formatString("There isn't a field for '%s' in this message %d %d %s", str, Integer.valueOf(messageSnapshot.getId()), Byte.valueOf(messageSnapshot.getStatus()), messageSnapshot.getClass().getName()));
        }
    }

    public static class StartedMessageSnapshot extends MessageSnapshot {
        public StartedMessageSnapshot(int i) {
            super(i);
        }

        @Override // com.yfanads.android.adx.thirdpart.filedownload.message.MessageSnapshot, com.yfanads.android.adx.thirdpart.filedownload.message.IMessageSnapshot
        public byte getStatus() {
            return (byte) 6;
        }

        public StartedMessageSnapshot(Parcel parcel) {
            super(parcel);
        }
    }

    public MessageSnapshot(int i) {
        this.id = i;
    }

    public int describeContents() {
        return 0;
    }

    @Override // com.yfanads.android.adx.thirdpart.filedownload.message.IMessageSnapshot
    public String getEtag() {
        throw new NoFieldException("getEtag", this);
    }

    @Override // com.yfanads.android.adx.thirdpart.filedownload.message.IMessageSnapshot
    public String getFileName() {
        throw new NoFieldException("getFileName", this);
    }

    @Override // com.yfanads.android.adx.thirdpart.filedownload.message.IMessageSnapshot
    public int getId() {
        return this.id;
    }

    @Override // com.yfanads.android.adx.thirdpart.filedownload.message.IMessageSnapshot
    public long getLargeSofarBytes() {
        throw new NoFieldException("getLargeSofarBytes", this);
    }

    @Override // com.yfanads.android.adx.thirdpart.filedownload.message.IMessageSnapshot
    public long getLargeTotalBytes() {
        throw new NoFieldException("getLargeTotalBytes", this);
    }

    @Override // com.yfanads.android.adx.thirdpart.filedownload.message.IMessageSnapshot
    public int getRetryingTimes() {
        throw new NoFieldException("getRetryingTimes", this);
    }

    @Override // com.yfanads.android.adx.thirdpart.filedownload.message.IMessageSnapshot
    public int getSmallSofarBytes() {
        throw new NoFieldException("getSmallSofarBytes", this);
    }

    @Override // com.yfanads.android.adx.thirdpart.filedownload.message.IMessageSnapshot
    public int getSmallTotalBytes() {
        throw new NoFieldException("getSmallTotalBytes", this);
    }

    @Override // com.yfanads.android.adx.thirdpart.filedownload.message.IMessageSnapshot
    public abstract /* synthetic */ byte getStatus();

    @Override // com.yfanads.android.adx.thirdpart.filedownload.message.IMessageSnapshot
    public Throwable getThrowable() {
        throw new NoFieldException("getThrowable", this);
    }

    @Override // com.yfanads.android.adx.thirdpart.filedownload.message.IMessageSnapshot
    public boolean isLargeFile() {
        return this.isLargeFile;
    }

    @Override // com.yfanads.android.adx.thirdpart.filedownload.message.IMessageSnapshot
    public boolean isResuming() {
        throw new NoFieldException("isResuming", this);
    }

    @Override // com.yfanads.android.adx.thirdpart.filedownload.message.IMessageSnapshot
    public boolean isReusedDownloadedFile() {
        throw new NoFieldException("isReusedDownloadedFile", this);
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isLargeFile ? (byte) 1 : (byte) 0);
        parcel.writeByte(getStatus());
        parcel.writeInt(this.id);
    }

    public MessageSnapshot(Parcel parcel) {
        this.id = parcel.readInt();
    }
}
