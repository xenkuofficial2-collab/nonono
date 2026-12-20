package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e38oe extends IXGHJBu {
    public static final e38oe ezDzCv6;

    static {
        int i = 1;
        ezDzCv6 = new e38oe(0, i, i);
    }

    @Override // defpackage.IXGHJBu
    public final void f6rOkeW(ZsGXTw2sM zsGXTw2sM, DyJKHc dyJKHc, yCstJF ycstjf, PoseTrack_d2cKHXQx d2ckhxqx, PvaL6uX pvaL6uX) {
        vu2EyTO vu2eyto;
        d1j8kzvbl d1j8kzvblVar = (d1j8kzvbl) zsGXTw2sM.UgSSdblux(0);
        J0ipPBO j0ipPBO = (J0ipPBO) d2ckhxqx.QVd7WzeM;
        if (j0ipPBO == null || ((WGSOn) j0ipPBO.HFMOOd6dn(d1j8kzvblVar)) == null) {
            return;
        }
        ArrayList arrayList = (ArrayList) d2ckhxqx.f6rOkeW;
        if (arrayList != null && (vu2eyto = (vu2EyTO) arrayList.remove(arrayList.size() - 1)) != null) {
            d2ckhxqx.l844Z = vu2eyto;
        }
        j0ipPBO.QVd7WzeM(d1j8kzvblVar);
    }
}
