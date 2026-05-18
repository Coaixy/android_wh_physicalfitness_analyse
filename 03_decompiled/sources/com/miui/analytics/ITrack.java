package com.miui.analytics;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.common.base.Ascii;
import ijiami_1011.s.s.s;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface ITrack extends IInterface {

    public static abstract class Stub extends Binder implements ITrack {
        private static final String DESCRIPTOR = s.d(new byte[]{2, 10, 88, Ascii.RS, 88, 91, Ascii.DC4, 12, Ascii.FS, 81, 89, 7, 13, Ascii.FS, 65, 89, 86, 65, 79, 44, 102, 66, 86, 5, 10}, "ae5052");
        public static final int TRANSACTION_trackEvent = 1;

        public static class Proxy implements ITrack {
            private IBinder mRemote;

            public Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return s.d(new byte[]{6, 12, 15, 75, 95, 12, Ascii.DC4, 12, Ascii.FS, 81, 89, 7, 9, 26, Ascii.SYN, 12, 81, Ascii.SYN, 79, 44, 102, 66, 86, 5, 14}, "ecbe2e");
            }

            @Override // com.miui.analytics.ITrack
            public void trackEvent(String str, String str2, String str3, String str4) {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(s.d(new byte[]{82, 10, 90, Ascii.FS, 92, 12, Ascii.DC4, 12, Ascii.FS, 81, 89, 7, 93, Ascii.FS, 67, 91, 82, Ascii.SYN, 79, 44, 102, 66, 86, 5, 90}, "1e721e"));
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeString(str4);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, s.d(new byte[]{1, 93, 11, 77, 14, 94, Ascii.DC4, 12, Ascii.FS, 81, 89, 7, 14, 75, Ascii.DC2, 10, 0, 68, 79, 44, 102, 66, 86, 5, 9}, "b2fcc7"));
        }

        public static ITrack asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
            return (queryLocalInterface == null || !(queryLocalInterface instanceof ITrack)) ? new Proxy(iBinder) : (ITrack) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            String str = DESCRIPTOR;
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString(str);
                return true;
            }
            parcel.enforceInterface(str);
            trackEvent(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            parcel2.writeNoException();
            return true;
        }
    }

    void trackEvent(String str, String str2, String str3, String str4);
}
