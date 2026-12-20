.class public abstract LQrTrDPgdZ;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final ezDzCv6:LDataModel_V5wTnZ;

.field public static final f6rOkeW:LDataModel_rDGEZzxE;

.field public static ul9uLJUM:Ljava/lang/String;

.field public static final whjgU:LDataModel_V5wTnZ;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LDataModel_rDGEZzxE;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LDataModel_rDGEZzxE;-><init>(I)V

    sput-object v0, LQrTrDPgdZ;->f6rOkeW:LDataModel_rDGEZzxE;

    const/4 v0, 0x0

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v1

    sput-object v1, LQrTrDPgdZ;->whjgU:LDataModel_V5wTnZ;

    invoke-static {v0}, LEffectDef_lpDEzQ097;->Nz1TwXGk(Ljava/lang/Object;)LDataModel_V5wTnZ;

    move-result-object v0

    sput-object v0, LQrTrDPgdZ;->ezDzCv6:LDataModel_V5wTnZ;

    return-void
.end method

.method public static f6rOkeW(Lz0AAgPV;)V
    .locals 1

    sget-object v0, LQrTrDPgdZ;->ezDzCv6:LDataModel_V5wTnZ;

    invoke-virtual {v0, p0}, LDataModel_V5wTnZ;->setValue(Ljava/lang/Object;)V

    return-void
.end method
