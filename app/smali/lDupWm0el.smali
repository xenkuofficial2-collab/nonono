.class public final LlDupWm0el;
.super LZoQjxgQI;
.source "SourceFile"


# instance fields
.field public synthetic AAWjF6fH:Ljava/lang/Object;

.field public ADIKda:Landroid/app/Activity;

.field public ETXmI:I

.field public final synthetic QVd7WzeM:LDepthMeshTextureRenderer;


# direct methods
.method public constructor <init>(LDepthMeshTextureRenderer;LZoQjxgQI;)V
    .locals 0

    iput-object p1, p0, LlDupWm0el;->QVd7WzeM:LDepthMeshTextureRenderer;

    invoke-direct {p0, p2}, LZoQjxgQI;-><init>(LSkjdi;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LlDupWm0el;->AAWjF6fH:Ljava/lang/Object;

    iget p1, p0, LlDupWm0el;->ETXmI:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LlDupWm0el;->ETXmI:I

    iget-object p1, p0, LlDupWm0el;->QVd7WzeM:LDepthMeshTextureRenderer;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LDepthMeshTextureRenderer;->rGxYDgGQl(Landroid/app/Activity;LZoQjxgQI;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method
