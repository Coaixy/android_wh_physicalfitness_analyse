package android.support.v4.media;

import androidx.annotation.RestrictTo;
import androidx.media.AudioAttributesImplApi21;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public final class AudioAttributesImplApi21Parcelizer extends androidx.media.AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(VersionedParcel parcel) {
        return androidx.media.AudioAttributesImplApi21Parcelizer.read(parcel);
    }

    public static void write(AudioAttributesImplApi21 obj, VersionedParcel parcel) {
        androidx.media.AudioAttributesImplApi21Parcelizer.write(obj, parcel);
    }
}
