package defpackage;

import android.opengl.GLES20;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class GLRender_UDlHfB1nZ implements OeH2scV0n {
    public final /* synthetic */ GLRender_q04aYW AAWjF6fH;
    public final /* synthetic */ int ADIKda;

    public /* synthetic */ GLRender_UDlHfB1nZ(GLRender_q04aYW q04ayw, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = q04ayw;
    }

    @Override // defpackage.OeH2scV0n
    public final Object f6rOkeW() {
        Object obj;
        int i = this.ADIKda;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        GLRender_q04aYW q04ayw = this.AAWjF6fH;
        switch (i) {
            case 0:
                if (!q04ayw.Nz1TwXGk) {
                    break;
                } else {
                    List w1oFEcp8 = oq9Xze3p.w1oFEcp8(new DataModel_ghIqyIBc("vertex texture units", 35660, 2), new DataModel_ghIqyIBc("combined texture units", 35661, 9), new DataModel_ghIqyIBc("vertex attributes", 34921, 8));
                    ArrayList arrayList = new ArrayList(vughN.nRQYckxJL(w1oFEcp8, 10));
                    Iterator it = w1oFEcp8.iterator();
                    while (true) {
                        int i2 = 0;
                        if (!it.hasNext()) {
                            int size = arrayList.size();
                            while (true) {
                                if (i2 < size) {
                                    obj = arrayList.get(i2);
                                    i2++;
                                    VJErO4 vJErO4 = (VJErO4) obj;
                                    if (vJErO4.ezDzCv6 < vJErO4.ul9uLJUM) {
                                    }
                                } else {
                                    obj = null;
                                }
                            }
                            VJErO4 vJErO42 = (VJErO4) obj;
                            if (vJErO42 == null) {
                                break;
                            }
                        } else {
                            DataModel_ghIqyIBc ghiqyibc = (DataModel_ghIqyIBc) it.next();
                            String str = (String) ghiqyibc.ADIKda;
                            int intValue = ((Number) ghiqyibc.AAWjF6fH).intValue();
                            int intValue2 = ((Number) ghiqyibc.QVd7WzeM).intValue();
                            GLES20.glGetIntegerv(intValue, new int[1], 0);
                            arrayList.add(new VJErO4(e1tzrtY.LyrUgTu, str, r5[0], intValue2));
                        }
                    }
                }
                break;
            case 1:
                q04ayw.nxY6Wnl.UgSSdblux();
                break;
            default:
                q04ayw.nxY6Wnl.UgSSdblux();
                break;
        }
        return rHta768t;
    }
}
