.class Lcom/eureka/keytools/ToolsOverlay$1;
.super Ljava/lang/Object;
.source "ToolsOverlay.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/eureka/keytools/ToolsOverlay;->show()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$activity:Landroid/app/Activity;


# direct methods
.method constructor <init>(Landroid/app/Activity;)V
    .registers 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 35
    iput-object p1, p0, Lcom/eureka/keytools/ToolsOverlay$1;->val$activity:Landroid/app/Activity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .registers 2

    .prologue
    .line 36
    iget-object v0, p0, Lcom/eureka/keytools/ToolsOverlay$1;->val$activity:Landroid/app/Activity;

    # invokes: Lcom/eureka/keytools/ToolsOverlay;->showOnUiThread(Landroid/app/Activity;)V
    invoke-static {v0}, Lcom/eureka/keytools/ToolsOverlay;->access$000(Landroid/app/Activity;)V

    return-void
.end method
