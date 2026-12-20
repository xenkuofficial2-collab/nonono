package defpackage;

/* loaded from: classes2.dex */
public final class y80 {
    public final da0 f6rOkeW;

    public y80(da0 da0Var) {
        this.f6rOkeW = da0Var;
    }

    public final boolean f6rOkeW(xu0 xu0Var) {
        boolean BeCsUfuE = xu0Var.BeCsUfuE();
        d32 d32Var = d32.ADIKda;
        da0 da0Var = this.f6rOkeW;
        if (BeCsUfuE) {
            Analytics_xm f6rOkeW = da0Var.f6rOkeW();
            f6rOkeW.kYyJL6z("action", "aq_ad_closed");
            f6rOkeW.kYyJL6z("gqi", xu0Var.YjE2wtb2());
            f6rOkeW.kYyJL6z("aq_ad_duration", String.valueOf(xu0Var.wDcZsq()));
            f6rOkeW.kYyJL6z("aq_ad_bounce_cnt", String.valueOf(xu0Var.JDp16()));
            f6rOkeW.kYyJL6z("aq_time_away", String.valueOf(xu0Var.j8bBm6Bc()));
            return f6rOkeW.YjE2wtb2().equals(d32Var);
        }
        Analytics_xm f6rOkeW2 = da0Var.f6rOkeW();
        f6rOkeW2.kYyJL6z("action", "aq_ad_kill");
        f6rOkeW2.kYyJL6z("gqi", xu0Var.YjE2wtb2());
        f6rOkeW2.kYyJL6z("aq_ad_duration", String.valueOf(xu0Var.wDcZsq()));
        f6rOkeW2.kYyJL6z("aq_ad_bounce_cnt", String.valueOf(xu0Var.JDp16()));
        f6rOkeW2.kYyJL6z("aq_time_away", String.valueOf(xu0Var.j8bBm6Bc()));
        f6rOkeW2.kYyJL6z("aq_is_os_kill", String.valueOf(xu0Var.lfEweIeJ()));
        return f6rOkeW2.YjE2wtb2().equals(d32Var);
    }
}
