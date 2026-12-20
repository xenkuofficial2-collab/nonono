package androidx.webkit;

import defpackage.Av31lW44;
import defpackage.C4OzNWng;
import defpackage.Gb3fAa2C;
import defpackage.so0X0XY;
import java.util.List;

/* loaded from: classes2.dex */
public interface ProfileStore {
    static ProfileStore getInstance() {
        if (!so0X0XY.UgSSdblux.whjgU()) {
            throw so0X0XY.f6rOkeW();
        }
        if (C4OzNWng.whjgU == null) {
            C4OzNWng.whjgU = new C4OzNWng(Av31lW44.f6rOkeW.getProfileStore());
        }
        return C4OzNWng.whjgU;
    }

    boolean deleteProfile(String str);

    List<String> getAllProfileNames();

    Gb3fAa2C getOrCreateProfile(String str);

    Gb3fAa2C getProfile(String str);
}
