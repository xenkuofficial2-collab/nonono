.class public final LdZhwOV;
.super LWPeoRG;
.source "SourceFile"

# interfaces
.implements Lp2qBjXAnJ;


# instance fields
.field public LjzdkTaiR:LPoseTrack_ySJ5HDW;


# virtual methods
.method public final Iae6nVod2()V
    .locals 3

    sget-object v0, LGraphics_yhKfRoIU;->rj2oTU:LGraphics_yhKfRoIU;

    new-instance v1, LPoseTrack_ySJ5HDW;

    const/16 v2, 0x8

    invoke-direct {v1, v2}, LPoseTrack_ySJ5HDW;-><init>(I)V

    invoke-static {p0, v0, v1}, LEffectDef_sTjtLM2WD;->rDKpR1(LsBrs9isV1;Ljava/lang/Object;LdLG4I;)V

    return-void
.end method

.method public final YjE2wtb2(Lve0l8Zy8R;)V
    .locals 3

    sget-object v0, LGraphics_yhKfRoIU;->rj2oTU:LGraphics_yhKfRoIU;

    new-instance v1, LGraphics_EvuP78JL3;

    const/16 v2, 0x8

    invoke-direct {v1, v2, p1}, LGraphics_EvuP78JL3;-><init>(ILjava/lang/Object;)V

    invoke-static {p0, v0, v1}, LEffectDef_sTjtLM2WD;->rDKpR1(LsBrs9isV1;Ljava/lang/Object;LdLG4I;)V

    iget-object p0, p0, LdZhwOV;->LjzdkTaiR:LPoseTrack_ySJ5HDW;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method
