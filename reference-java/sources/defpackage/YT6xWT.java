package defpackage;

/* loaded from: classes.dex */
public final class YT6xWT implements YwNa7r {
    public final /* synthetic */ bcOBOeMNL AAWjF6fH;
    public final /* synthetic */ utsFAYc ADIKda;
    public final /* synthetic */ float[] ETXmI;
    public final /* synthetic */ DataModel_EyVXRY QVd7WzeM;
    public final /* synthetic */ bcOBOeMNL yzolvGg;

    public YT6xWT(utsFAYc utsfayc, bcOBOeMNL bcoboemnl, DataModel_EyVXRY eyVXRY, float[] fArr, bcOBOeMNL bcoboemnl2) {
        this.ADIKda = utsfayc;
        this.AAWjF6fH = bcoboemnl;
        this.QVd7WzeM = eyVXRY;
        this.ETXmI = fArr;
        this.yzolvGg = bcoboemnl2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // defpackage.YwNa7r
    /* renamed from: f6rOkeW, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object ul9uLJUM(yA6ynq ya6ynq, Skjdi skjdi) {
        Ln5F1O ln5F1O;
        int i;
        yA6ynq ya6ynq2;
        if (skjdi instanceof Ln5F1O) {
            ln5F1O = (Ln5F1O) skjdi;
            int i2 = ln5F1O.ETXmI;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ln5F1O.ETXmI = i2 - Integer.MIN_VALUE;
                Object obj = ln5F1O.AAWjF6fH;
                i = ln5F1O.ETXmI;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                bcOBOeMNL bcoboemnl = this.AAWjF6fH;
                if (i != 0) {
                    UI_s6jImW7A.rGxYDgGQl(obj);
                    if (ya6ynq == null) {
                        DataModel_eQlr9C eqlr9c = Yd2KZ.f6rOkeW;
                        bcoboemnl.setValue(null);
                        return rHta768t;
                    }
                    NYQxJsd nYQxJsd = c3510L.f6rOkeW;
                    UylqocfV uylqocfV = new UylqocfV(ya6ynq, this.QVd7WzeM, this.ETXmI, this.ADIKda, null, 10);
                    ln5F1O.ADIKda = ya6ynq;
                    ln5F1O.ETXmI = 1;
                    obj = EffectDef_kpF3wsvz.K54fJgGL(nYQxJsd, uylqocfV, ln5F1O);
                    cHVQD chvqd = cHVQD.ADIKda;
                    if (obj == chvqd) {
                        return chvqd;
                    }
                    ya6ynq2 = ya6ynq;
                } else {
                    if (i != 1) {
                        Analytics_xd5R7wH.UgSSdblux("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ya6ynq2 = ln5F1O.ADIKda;
                    UI_s6jImW7A.rGxYDgGQl(obj);
                }
                Sbd8iluR sbd8iluR = (Sbd8iluR) obj;
                DataModel_yluye yluyeVar = sbd8iluR != null ? new DataModel_yluye(ya6ynq2, sbd8iluR) : null;
                DataModel_eQlr9C eqlr9c2 = Yd2KZ.f6rOkeW;
                bcoboemnl.setValue(yluyeVar);
                this.yzolvGg.setValue(this.ADIKda);
                return rHta768t;
            }
        }
        ln5F1O = new Ln5F1O(this, skjdi);
        Object obj2 = ln5F1O.AAWjF6fH;
        i = ln5F1O.ETXmI;
        RHta768t rHta768t2 = RHta768t.f6rOkeW;
        bcOBOeMNL bcoboemnl2 = this.AAWjF6fH;
        if (i != 0) {
        }
        Sbd8iluR sbd8iluR2 = (Sbd8iluR) obj2;
        if (sbd8iluR2 != null) {
        }
        DataModel_eQlr9C eqlr9c22 = Yd2KZ.f6rOkeW;
        bcoboemnl2.setValue(yluyeVar);
        this.yzolvGg.setValue(this.ADIKda);
        return rHta768t2;
    }
}
