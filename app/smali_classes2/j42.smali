.class public final Lj42;
.super LBilling_xy1;
.source "SourceFile"


# virtual methods
.method public final ADIKda(Ljava/lang/Object;)Z
    .locals 2

    sget-object p1, LBilling_xy1;->LyrUgTu:LEffectDef_p54LN8d;

    const/4 v0, 0x0

    sget-object v1, LBilling_xy1;->wZgCypW:Ljava/lang/Object;

    invoke-virtual {p1, p0, v0, v1}, LEffectDef_p54LN8d;->tbvUv(LBilling_xy1;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-static {p0}, LBilling_xy1;->whjgU(LBilling_xy1;)V

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method
