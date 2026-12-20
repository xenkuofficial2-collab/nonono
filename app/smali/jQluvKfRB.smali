.class public final LjQluvKfRB;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LGLtNW;


# instance fields
.field public AAWjF6fH:Z

.field public final ADIKda:LDataModel_rDGEZzxE;

.field public final ETXmI:LDataModel_rDGEZzxE;

.field public final HFMOOd6dn:[F

.field public final K9OlLG:LDataModel_j7erPF;

.field public final LyrUgTu:LDataModel_V5wTnZ;

.field public final QVd7WzeM:LDataModel_rDGEZzxE;

.field public final UgSSdblux:Z

.field public final VqSO4Lt:LDataModel_j7erPF;

.field public final ezDzCv6:LXDGk235gC;

.field public final f6rOkeW:I

.field public l844Z:LdLG4I;

.field public final pCMOplmOO:LDataModel_rDGEZzxE;

.field public final qLct9R1Ik:LDXIEHE;

.field public final rj2oTU:LLhQ5LrUVs;

.field public final ul9uLJUM:LDataModel_j7erPF;

.field public final wZgCypW:LG6YF8r;

.field public whjgU:LOeH2scV0n;

.field public final yzolvGg:Lm2OfPOg7;


# direct methods
.method public constructor <init>(FILOeH2scV0n;LXDGk235gC;)V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, LjQluvKfRB;->f6rOkeW:I

    iput-object p3, p0, LjQluvKfRB;->whjgU:LOeH2scV0n;

    iput-object p4, p0, LjQluvKfRB;->ezDzCv6:LXDGk235gC;

    new-instance p3, LDataModel_j7erPF;

    invoke-direct {p3, p1}, LDataModel_j7erPF;-><init>(F)V

    iput-object p3, p0, LjQluvKfRB;->ul9uLJUM:LDataModel_j7erPF;

    const/4 p3, 0x1

    iput-boolean p3, p0, LjQluvKfRB;->UgSSdblux:Z

    const/4 p4, 0x0

    if-nez p2, :cond_0

    new-array p2, p4, [F

    goto :goto_1

    :cond_0
    add-int/lit8 v0, p2, 0x2

    new-array v1, v0, [F

    move v2, p4

    :goto_0
    if-ge v2, v0, :cond_1

    int-to-float v3, v2

    add-int/lit8 v4, p2, 0x1

    int-to-float v4, v4

    div-float/2addr v3, v4

    aput v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    move-object p2, v1

    :goto_1
    iput-object p2, p0, LjQluvKfRB;->HFMOOd6dn:[F

    new-instance p2, LDataModel_rDGEZzxE;

    invoke-direct {p2, p4}, LDataModel_rDGEZzxE;-><init>(I)V

    iput-object p2, p0, LjQluvKfRB;->pCMOplmOO:LDataModel_rDGEZzxE;

    new-instance p2, LDataModel_rDGEZzxE;

    invoke-direct {p2, p4}, LDataModel_rDGEZzxE;-><init>(I)V

    iput-object p2, p0, LjQluvKfRB;->ADIKda:LDataModel_rDGEZzxE;

    new-instance p2, LDataModel_rDGEZzxE;

    invoke-direct {p2, p4}, LDataModel_rDGEZzxE;-><init>(I)V

    iput-object p2, p0, LjQluvKfRB;->QVd7WzeM:LDataModel_rDGEZzxE;

    new-instance p2, LDataModel_rDGEZzxE;

    invoke-direct {p2, p4}, LDataModel_rDGEZzxE;-><init>(I)V

    iput-object p2, p0, LjQluvKfRB;->ETXmI:LDataModel_rDGEZzxE;

    sget-object p2, Lm2OfPOg7;->AAWjF6fH:Lm2OfPOg7;

    iput-object p2, p0, LjQluvKfRB;->yzolvGg:Lm2OfPOg7;

    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p2}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object p2

    iput-object p2, p0, LjQluvKfRB;->LyrUgTu:LDataModel_V5wTnZ;

    new-instance p2, LG6YF8r;

    invoke-direct {p2, p4, p0}, LG6YF8r;-><init>(ILjava/lang/Object;)V

    iput-object p2, p0, LjQluvKfRB;->wZgCypW:LG6YF8r;

    iget-object p2, p0, LjQluvKfRB;->ezDzCv6:LXDGk235gC;

    invoke-interface {p2}, LldvGb;->UgSSdblux()Ljava/lang/Comparable;

    move-result-object p3

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->floatValue()F

    move-result p3

    invoke-interface {p2}, LldvGb;->pCMOplmOO()Ljava/lang/Comparable;

    move-result-object p2

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    move-result p2

    sub-float/2addr p2, p3

    const/4 p4, 0x0

    cmpg-float v0, p2, p4

    if-nez v0, :cond_2

    move p1, p4

    goto :goto_2

    :cond_2
    sub-float/2addr p1, p3

    div-float/2addr p1, p2

    :goto_2
    const/high16 p2, 0x3f800000    # 1.0f

    invoke-static {p1, p4, p2}, LEffectDef_p54LN8d;->j8bBm6Bc(FFF)F

    move-result p1

    invoke-static {p4, p4, p1}, LAudioDecodeAAC_Merged;->Nz1TwXGk(FFF)F

    move-result p1

    new-instance p2, LDataModel_j7erPF;

    invoke-direct {p2, p1}, LDataModel_j7erPF;-><init>(F)V

    iput-object p2, p0, LjQluvKfRB;->K9OlLG:LDataModel_j7erPF;

    new-instance p1, LDataModel_j7erPF;

    invoke-direct {p1, p4}, LDataModel_j7erPF;-><init>(F)V

    iput-object p1, p0, LjQluvKfRB;->VqSO4Lt:LDataModel_j7erPF;

    new-instance p1, LDXIEHE;

    const/4 p2, 0x2

    invoke-direct {p1, p2, p0}, LDXIEHE;-><init>(ILjava/lang/Object;)V

    iput-object p1, p0, LjQluvKfRB;->qLct9R1Ik:LDXIEHE;

    new-instance p1, LLhQ5LrUVs;

    invoke-direct {p1}, LLhQ5LrUVs;-><init>()V

    iput-object p1, p0, LjQluvKfRB;->rj2oTU:LLhQ5LrUVs;

    return-void
.end method


# virtual methods
.method public final ezDzCv6()F
    .locals 4

    iget-object v0, p0, LjQluvKfRB;->ezDzCv6:LXDGk235gC;

    invoke-interface {v0}, LldvGb;->UgSSdblux()Ljava/lang/Comparable;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-interface {v0}, LldvGb;->pCMOplmOO()Ljava/lang/Comparable;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    iget-object p0, p0, LjQluvKfRB;->ul9uLJUM:LDataModel_j7erPF;

    invoke-virtual {p0}, LDataModel_j7erPF;->HFMOOd6dn()F

    move-result p0

    invoke-interface {v0}, LldvGb;->UgSSdblux()Ljava/lang/Comparable;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-interface {v0}, LldvGb;->pCMOplmOO()Ljava/lang/Comparable;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    invoke-static {p0, v3, v0}, LEffectDef_p54LN8d;->j8bBm6Bc(FFF)F

    move-result p0

    sub-float/2addr v2, v1

    const/4 v0, 0x0

    cmpg-float v3, v2, v0

    if-nez v3, :cond_0

    move p0, v0

    goto :goto_0

    :cond_0
    sub-float/2addr p0, v1

    div-float/2addr p0, v2

    :goto_0
    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {p0, v0, v1}, LEffectDef_p54LN8d;->j8bBm6Bc(FFF)F

    move-result p0

    return p0
.end method

.method public final f6rOkeW(LWorkMgr_AkL4EL2G4;LcHE35Yq3;)Ljava/lang/Object;
    .locals 3

    new-instance v0, LGraphics_cGuGna;

    const/4 v1, 0x0

    const/16 v2, 0x10

    invoke-direct {v0, p0, p1, v1, v2}, LGraphics_cGuGna;-><init>(Ljava/lang/Object;Ljava/lang/Object;LSkjdi;I)V

    invoke-static {v0, p2}, LEffectDef_VVuLd;->AAWjF6fH(LHZG6iE9;LSkjdi;)Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LcHVQD;->ADIKda:LcHVQD;

    if-ne p0, p1, :cond_0

    return-object p0

    :cond_0
    sget-object p0, LRHta768t;->f6rOkeW:LRHta768t;

    return-object p0
.end method

.method public final ul9uLJUM(F)V
    .locals 3

    iget-boolean v0, p0, LjQluvKfRB;->UgSSdblux:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LjQluvKfRB;->ezDzCv6:LXDGk235gC;

    invoke-interface {v0}, LldvGb;->UgSSdblux()Ljava/lang/Comparable;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-interface {v0}, LldvGb;->pCMOplmOO()Ljava/lang/Comparable;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {p1, v1, v2}, LEffectDef_p54LN8d;->j8bBm6Bc(FFF)F

    move-result p1

    invoke-interface {v0}, LldvGb;->UgSSdblux()Ljava/lang/Comparable;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    move-result v1

    invoke-interface {v0}, LldvGb;->pCMOplmOO()Ljava/lang/Comparable;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    iget-object v2, p0, LjQluvKfRB;->HFMOOd6dn:[F

    invoke-static {p1, v1, v0, v2}, LPoseTrack_jBGSIfX;->l844Z(FFF[F)F

    move-result p1

    :cond_0
    iget-object p0, p0, LjQluvKfRB;->ul9uLJUM:LDataModel_j7erPF;

    invoke-virtual {p0, p1}, LDataModel_j7erPF;->ADIKda(F)V

    return-void
.end method

.method public final whjgU(F)V
    .locals 6

    iget-object v0, p0, LjQluvKfRB;->yzolvGg:Lm2OfPOg7;

    sget-object v1, Lm2OfPOg7;->ADIKda:Lm2OfPOg7;

    const/4 v2, 0x0

    const/high16 v3, 0x40000000    # 2.0f

    if-ne v0, v1, :cond_0

    iget-object v0, p0, LjQluvKfRB;->ADIKda:LDataModel_rDGEZzxE;

    invoke-virtual {v0}, LDataModel_rDGEZzxE;->HFMOOd6dn()I

    move-result v0

    int-to-float v0, v0

    iget-object v1, p0, LjQluvKfRB;->ETXmI:LDataModel_rDGEZzxE;

    invoke-virtual {v1}, LDataModel_rDGEZzxE;->HFMOOd6dn()I

    move-result v4

    int-to-float v4, v4

    div-float/2addr v4, v3

    sub-float/2addr v0, v4

    invoke-static {v0, v2}, Ljava/lang/Math;->max(FF)F

    move-result v0

    invoke-virtual {v1}, LDataModel_rDGEZzxE;->HFMOOd6dn()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v1, v3

    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    move-result v1

    goto :goto_0

    :cond_0
    iget-object v0, p0, LjQluvKfRB;->pCMOplmOO:LDataModel_rDGEZzxE;

    invoke-virtual {v0}, LDataModel_rDGEZzxE;->HFMOOd6dn()I

    move-result v0

    int-to-float v0, v0

    iget-object v1, p0, LjQluvKfRB;->QVd7WzeM:LDataModel_rDGEZzxE;

    invoke-virtual {v1}, LDataModel_rDGEZzxE;->HFMOOd6dn()I

    move-result v4

    int-to-float v4, v4

    div-float/2addr v4, v3

    sub-float/2addr v0, v4

    invoke-static {v0, v2}, Ljava/lang/Math;->max(FF)F

    move-result v0

    invoke-virtual {v1}, LDataModel_rDGEZzxE;->HFMOOd6dn()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v1, v3

    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    move-result v1

    :goto_0
    iget-object v3, p0, LjQluvKfRB;->K9OlLG:LDataModel_j7erPF;

    invoke-virtual {v3}, LDataModel_j7erPF;->HFMOOd6dn()F

    move-result v4

    add-float/2addr v4, p1

    iget-object p1, p0, LjQluvKfRB;->VqSO4Lt:LDataModel_j7erPF;

    invoke-virtual {p1}, LDataModel_j7erPF;->HFMOOd6dn()F

    move-result v5

    add-float/2addr v5, v4

    invoke-virtual {v3, v5}, LDataModel_j7erPF;->ADIKda(F)V

    invoke-virtual {p1, v2}, LDataModel_j7erPF;->ADIKda(F)V

    invoke-virtual {v3}, LDataModel_j7erPF;->HFMOOd6dn()F

    move-result p1

    iget-object v3, p0, LjQluvKfRB;->HFMOOd6dn:[F

    invoke-static {p1, v1, v0, v3}, LPoseTrack_jBGSIfX;->l844Z(FFF[F)F

    move-result p1

    iget-object v3, p0, LjQluvKfRB;->ezDzCv6:LXDGk235gC;

    invoke-interface {v3}, LldvGb;->UgSSdblux()Ljava/lang/Comparable;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-interface {v3}, LldvGb;->pCMOplmOO()Ljava/lang/Comparable;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    sub-float/2addr v0, v1

    cmpg-float v5, v0, v2

    if-nez v5, :cond_1

    move p1, v2

    goto :goto_1

    :cond_1
    sub-float/2addr p1, v1

    div-float/2addr p1, v0

    :goto_1
    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {p1, v2, v0}, LEffectDef_p54LN8d;->j8bBm6Bc(FFF)F

    move-result p1

    invoke-static {v4, v3, p1}, LAudioDecodeAAC_Merged;->Nz1TwXGk(FFF)F

    move-result p1

    iget-object v0, p0, LjQluvKfRB;->ul9uLJUM:LDataModel_j7erPF;

    invoke-virtual {v0}, LDataModel_j7erPF;->HFMOOd6dn()F

    move-result v0

    cmpg-float v0, p1, v0

    if-nez v0, :cond_2

    return-void

    :cond_2
    iget-object v0, p0, LjQluvKfRB;->l844Z:LdLG4I;

    if-eqz v0, :cond_3

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    invoke-interface {v0, p0}, LdLG4I;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_3
    invoke-virtual {p0, p1}, LjQluvKfRB;->ul9uLJUM(F)V

    return-void
.end method
