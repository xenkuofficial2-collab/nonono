package defpackage;

/* loaded from: classes.dex */
public abstract class GYt7G {
    public final Kv4QAQ8 f6rOkeW;

    public GYt7G(OeH2scV0n oeH2scV0n) {
        this.f6rOkeW = new Kv4QAQ8(oeH2scV0n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final qSmQx ezDzCv6(UI_l8wZe l8wze, qSmQx qsmqx) {
        vlDiXePE vldixepe = null;
        if (qsmqx instanceof vlDiXePE) {
            if (l8wze.whjgU) {
                vldixepe = (vlDiXePE) qsmqx;
                vldixepe.f6rOkeW.setValue(l8wze.f6rOkeW());
            }
        } else if (qsmqx instanceof Utno4k) {
            if ((l8wze.f6rOkeW || l8wze.UgSSdblux != null) && !l8wze.whjgU) {
                Utno4k utno4k = (Utno4k) qsmqx;
                if (EffectDef_kpF3wsvz.efpUr(l8wze.f6rOkeW(), utno4k.f6rOkeW)) {
                    vldixepe = utno4k;
                }
            }
        } else if (qsmqx instanceof SwfZIA) {
            l8wze.getClass();
        }
        if (vldixepe != null) {
            return vldixepe;
        }
        if (!l8wze.whjgU) {
            return new Utno4k(l8wze.f6rOkeW());
        }
        Object obj = l8wze.UgSSdblux;
        MQJI7Wx mQJI7Wx = (MQJI7Wx) l8wze.l844Z;
        if (mQJI7Wx == null) {
            mQJI7Wx = Graphics_yhKfRoIU.nccOKIk2y;
        }
        return new vlDiXePE(new DataModel_V5wTnZ(obj, mQJI7Wx));
    }

    public abstract UI_l8wZe f6rOkeW(Object obj);

    public qSmQx whjgU() {
        return this.f6rOkeW;
    }
}
