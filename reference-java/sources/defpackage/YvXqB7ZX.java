package defpackage;

/* loaded from: classes.dex */
public final class YvXqB7ZX {
    public final vu2EyTO f6rOkeW = new vu2EyTO(new yrOhTdDg[16]);

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005f -> B:10:0x0062). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f6rOkeW(G47j96X g47j96X, ZoQjxgQI zoQjxgQI) {
        jM3UaNrgC jm3uanrgc;
        int i;
        int i2;
        G47j96X g47j96X2;
        int i3;
        Object[] objArr;
        if (zoQjxgQI instanceof jM3UaNrgC) {
            jm3uanrgc = (jM3UaNrgC) zoQjxgQI;
            int i4 = jm3uanrgc.wZgCypW;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                jm3uanrgc.wZgCypW = i4 - Integer.MIN_VALUE;
                Object obj = jm3uanrgc.yzolvGg;
                i = jm3uanrgc.wZgCypW;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    vu2EyTO vu2eyto = this.f6rOkeW;
                    Object[] objArr2 = vu2eyto.ADIKda;
                    i2 = vu2eyto.QVd7WzeM;
                    g47j96X2 = g47j96X;
                    i3 = 0;
                    objArr = objArr2;
                    if (i3 < i2) {
                    }
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i2 = jm3uanrgc.ETXmI;
                    i3 = jm3uanrgc.QVd7WzeM;
                    objArr = jm3uanrgc.AAWjF6fH;
                    G47j96X g47j96X3 = jm3uanrgc.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    g47j96X2 = g47j96X3;
                    i3++;
                    if (i3 < i2) {
                        yrOhTdDg yrohtddg = (yrOhTdDg) objArr[i3];
                        GLRender_Bf9bOH bf9bOH = new GLRender_Bf9bOH(4, g47j96X2);
                        jm3uanrgc.ADIKda = g47j96X2;
                        jm3uanrgc.AAWjF6fH = objArr;
                        jm3uanrgc.QVd7WzeM = i3;
                        jm3uanrgc.ETXmI = i2;
                        jm3uanrgc.wZgCypW = 1;
                        Object AAWjF6fH = EffectDef_kg2B870dM.AAWjF6fH(yrohtddg, bf9bOH, jm3uanrgc);
                        cHVQD chvqd = cHVQD.ADIKda;
                        if (AAWjF6fH == chvqd) {
                            return chvqd;
                        }
                        i3++;
                        if (i3 < i2) {
                            return RHta768t.f6rOkeW;
                        }
                    }
                }
            }
        }
        jm3uanrgc = new jM3UaNrgC(this, zoQjxgQI);
        Object obj2 = jm3uanrgc.yzolvGg;
        i = jm3uanrgc.wZgCypW;
        if (i != 0) {
        }
    }
}
