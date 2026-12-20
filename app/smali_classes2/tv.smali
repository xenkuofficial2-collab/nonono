.class public final Ltv;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lpr1;


# instance fields
.field public final f6rOkeW:Lto;


# direct methods
.method public constructor <init>(Lto;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ltv;->f6rOkeW:Lto;

    return-void
.end method

.method public static f6rOkeW()LMediaCodec_y40;
    .locals 5

    new-instance v0, LMediaCodec_y40;

    new-instance v1, Lun;

    const/4 v2, 0x2

    invoke-direct {v1, v2}, Lun;-><init>(I)V

    new-instance v2, LMLInfer_cn;

    const/4 v3, 0x2

    const/4 v4, 0x0

    invoke-direct {v2, v3, v4}, LMLInfer_cn;-><init>(IB)V

    const/16 v3, 0xe

    invoke-direct {v0, v1, v2, v4, v3}, LMediaCodec_y40;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZI)V

    return-object v0
.end method


# virtual methods
.method public final synthetic ul9uLJUM()Ljava/lang/Object;
    .locals 0

    invoke-static {}, Ltv;->f6rOkeW()LMediaCodec_y40;

    move-result-object p0

    return-object p0
.end method
