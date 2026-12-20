package defpackage;

/* loaded from: classes2.dex */
public final /* synthetic */ class f70 implements o71 {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ g71 whjgU;

    public /* synthetic */ f70(g71 g71Var, int i) {
        this.f6rOkeW = i;
        this.whjgU = g71Var;
    }

    @Override // defpackage.o71
    public final h2YQEP wZgCypW(Object obj) {
        int i = this.f6rOkeW;
        g71 g71Var = this.whjgU;
        UI_zs zsVar = (UI_zs) obj;
        switch (i) {
            case 0:
                if (zsVar != null) {
                    return g71Var;
                }
                throw new dg0(1, "Retrieve Web View from image ad response failed.");
            default:
                if (zsVar != null) {
                    if (((Boolean) g5.l844Z.ezDzCv6.f6rOkeW(PoseTrack_tc.N9K9Osmg)).booleanValue() || zsVar.HFMOOd6dn() != null) {
                        return g71Var;
                    }
                }
                throw new dg0(1, "Retrieve video view in html5 ad response failed.");
        }
    }
}
