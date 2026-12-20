.class public final LSLGfkW;
.super LQHaOL;
.source "SourceFile"

# interfaces
.implements LeMW3Cfj;
.implements LWC03US;


# instance fields
.field public final nccOKIk2y:LDataModel_V5wTnZ;

.field public u7AVZt5:LinlxaV;


# direct methods
.method public constructor <init>(LinlxaV;)V
    .locals 2

    invoke-direct {p0}, LQHaOL;-><init>()V

    iput-object p1, p0, LSLGfkW;->u7AVZt5:LinlxaV;

    sget-object p1, LDepthMeshTextureRenderer;->lfEweIeJ:LDepthMeshTextureRenderer;

    new-instance v0, LDataModel_V5wTnZ;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p1}, LDataModel_V5wTnZ;-><init>(Ljava/lang/Object;LMQJI7Wx;)V

    iput-object v0, p0, LSLGfkW;->nccOKIk2y:LDataModel_V5wTnZ;

    new-instance p1, LPoseTrack_ZCUPcB58w;

    const/16 v0, 0xa

    invoke-direct {p1, v0, p0}, LPoseTrack_ZCUPcB58w;-><init>(ILjava/lang/Object;)V

    sget-object v0, LPoseTrack_xSvDYbMr;->f6rOkeW:LX2nRp;

    new-instance v0, LPoseTrack_QktTpJUK;

    invoke-direct {v0, v1, v1, v1, p1}, LPoseTrack_QktTpJUK;-><init>(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V

    invoke-virtual {p0, v0}, LQHaOL;->SVzd8(LsBrs9isV1;)LsBrs9isV1;

    return-void
.end method


# virtual methods
.method public final WfEYtijf(LS5IhT;)V
    .locals 0

    iget-object p0, p0, LSLGfkW;->nccOKIk2y:LDataModel_V5wTnZ;

    invoke-virtual {p0, p1}, LDataModel_V5wTnZ;->setValue(Ljava/lang/Object;)V

    return-void
.end method
