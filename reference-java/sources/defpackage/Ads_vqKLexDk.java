package defpackage;

import android.content.Context;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import java.util.Objects;

/* loaded from: classes.dex */
public final class Ads_vqKLexDk extends Ads_p2 {
    public final /* synthetic */ t1 UgSSdblux;
    public final /* synthetic */ c12 ezDzCv6;
    public final /* synthetic */ pj l844Z;
    public final /* synthetic */ String ul9uLJUM;
    public final /* synthetic */ Context whjgU;

    public Ads_vqKLexDk(t1 t1Var, Context context, c12 c12Var, String str, pj pjVar) {
        this.whjgU = context;
        this.ezDzCv6 = c12Var;
        this.ul9uLJUM = str;
        this.l844Z = pjVar;
        Objects.requireNonNull(t1Var);
        this.UgSSdblux = t1Var;
    }

    @Override // defpackage.Ads_p2
    public final Object ezDzCv6(cu cuVar) {
        return cuVar.u1FG3qB(new Pb4JcqXq(this.whjgU), this.ezDzCv6, this.ul9uLJUM, this.l844Z, ModuleDescriptor.MODULE_VERSION);
    }

    @Override // defpackage.Ads_p2
    public final Object f6rOkeW() {
        t1.kYyJL6z(this.whjgU, "banner");
        return new ol0();
    }

    @Override // defpackage.Ads_p2
    public final /* synthetic */ Object whjgU() {
        return ((Ads_ig) this.UgSSdblux.ADIKda).VqSO4Lt(this.whjgU, this.ezDzCv6, this.ul9uLJUM, this.l844Z, 1);
    }
}
