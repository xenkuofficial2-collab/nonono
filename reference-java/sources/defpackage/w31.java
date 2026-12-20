package defpackage;

import java.util.Comparator;

/* loaded from: classes2.dex */
public final class w31 extends y31 {
    public static final y31 UgSSdblux(int i) {
        return i < 0 ? y31.whjgU : i > 0 ? y31.ezDzCv6 : y31.f6rOkeW;
    }

    @Override // defpackage.y31
    public final y31 ezDzCv6(boolean Ads_z, boolean z2) {
        return UgSSdblux(Boolean.compare(z2, Ads_z));
    }

    @Override // defpackage.y31
    public final y31 f6rOkeW(Object obj, Object obj2, Comparator comparator) {
        return UgSSdblux(comparator.compare(obj, obj2));
    }

    @Override // defpackage.y31
    public final int l844Z() {
        return 0;
    }

    @Override // defpackage.y31
    public final y31 ul9uLJUM(boolean Ads_z, boolean z2) {
        return UgSSdblux(Boolean.compare(Ads_z, z2));
    }

    @Override // defpackage.y31
    public final y31 whjgU(int i, int i2) {
        return UgSSdblux(Integer.compare(i, i2));
    }
}
