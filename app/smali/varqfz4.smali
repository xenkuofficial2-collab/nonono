.class public abstract Lvarqfz4;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final HFMOOd6dn:LDataModel_V5wTnZ;

.field public static final UgSSdblux:LDataModel_V5wTnZ;

.field public static final ezDzCv6:LDataModel_V5wTnZ;

.field public static final f6rOkeW:LDataModel_V5wTnZ;

.field public static final l844Z:LDataModel_V5wTnZ;

.field public static final ul9uLJUM:F

.field public static final whjgU:LDataModel_V5wTnZ;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    sput-object v0, Lvarqfz4;->f6rOkeW:LDataModel_V5wTnZ;

    new-instance v0, Lzoc2E;

    const/high16 v1, 0x43b40000    # 360.0f

    invoke-direct {v0, v1}, Lzoc2E;-><init>(F)V

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    sput-object v0, Lvarqfz4;->whjgU:LDataModel_V5wTnZ;

    invoke-static {}, Lcom/alluka/keyflawx/ui/PanelLayoutPersistence;->loadLandscapeRightWidthDp()Lzoc2E;

    move-result-object v0

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    sput-object v0, Lvarqfz4;->ezDzCv6:LDataModel_V5wTnZ;

    const/high16 v0, 0x437a0000    # 250.0f

    sput v0, Lvarqfz4;->ul9uLJUM:F

    new-instance v0, Lzoc2E;

    const/high16 v1, 0x43c80000    # 400.0f

    invoke-direct {v0, v1}, Lzoc2E;-><init>(F)V

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    sput-object v0, Lvarqfz4;->l844Z:LDataModel_V5wTnZ;

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v1

    sput-object v1, Lvarqfz4;->UgSSdblux:LDataModel_V5wTnZ;

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    sput-object v0, Lvarqfz4;->HFMOOd6dn:LDataModel_V5wTnZ;

    return-void
.end method

.method public static f6rOkeW()Z
    .locals 1

    sget-object v0, Lvarqfz4;->f6rOkeW:LDataModel_V5wTnZ;

    invoke-virtual {v0}, LDataModel_V5wTnZ;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method
