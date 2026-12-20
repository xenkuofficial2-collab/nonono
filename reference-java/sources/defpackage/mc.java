package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class mc implements r0, ZqhwpIqb, y71 {
    public final /* synthetic */ pq ADIKda;

    public mc(Graphics_g70 g70Var, pq pqVar) {
        this.ADIKda = pqVar;
        Objects.requireNonNull(g70Var);
    }

    @Override // defpackage.y71
    public void efpUr(Throwable th) {
        int i = s90.whjgU;
        s90.ul9uLJUM("Failed to load media data due to video view load failure.");
        this.ADIKda.whjgU(th);
    }

    @Override // defpackage.y71
    /* renamed from: rGxYDgGQl */
    public void mo311rGxYDgGQl(Object obj) {
        UI_zs zsVar = (UI_zs) obj;
        pq pqVar = this.ADIKda;
        if (zsVar == null) {
            pqVar.whjgU(new dg0(1, "Missing webview from video view future."));
            return;
        }
        zsVar.f14kZkD("/video", new Ads_ng(7, new zk(4, pqVar)));
        zsVar.jFnKp();
    }

    @Override // defpackage.r0
    public void ul9uLJUM(s0 s0Var) {
        this.ADIKda.whjgU(s0Var);
    }

    @Override // defpackage.ZqhwpIqb
    public void vnhhF08tq(NmSZyOoG nmSZyOoG) {
        this.ADIKda.whjgU(new RuntimeException("Connection failed."));
    }

    public mc(JCr8p jCr8p, pq pqVar) {
        this.ADIKda = pqVar;
    }

    public mc(pq pqVar) {
        this.ADIKda = pqVar;
    }
}
