.class public final LOSk2R;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LNBaEN;


# instance fields
.field public final ezDzCv6:LDataModel_V5wTnZ;

.field public f6rOkeW:LOeH2scV0n;

.field public whjgU:LDataModel_V5wTnZ;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    iput-object v0, p0, LOSk2R;->ezDzCv6:LDataModel_V5wTnZ;

    return-void
.end method


# virtual methods
.method public final f6rOkeW()J
    .locals 3

    iget-object v0, p0, LOSk2R;->whjgU:LDataModel_V5wTnZ;

    if-nez v0, :cond_1

    iget-object v0, p0, LOSk2R;->f6rOkeW:LOeH2scV0n;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LOeH2scV0n;->f6rOkeW()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYycEtMW9G;

    iget-wide v0, v0, LYycEtMW9G;->f6rOkeW:J

    goto :goto_0

    :cond_0
    const-wide/16 v0, 0x0

    :goto_0
    new-instance v2, LYycEtMW9G;

    invoke-direct {v2, v0, v1}, LYycEtMW9G;-><init>(J)V

    invoke-static {v2}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    iput-object v0, p0, LOSk2R;->whjgU:LDataModel_V5wTnZ;

    const/4 v0, 0x0

    iput-object v0, p0, LOSk2R;->f6rOkeW:LOeH2scV0n;

    :cond_1
    iget-object p0, p0, LOSk2R;->whjgU:LDataModel_V5wTnZ;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, LDataModel_V5wTnZ;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LYycEtMW9G;

    iget-wide v0, p0, LYycEtMW9G;->f6rOkeW:J

    return-wide v0
.end method
