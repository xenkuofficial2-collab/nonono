.class Lcom/eureka/keytools/ToolsOverlay$6;
.super Ljava/lang/Object;
.source "ToolsOverlay.java"

# interfaces
.implements Landroid/content/DialogInterface$OnDismissListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/eureka/keytools/ToolsOverlay;->showOnUiThread(Landroid/app/Activity;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$dialog:Landroid/app/Dialog;


# direct methods
.method constructor <init>(Landroid/app/Dialog;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 180
    iput-object p1, p0, Lcom/eureka/keytools/ToolsOverlay$6;->val$dialog:Landroid/app/Dialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onDismiss(Landroid/content/DialogInterface;)V
    .locals 1

    .line 182
    invoke-static {}, Lcom/eureka/keytools/ToolsOverlay;->access$300()Landroid/app/Dialog;

    move-result-object p1

    iget-object v0, p0, Lcom/eureka/keytools/ToolsOverlay$6;->val$dialog:Landroid/app/Dialog;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    invoke-static {p1}, Lcom/eureka/keytools/ToolsOverlay;->access$302(Landroid/app/Dialog;)Landroid/app/Dialog;

    .line 183
    :cond_0
    return-void
.end method
