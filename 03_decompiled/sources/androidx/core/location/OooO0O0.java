package androidx.core.location;

import android.location.LocationManager;
import androidx.core.location.LocationManagerCompat;
import java.util.concurrent.Callable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public final /* synthetic */ class OooO0O0 implements Callable {
    public final /* synthetic */ LocationManager OooO00o;
    public final /* synthetic */ LocationManagerCompat.GpsStatusTransport OooO0O0;

    public /* synthetic */ OooO0O0(LocationManager locationManager, LocationManagerCompat.GpsStatusTransport gpsStatusTransport) {
        this.OooO00o = locationManager;
        this.OooO0O0 = gpsStatusTransport;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Boolean lambda$registerGnssStatusCallback$1;
        lambda$registerGnssStatusCallback$1 = LocationManagerCompat.lambda$registerGnssStatusCallback$1(this.OooO00o, this.OooO0O0);
        return lambda$registerGnssStatusCallback$1;
    }
}
