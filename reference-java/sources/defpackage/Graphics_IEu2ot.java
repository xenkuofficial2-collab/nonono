package defpackage;

import android.graphics.Bitmap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public final class Graphics_IEu2ot {
    public final boolean AAWjF6fH;
    public final Map ADIKda;
    public final int[] ETXmI;
    public final List HFMOOd6dn;
    public final boolean QVd7WzeM;
    public final float UgSSdblux;
    public final float ezDzCv6;
    public final Bitmap f6rOkeW;
    public final float l844Z;
    public final Map pCMOplmOO;
    public final List ul9uLJUM;
    public final float whjgU;
    public static final Graphics_gYOzq72AO yzolvGg = new Graphics_gYOzq72AO(12);
    public static final LinkedHashMap LyrUgTu = new LinkedHashMap();

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Graphics_IEu2ot(Bitmap bitmap, float f, float f2, List list, float f3, float f4, List list2, LinkedHashMap linkedHashMap, Map map, boolean Ads_z, boolean z2, int i) {
        this(bitmap, f, f2, list, f3, f4, r9, r1 != 0 ? r2 : linkedHashMap, (i & 256) != 0 ? r2 : map, (i & 512) != 0 ? false : Ads_z, (i & 1024) != 0 ? false : z2, (int[]) null);
        List list3 = (i & 64) != 0 ? null : list2;
        int i2 = i & Token.CATCH;
        LQieKsISC lQieKsISC = LQieKsISC.ADIKda;
    }

    public Graphics_IEu2ot(Bitmap bitmap, float f, float f2, List list, float f3, float f4, List list2, Map map, Map map2, boolean Ads_z, boolean z2, int[] iArr) {
        bitmap.getClass();
        list.getClass();
        map.getClass();
        map2.getClass();
        this.f6rOkeW = bitmap;
        this.whjgU = f;
        this.ezDzCv6 = f2;
        this.ul9uLJUM = list;
        this.l844Z = f3;
        this.UgSSdblux = f4;
        this.HFMOOd6dn = list2;
        this.pCMOplmOO = map;
        this.ADIKda = map2;
        this.AAWjF6fH = Ads_z;
        this.QVd7WzeM = z2;
        this.ETXmI = iArr;
    }
}
