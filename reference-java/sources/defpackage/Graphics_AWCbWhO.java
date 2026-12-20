package defpackage;

import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* loaded from: classes.dex */
public final class Graphics_AWCbWhO extends pI9VjHN {
    public final int ezDzCv6;
    public final long whjgU;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Graphics_AWCbWhO(long j, int i) {
        super(r0);
        ColorFilter porterDuffColorFilter;
        if (Build.VERSION.SDK_INT >= 29) {
            MediaCodec_glQZ3n.rj2oTU();
            porterDuffColorFilter = MediaCodec_glQZ3n.l844Z(Timeline_an1.nRQYckxJL(j), EffectDef_kg2B870dM.jFnKp(i));
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(Timeline_an1.nRQYckxJL(j), EffectDef_kg2B870dM.DeqBrqJkz(i));
        }
        this.whjgU = j;
        this.ezDzCv6 = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Graphics_AWCbWhO)) {
            return false;
        }
        Graphics_AWCbWhO aWCbWhO = (Graphics_AWCbWhO) obj;
        return FLGa5.ul9uLJUM(this.whjgU, aWCbWhO.whjgU) && this.ezDzCv6 == aWCbWhO.ezDzCv6;
    }

    public final int hashCode() {
        int i = FLGa5.LyrUgTu;
        return Integer.hashCode(this.ezDzCv6) + (Long.hashCode(this.whjgU) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        lwH0w.v1apS(this.whjgU, ", blendMode=", sb);
        sb.append((Object) EffectDef_yk.Je7HgT(this.ezDzCv6));
        sb.append(')');
        return sb.toString();
    }
}
