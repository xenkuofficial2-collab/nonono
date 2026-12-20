package defpackage;

import android.content.Context;

/* loaded from: classes2.dex */
public final /* synthetic */ class m00 implements h21 {
    public final /* synthetic */ Object ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ Object ul9uLJUM;
    public final /* synthetic */ Object whjgU;

    public /* synthetic */ m00(int i, Object obj, Object obj2, Object obj3) {
        this.f6rOkeW = i;
        this.whjgU = obj;
        this.ezDzCv6 = obj2;
        this.ul9uLJUM = obj3;
    }

    @Override // defpackage.h21
    public final Object apply(Object obj) {
        int i = this.f6rOkeW;
        Object obj2 = this.ul9uLJUM;
        Object obj3 = this.ezDzCv6;
        Object obj4 = this.whjgU;
        switch (i) {
            case 0:
                zm0 zm0Var = (zm0) obj;
                x xVar = new x((Context) obj4);
                xVar.ezDzCv6 = zm0Var.wG8XtF;
                xVar.UgSSdblux = zm0Var.YjE2wtb2.toString();
                xVar.l844Z = ((vQk05GH) obj3).ADIKda;
                xVar.ul9uLJUM = ((mn0) obj2).HFMOOd6dn;
                return xVar;
            case 1:
                UI_zs zsVar = (UI_zs) obj4;
                if (((zm0) obj3).HyZdy) {
                    zsVar.CaRhJh1();
                }
                zsVar.VyNX2();
                zsVar.onPause();
                return ((dv) obj2).BeCsUfuE();
            case 2:
                UI_zs zsVar2 = (UI_zs) obj4;
                if (((zm0) obj3).HyZdy) {
                    zsVar2.CaRhJh1();
                }
                zsVar2.VyNX2();
                zsVar2.onPause();
                return ((jv) obj2).BeCsUfuE();
            default:
                UI_zs zsVar3 = (UI_zs) obj4;
                if (((zm0) obj3).HyZdy) {
                    zsVar3.CaRhJh1();
                }
                zsVar3.VyNX2();
                zsVar3.onPause();
                return ((qv) obj2).BeCsUfuE();
        }
    }
}
