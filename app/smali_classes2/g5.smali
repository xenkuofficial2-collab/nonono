.class public final Lg5;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final l844Z:Lg5;


# instance fields
.field public final ezDzCv6:LAds_sc;

.field public final f6rOkeW:LUI_SfPYoFu;

.field public final ul9uLJUM:Lpc;

.field public final whjgU:LQU1NFV;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lg5;

    invoke-direct {v0}, Lg5;-><init>()V

    sput-object v0, Lg5;->l844Z:Lg5;

    return-void
.end method

.method public constructor <init>()V
    .locals 4

    new-instance v0, LUI_SfPYoFu;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, LUI_SfPYoFu;-><init>(I)V

    new-instance v1, LQU1NFV;

    const/16 v2, 0x19

    invoke-direct {v1, v2}, LQU1NFV;-><init>(I)V

    new-instance v2, LAds_sc;

    invoke-direct {v2}, LAds_sc;-><init>()V

    new-instance v3, Lpc;

    invoke-direct {v3}, Lpc;-><init>()V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lg5;->f6rOkeW:LUI_SfPYoFu;

    iput-object v1, p0, Lg5;->whjgU:LQU1NFV;

    iput-object v2, p0, Lg5;->ezDzCv6:LAds_sc;

    iput-object v3, p0, Lg5;->ul9uLJUM:Lpc;

    return-void
.end method
