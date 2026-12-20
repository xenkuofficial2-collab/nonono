package defpackage;

import java.Ads_io.File;
import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final /* synthetic */ class fSs51 implements dLG4I {
    public final /* synthetic */ LinkedHashMap AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ LinkedHashMap QVd7WzeM;

    public /* synthetic */ fSs51(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = linkedHashMap;
        this.QVd7WzeM = linkedHashMap2;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        LinkedHashMap linkedHashMap = this.QVd7WzeM;
        LinkedHashMap linkedHashMap2 = this.AAWjF6fH;
        String str = (String) obj;
        switch (i) {
            case 0:
                str.getClass();
                File ezDzCv6 = Model3D_q6eSUR5E.ezDzCv6(linkedHashMap2, linkedHashMap, str);
                if (ezDzCv6 != null) {
                    return GQ54eJClC.hnbcH(ezDzCv6);
                }
                return null;
            default:
                str.getClass();
                File ezDzCv62 = Model3D_q6eSUR5E.ezDzCv6(linkedHashMap2, linkedHashMap, str);
                if (ezDzCv62 != null) {
                    return GQ54eJClC.hnbcH(ezDzCv62);
                }
                return null;
        }
    }
}
