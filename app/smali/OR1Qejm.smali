.class public abstract LOR1Qejm;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final f6rOkeW:LDataModel_rDGEZzxE;

.field public static final whjgU:LDataModel_V5wTnZ;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LDataModel_rDGEZzxE;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LDataModel_rDGEZzxE;-><init>(I)V

    sput-object v0, LOR1Qejm;->f6rOkeW:LDataModel_rDGEZzxE;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    sput-object v0, LOR1Qejm;->whjgU:LDataModel_V5wTnZ;

    return-void
.end method

.method public static f6rOkeW()V
    .locals 2

    sget-object v0, LOR1Qejm;->f6rOkeW:LDataModel_rDGEZzxE;

    invoke-virtual {v0}, LDataModel_rDGEZzxE;->HFMOOd6dn()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    if-gez v1, :cond_0

    const/4 v1, 0x0

    :cond_0
    invoke-virtual {v0, v1}, LDataModel_rDGEZzxE;->ADIKda(I)V

    return-void
.end method
