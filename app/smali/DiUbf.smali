.class public final LDiUbf;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final AAWjF6fH:LDataModel_V5wTnZ;

.field public final ADIKda:LDataModel_V5wTnZ;

.field public final ETXmI:LDataModel_V5wTnZ;

.field public final HFMOOd6dn:LDataModel_V5wTnZ;

.field public final QVd7WzeM:LDataModel_V5wTnZ;

.field public final UgSSdblux:LDataModel_V5wTnZ;

.field public final ezDzCv6:LDataModel_V5wTnZ;

.field public final f6rOkeW:Ljava/lang/String;

.field public final l844Z:LDataModel_V5wTnZ;

.field public final pCMOplmOO:LDataModel_V5wTnZ;

.field public final ul9uLJUM:LDataModel_V5wTnZ;

.field public final whjgU:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;LQWR0q2V;Ljava/lang/String;)V
    .locals 2

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LDiUbf;->f6rOkeW:Ljava/lang/String;

    iput-object p3, p0, LDiUbf;->whjgU:Ljava/lang/String;

    invoke-static {p2}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object p1

    iput-object p1, p0, LDiUbf;->ezDzCv6:LDataModel_V5wTnZ;

    const/4 p1, 0x0

    invoke-static {p1}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object p2

    iput-object p2, p0, LDiUbf;->ul9uLJUM:LDataModel_V5wTnZ;

    invoke-static {p1}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object p2

    iput-object p2, p0, LDiUbf;->l844Z:LDataModel_V5wTnZ;

    invoke-static {p1}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object p2

    iput-object p2, p0, LDiUbf;->UgSSdblux:LDataModel_V5wTnZ;

    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p2}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object p3

    iput-object p3, p0, LDiUbf;->HFMOOd6dn:LDataModel_V5wTnZ;

    new-instance p3, LGXIrryl0;

    const-wide/16 v0, 0x0

    invoke-direct {p3, v0, v1}, LGXIrryl0;-><init>(J)V

    invoke-static {p3}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object p3

    iput-object p3, p0, LDiUbf;->pCMOplmOO:LDataModel_V5wTnZ;

    sget-object p3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p3}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object p3

    iput-object p3, p0, LDiUbf;->ADIKda:LDataModel_V5wTnZ;

    sget-object p3, LJUSbAW;->ADIKda:LJUSbAW;

    invoke-static {p3}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object p3

    iput-object p3, p0, LDiUbf;->AAWjF6fH:LDataModel_V5wTnZ;

    invoke-static {p2}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object p2

    iput-object p2, p0, LDiUbf;->QVd7WzeM:LDataModel_V5wTnZ;

    invoke-static {p1}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object p1

    iput-object p1, p0, LDiUbf;->ETXmI:LDataModel_V5wTnZ;

    return-void
.end method


# virtual methods
.method public final UgSSdblux(LxDn4fNikm;)V
    .locals 2

    iget-object v0, p0, LDiUbf;->l844Z:LDataModel_V5wTnZ;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LDataModel_V5wTnZ;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0}, LDiUbf;->whjgU()LxDn4fNikm;

    move-result-object v0

    invoke-static {p1, v0}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, LDiUbf;->UgSSdblux:LDataModel_V5wTnZ;

    invoke-virtual {v0, v1}, LDataModel_V5wTnZ;->setValue(Ljava/lang/Object;)V

    :cond_0
    iget-object p0, p0, LDiUbf;->ul9uLJUM:LDataModel_V5wTnZ;

    invoke-virtual {p0, p1}, LDataModel_V5wTnZ;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final ezDzCv6()LQWR0q2V;
    .locals 0

    iget-object p0, p0, LDiUbf;->ezDzCv6:LDataModel_V5wTnZ;

    invoke-virtual {p0}, LDataModel_V5wTnZ;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LQWR0q2V;

    return-object p0
.end method

.method public final f6rOkeW()Z
    .locals 0

    iget-object p0, p0, LDiUbf;->QVd7WzeM:LDataModel_V5wTnZ;

    invoke-virtual {p0}, LDataModel_V5wTnZ;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method public final l844Z(J)V
    .locals 1

    new-instance v0, LGXIrryl0;

    invoke-direct {v0, p1, p2}, LGXIrryl0;-><init>(J)V

    iget-object p0, p0, LDiUbf;->pCMOplmOO:LDataModel_V5wTnZ;

    invoke-virtual {p0, v0}, LDataModel_V5wTnZ;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final ul9uLJUM(LxDn4fNikm;LVlqFMIt;)Z
    .locals 0

    iget-object p0, p0, LDiUbf;->UgSSdblux:LDataModel_V5wTnZ;

    invoke-virtual {p0}, LDataModel_V5wTnZ;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LxDn4fNikm;

    invoke-static {p0, p1}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    invoke-virtual {p2}, LVlqFMIt;->whjgU()Z

    move-result p0

    if-eqz p0, :cond_0

    invoke-virtual {p2}, LVlqFMIt;->ezDzCv6()Z

    move-result p0

    if-eqz p0, :cond_0

    invoke-static {p2}, LEffectDef_wUzRf;->HyZdy(LVlqFMIt;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public final whjgU()LxDn4fNikm;
    .locals 0

    iget-object p0, p0, LDiUbf;->ul9uLJUM:LDataModel_V5wTnZ;

    invoke-virtual {p0}, LDataModel_V5wTnZ;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LxDn4fNikm;

    return-object p0
.end method
