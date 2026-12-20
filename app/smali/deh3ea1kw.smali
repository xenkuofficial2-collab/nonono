.class public abstract Ldeh3ea1kw;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final UgSSdblux:LDataModel_V5wTnZ;

.field public static final ezDzCv6:LDataModel_V5wTnZ;

.field public static final f6rOkeW:LDataModel_V5wTnZ;

.field public static final l844Z:LDataModel_V5wTnZ;

.field public static final ul9uLJUM:LDataModel_V5wTnZ;

.field public static whjgU:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v0, 0x0

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v1

    sput-object v1, Ldeh3ea1kw;->f6rOkeW:LDataModel_V5wTnZ;

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v1

    sput-object v1, Ldeh3ea1kw;->ezDzCv6:LDataModel_V5wTnZ;

    sget-object v1, LuxoGxbTU;->ADIKda:LuxoGxbTU;

    invoke-static {v1}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v1

    sput-object v1, Ldeh3ea1kw;->ul9uLJUM:LDataModel_V5wTnZ;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v1}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v1

    sput-object v1, Ldeh3ea1kw;->l844Z:LDataModel_V5wTnZ;

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    sput-object v0, Ldeh3ea1kw;->UgSSdblux:LDataModel_V5wTnZ;

    return-void
.end method

.method public static f6rOkeW()V
    .locals 2

    sget-object v0, Ldeh3ea1kw;->f6rOkeW:LDataModel_V5wTnZ;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LDataModel_V5wTnZ;->setValue(Ljava/lang/Object;)V

    sput-object v1, Ldeh3ea1kw;->whjgU:Ljava/lang/String;

    sget-object v0, Ldeh3ea1kw;->ezDzCv6:LDataModel_V5wTnZ;

    invoke-virtual {v0, v1}, LDataModel_V5wTnZ;->setValue(Ljava/lang/Object;)V

    sget-object v0, Ldeh3ea1kw;->UgSSdblux:LDataModel_V5wTnZ;

    invoke-virtual {v0, v1}, LDataModel_V5wTnZ;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public static whjgU()Ljava/lang/String;
    .locals 1

    sget-object v0, Ldeh3ea1kw;->f6rOkeW:LDataModel_V5wTnZ;

    invoke-virtual {v0}, LDataModel_V5wTnZ;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method
