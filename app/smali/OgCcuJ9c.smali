.class public final LOgCcuJ9c;
.super LkAgIny;
.source "SourceFile"


# static fields
.field public static final VqSO4Lt:LAssetMgmt_rZXh6A5;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lss1;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Lss1;-><init>(I)V

    new-instance v1, LCF3K2;

    const/4 v2, 0x2

    invoke-direct {v1, v2}, LCF3K2;-><init>(I)V

    new-instance v2, LAssetMgmt_rZXh6A5;

    const-string v3, "ClientTelemetry.API"

    invoke-direct {v2, v3, v1, v0}, LAssetMgmt_rZXh6A5;-><init>(Ljava/lang/String;LEffectDef_a21;Lss1;)V

    sput-object v2, LOgCcuJ9c;->VqSO4Lt:LAssetMgmt_rZXh6A5;

    return-void
.end method
