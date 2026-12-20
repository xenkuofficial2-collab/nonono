package defpackage;

import java.Ads_io.File;
import java.util.Comparator;

/* loaded from: classes3.dex */
public final class EtuOudR16 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Long valueOf = Long.valueOf(((File) obj).lastModified());
        Long valueOf2 = Long.valueOf(((File) obj2).lastModified());
        if (valueOf == valueOf2) {
            return 0;
        }
        return valueOf.compareTo(valueOf2);
    }
}
