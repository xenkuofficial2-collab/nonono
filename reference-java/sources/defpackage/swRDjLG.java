package defpackage;

import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public abstract class swRDjLG extends CancellationException {
    public final /* synthetic */ int ADIKda;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public /* synthetic */ swRDjLG(String str, int i) {
        super(str);
        this.ADIKda = i;
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        switch (this.ADIKda) {
            case 0:
                setStackTrace(EffectDef_q6Jrxn.ezDzCv6);
                break;
            case 1:
                setStackTrace(EffectDef_ZbzY8.ezDzCv6);
                break;
            default:
                setStackTrace(GLRender_Nah0nt.l844Z);
                break;
        }
        return this;
    }
}
